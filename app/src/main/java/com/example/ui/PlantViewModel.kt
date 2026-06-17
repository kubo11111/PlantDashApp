package com.example.ui

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class PlantStatus(
    val entity: PlantEntity,
    val type: PlantType,
    val hydration: Float, // from 0.0 to 100.0
    val roomSunLevel: String = "MEDIUM" // "LOW", "MEDIUM", "HIGH"
) {
    val hasFertilizerBoost: Boolean
        get() = System.currentTimeMillis() - entity.lastFertilizedTime < 24 * 3600 * 1000L

    val hasWipeBoost: Boolean
        get() = System.currentTimeMillis() - entity.lastWipedTime < 24 * 3600 * 1000L

    // Get preferred sun level for this type
    val preferredSunLevel: String
        get() = when (type.category) {
            "Succulents & Cacti", "Herbs & Edibles" -> "HIGH"
            "Ferns & Mosses" -> "LOW"
            else -> "MEDIUM"
        }

    val vitality: Float
        get() {
            // 1. Hydration health (max 60 points)
            // Perfect hydration is optimal between 35% and 80%
            val hydrationScore = when {
                hydration <= 0.01f -> 5f // withered dry
                hydration < 20f -> {
                    // Underwatering hazard: drops as it gets closer to 0%
                    15f + (hydration / 20f) * 20f // 15 to 35
                }
                hydration > 95f -> {
                    // Overwatering risk if kept completely saturated: small penalty
                    42f
                }
                else -> {
                    val distGoal = Math.abs(hydration - 57.5f) // distance from perfect center 57.5%
                    (60f - (distGoal / 57.5f) * 15f).coerceIn(35f, 60f)
                }
            }

            // 2. Solar light compatibility health (max 20 points)
            val sunScore = if (roomSunLevel == preferredSunLevel) {
                20f
            } else if (
                (preferredSunLevel == "HIGH" && roomSunLevel == "MEDIUM") ||
                (preferredSunLevel == "LOW" && roomSunLevel == "MEDIUM") ||
                (preferredSunLevel == "MEDIUM" && roomSunLevel == "HIGH") ||
                (preferredSunLevel == "MEDIUM" && roomSunLevel == "LOW")
            ) {
                12f // slight mismatch
            } else {
                3f // extreme mismatch (e.g. Succulent placed in Low Shade or Fern placed in High direct sun)
            }

            // 3. Care actions boosters (max 20 points)
            val fertilizeScore = if (hasFertilizerBoost) 10f else 0f
            val wipeScore = if (hasWipeBoost) 10f else 0f

            return (hydrationScore + sunScore + fertilizeScore + wipeScore).coerceIn(0f, 100f)
        }

    val wateringHistoryList: List<Float>
        get() {
            if (entity.wateringHistory.isEmpty()) {
                return listOf(85f, 48f, 90f, 42f, 75f, 50f, 92f, 40f, 95f, hydration)
            }
            return entity.wateringHistory.split(",")
                .mapNotNull { it.toFloatOrNull() }
                .takeLast(10)
        }
}

class PlantViewModel(application: Application) : AndroidViewModel(application) {
    private val database = AppDatabase.getDatabase(application)
    private val repository = PlantRepository(database.plantDao())
    private val sharedPrefs = application.getSharedPreferences("plantdash_prefs", Context.MODE_PRIVATE)

    // Ticks every 500ms to update current times and keep meters in sync smoothly in the UI
    private val _timeTick = MutableStateFlow(System.currentTimeMillis())
    
    // Tracks which plant ID is actively watered
    private val _wateringPlantId = MutableStateFlow<Int?>(null)
    val wateringPlantId: StateFlow<Int?> = _wateringPlantId.asStateFlow()

    // Persistent Room management system
    private val _customRooms = MutableStateFlow<Set<String>>(emptySet())
    val customRooms: StateFlow<Set<String>> = _customRooms.asStateFlow()

    // Persistent localization language
    private val _language = MutableStateFlow(sharedPrefs.getString("app_language", "EN") ?: "EN")
    val language: StateFlow<String> = _language.asStateFlow()

    fun setLanguage(lang: String) {
        sharedPrefs.edit().putString("app_language", lang).apply()
        _language.value = lang
    }

    // Persistent theme color preset
    private val _appTheme = MutableStateFlow(sharedPrefs.getString("app_theme", "Emerald Moss") ?: "Emerald Moss")
    val appTheme: StateFlow<String> = _appTheme.asStateFlow()

    fun setAppTheme(theme: String) {
        sharedPrefs.edit().putString("app_theme", theme).apply()
        _appTheme.value = theme
    }

    private val _roomSunLevels = MutableStateFlow<Map<String, String>>(emptyMap())
    val roomSunLevels: StateFlow<Map<String, String>> = _roomSunLevels.asStateFlow()

    fun setRoomSunLevel(room: String, level: String) {
        val key = room.lowercase()
        sharedPrefs.edit().putString("room_sun_$key", level).apply()
        _roomSunLevels.value = _roomSunLevels.value + (key to level)
        // Refresh timer updates
        _timeTick.value = System.currentTimeMillis()
    }

    init {
        _customRooms.value = loadCustomRooms()
        
        // Populate room sun level map
        val initialSunMap = mutableMapOf<String, String>()
        for (room in _customRooms.value) {
            val key = room.lowercase()
            initialSunMap[key] = sharedPrefs.getString("room_sun_$key", "MEDIUM") ?: "MEDIUM"
        }
        // Always define for "living room" too
        val lrKey = "living room"
        if (!initialSunMap.containsKey(lrKey)) {
            initialSunMap[lrKey] = sharedPrefs.getString("room_sun_$lrKey", "MEDIUM") ?: "MEDIUM"
        }
        _roomSunLevels.value = initialSunMap

        // Start time-ticking dynamic loop
        viewModelScope.launch {
            while (true) {
                _timeTick.value = System.currentTimeMillis()
                delay(500L)
            }
        }
    }

    // Combine raw entity profiles, solar room ratings, and real-world system clock updates
    val plantStatuses: StateFlow<List<PlantStatus>> = combine(
        repository.allPlants,
        _roomSunLevels,
        _timeTick
    ) { plants, sunLevels, tickTime ->
        plants.map { plant ->
            val type = PlantType.getByKey(plant.typeKey)
            val elapsedMillis = tickTime - plant.lastWateredTime
            
            // Real life watering cycle in milliseconds adjusted by solar intensity
            val roomKey = plant.room.lowercase()
            val sunLevel = sunLevels[roomKey] ?: "MEDIUM"
            val sunEvaporationFactor = when (sunLevel) {
                "LOW" -> 0.70f       // dries out 30% slower
                "HIGH" -> 1.35f      // dries out 35% faster
                else -> 1.00f        // normal
            }

            val baseDurationMillis = type.realWaterDays * 24L * 60L * 60L * 1000L
            val adjustedDurationMillis = (baseDurationMillis / sunEvaporationFactor).toLong()

            val proportion = 1.0f - (elapsedMillis.toFloat() / adjustedDurationMillis)
            val hydration = (proportion * 100f).coerceIn(0f, 100f)

            PlantStatus(
                entity = plant, 
                type = type, 
                hydration = hydration,
                roomSunLevel = sunLevel
            )
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun waterPlant(plantId: Int) {
        viewModelScope.launch {
            // Trigger visual water droplets splash overlay
            _wateringPlantId.value = plantId
            
            // Wait for satisfying watering-can splash animation to complete
            delay(1500L)
            
            // Reset watered timestamp in database (snaps progress bar instantly)
            plantStatuses.value.find { it.entity.id == plantId }?.let { status ->
                val curHistory = status.entity.wateringHistory
                val newHistory = if (curHistory.isEmpty()) {
                    "85,48,90,42,75,50,92,40,95,${status.hydration}"
                } else {
                    val points = curHistory.split(",").mapNotNull { it.toFloatOrNull() }.toMutableList()
                    points.add(status.hydration)
                    while (points.size > 10) {
                        points.removeAt(0)
                    }
                    points.joinToString(",")
                }
                val updated = status.entity.copy(
                    lastWateredTime = System.currentTimeMillis(),
                    wateringHistory = newHistory
                )
                repository.updatePlant(updated)
            }
            
            _wateringPlantId.value = null
        }
    }

    fun fertilizePlant(plantId: Int) {
        viewModelScope.launch {
            plantStatuses.value.find { it.entity.id == plantId }?.let { status ->
                val updated = status.entity.copy(
                    lastFertilizedTime = System.currentTimeMillis()
                )
                repository.updatePlant(updated)
            }
        }
    }

    fun wipePlantLeaves(plantId: Int) {
        viewModelScope.launch {
            plantStatuses.value.find { it.entity.id == plantId }?.let { status ->
                val updated = status.entity.copy(
                    lastWipedTime = System.currentTimeMillis()
                )
                repository.updatePlant(updated)
            }
        }
    }

    fun addPlant(name: String, typeKey: String, room: String) {
        viewModelScope.launch {
            val finalName = name.trim().ifEmpty { PlantType.getByKey(typeKey).displayName }
            val finalRoom = room.trim().ifEmpty { "Living Room" }
            repository.insertPlant(
                PlantEntity(
                    name = finalName,
                    typeKey = typeKey,
                    lastWateredTime = System.currentTimeMillis(),
                    room = finalRoom
                )
            )
            // Save newly-created customized room locations dynamically
            if (finalRoom.isNotEmpty() && finalRoom != "All Rooms") {
                if (!_customRooms.value.contains(finalRoom)) {
                    addCustomRoom(finalRoom)
                }
            }
        }
    }

    fun deletePlant(plantId: Int) {
        viewModelScope.launch {
            repository.deletePlant(plantId)
        }
    }

    // Room management persistence code
    private fun loadCustomRooms(): Set<String> {
        val roomsStr = sharedPrefs.getString("custom_rooms", null) ?: return emptySet()
        if (roomsStr.isEmpty()) return emptySet()
        return roomsStr.split(";;").toSet()
    }

    private fun saveCustomRooms(rooms: Set<String>) {
        sharedPrefs.edit().putString("custom_rooms", rooms.joinToString(";;")).apply()
    }

    fun addCustomRoom(roomName: String) {
        val trimmed = roomName.trim()
        if (trimmed.isNotEmpty()) {
            val updated = _customRooms.value + trimmed
            saveCustomRooms(updated)
            _customRooms.value = updated
            
            // set default sun level as MEDIUM if not set yet
            val rKey = trimmed.lowercase()
            if (!_roomSunLevels.value.containsKey(rKey)) {
                setRoomSunLevel(trimmed, "MEDIUM")
            }
        }
    }

    fun deleteCustomRoom(roomName: String) {
        val updated = _customRooms.value - roomName
        saveCustomRooms(updated)
        _customRooms.value = updated
        
        // clean up sun setting
        val rKey = roomName.lowercase()
        sharedPrefs.edit().remove("room_sun_$rKey").apply()
        _roomSunLevels.value = _roomSunLevels.value - rKey
    }
}
