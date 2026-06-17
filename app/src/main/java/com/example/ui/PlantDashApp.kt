package com.example.ui

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.data.PlantType
import com.example.ui.theme.*

object L10n {
    private val translations = mapOf(
        "EN" to mapOf(
            "app_subtitle" to "Your cozy indoor greenhouse engine",
            "dashboard_status" to "CURRENT DASHBOARD STATUS",
            "jungle_empty" to "Greenhouse is Empty",
            "jungle_thirsty" to "Greenhouse is Thirsty",
            "jungle_wilting" to "Greenhouse is Wilting",
            "jungle_flourishing" to "Greenhouse is Flourishing",
            "ready_greenhouse" to "Ready to seed your greenhouse",
            "parched_plants" to "plants are parched",
            "urgent_attention" to "elements need urgent attention!",
            "all_balanced" to "All systems balanced & flourishing.",
            "built" to "Built",
            "thirsty" to "Thirsty",
            "happy" to "Happy",
            "location_rooms" to "GREENHOUSE LOCATION ROOMS",
            "all_rooms" to "All Rooms",
            "greenhouse_empty" to "Greenhouse Empty",
            "no_plants_room" to "No plants for",
            "click_introduce" to "Click 'Introduce Plant' to choose some real-world varieties and start caring for them!",
            "no_plants_intro" to "No plants have been introduced to %s yet. Introduce a plant directly here!",
            "introduce_plant" to "Introduce Plant",
            "room_cycle" to "cycle",
            "add_room_title" to "Create Room Location",
            "add_room_desc" to "Name your custom room where flowers will be placed (e.g. Garden, Patio, Hallway, Kitchen):",
            "create_location" to "Create Location",
            "cancel" to "Cancel",
            "introduce_title" to "Introduce Companion Plant",
            "nickname_label" to "Nickname (or leave blank to use species name)",
            "assign_room" to "Assign to Room Location",
            "choose_botanics" to "Choose Botanics (5000+ Registry Cultivars)",
            "search_placeholder" to "Search this category...",
            "cycle_suffix" to "d cycle",
            "dry_text" to "Dry",
            "watered_text" to "Watered",
            "details_title" to "Botanical Profile",
            "water_success" to "Splashed!",
            "care_guide" to "Care Instructions Guide",
            "remove_plant" to "Deport Plant",
            "remove_confirm_title" to "Deport Plant?",
            "remove_msg" to "Are you absolutely sure you want to release %s from your virtual greenhouse management registry?",
            "confirm_deport" to "Confirm Deportation",
            "add_room_warning" to "Please create a room location first!",
            "add_room_prompt" to "Add Room First",
            "room_settings" to "Settings for Room: %s",
            "sun_intensity" to "Solar exposure level during day:",
            "sun_low" to "Shade ☁️",
            "sun_medium" to "Filtered ⛅",
            "sun_high" to "Sunny ☀️",
            "sun_desc_low" to "Low light. Soil moisture drains 30% slower. Ideal for Ferns, Ivy and shade foliage.",
            "sun_desc_medium" to "Standard indoor light. Default evaporation rates. Fits most Ficus, Peperomias, or Palms.",
            "sun_desc_high" to "Direct exposure, boosting water evaporation by 35%. Crucial for Cacti, Aloe, and Succulents."
        ),
        "SK" to mapOf(
            "app_subtitle" to "Váš útulný motor domáceho skleníka",
            "dashboard_status" to "AKTUÁLNY STAV PREHĽADU",
            "jungle_empty" to "Skleník je prázdny",
            "jungle_thirsty" to "Skleník je smädný",
            "jungle_wilting" to "Skleník vädne",
            "jungle_flourishing" to "Skleníku sa darí",
            "ready_greenhouse" to "Pripravené na osadenie skleníka",
            "parched_plants" to "rastliny sú vysušené",
            "urgent_attention" to "rastliny potrebujú naliehavú pozornosť!",
            "all_balanced" to "Všetky systémy sú vyvážené a prosperujú.",
            "built" to "Zasadené",
            "thirsty" to "Smädné",
            "happy" to "Šťastné",
            "location_rooms" to "IZBY S UMIESTNENÍM SKLENÍKA",
            "all_rooms" to "Všetky izby",
            "greenhouse_empty" to "Prázdny skleník",
            "no_plants_room" to "Žiadne rastliny pre",
            "click_introduce" to "Kliknite na 'Pridať rastlinu', aby ste si vybrali skutočné odrody a začali sa o ne starať!",
            "no_plants_intro" to "Do izby %s ešte neboli pridané žiadne rastliny. Pridajte nejakú priamo sem!",
            "introduce_plant" to "Pridať rastlinu",
            "room_cycle" to "cyklus",
            "add_room_title" to "Vytvoriť umiestnenie izby",
            "add_room_desc" to "Pomenujte svoju vlastnú izbu, kde budú kvety umiestnené (napr. Záhrada, Terasa, Chodba, Kuchyňa):",
            "create_location" to "Vytvoriť umiestnenie",
            "cancel" to "Zrušiť",
            "introduce_title" to "Pridať spoločnícku rastlinu",
            "nickname_label" to "Prezývka (nechajte prázdne pre predvolený názov)",
            "assign_room" to "Priradiť k umiestneniu izby",
            "choose_botanics" to "Vybrať botaniku (5000+ kultivarov)",
            "search_placeholder" to "Hľadať v tejto kategórii...",
            "cycle_suffix" to "dňový cyklus",
            "dry_text" to "Suché",
            "watered_text" to "Polievané",
            "details_title" to "Botanický profil",
            "water_success" to "Poliate!",
            "care_guide" to "Sprievodca starostlivosťou",
            "remove_plant" to "Odstrániť rastlinu",
            "remove_confirm_title" to "Odstrániť rastlinu?",
            "remove_msg" to "Ste si stopercentne istí, že chcete uvoľniť %s z vášho registra správy virtuálneho skleníka?",
            "confirm_deport" to "Potvrdiť odstránenie",
            "add_room_warning" to "Najprv vytvorte umiestnenie izby!",
            "add_room_prompt" to "Najprv pridať izbu",
            "room_settings" to "Nastavenia pre izbu: %s",
            "sun_intensity" to "Intenzita slnečného svitu cez deň:",
            "sun_low" to "Tieň ☁️",
            "sun_medium" to "Polotieň ⛅",
            "sun_high" to "Slnko ☀️",
            "sun_desc_low" to "Slabé svetlo. Pôda vysychá o 30% pomalšie. Ideálne pre paprade, brečtan a tieňomilné listy.",
            "sun_desc_medium" to "Normálne izbové svetlo. Štandardné vyparovanie vody. Vhodné pre väčšinu fikusov a paliem.",
            "sun_desc_high" to "Priame celodenné slnko, ktoré zvyšuje spotrebu vody o 35%. Nevyhnutné pre sukulenty, Aloe a kaktusy."
        )
    )

    fun t(key: String, lang: String): String {
        return translations[lang]?.get(key) ?: translations["EN"]?.get(key) ?: key
    }
}

@Composable
fun ThemeChoiceDialog(
    currentTheme: String,
    onDismiss: () -> Unit,
    onSelectTheme: (String) -> Unit,
    language: String
) {
    val title = if (language == "EN") "Customize App Theme" else "Prispôsobiť tému aplikácie"
    val dismissText = if (language == "EN") "Close" else "Zatvoriť"
    
    val themes = listOf(
        ThemeOption("Emerald Moss", 0xFF3A6931, "Rich botanic greens", "Smaragdové a botanické odtiene"),
        ThemeOption("Rustic Amber", 0xFFD97706, "Warm autumn clay", "Teplá jesenná jantárová hlina"),
        ThemeOption("Lavender Mist", 0xFF8B5CF6, "Calming lavender violet", "Upokojujúce levanduľové tóny"),
        ThemeOption("Coral Reef", 0xFFF43F5E, "Playful vibrant peach", "Hravé koralové a broskyňové tóny"),
        ThemeOption("Cosmic Slate", 0xFF0D9488, "Deep modern teal", "Hlboká moderná bridlicová modrá")
    )
    
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(text = title, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
        },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                themes.forEach { option ->
                    val isSelected = currentTheme == option.name
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onSelectTheme(option.name) },
                        shape = RoundedCornerShape(12.dp),
                        color = if (isSelected) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f) else Color.Transparent,
                        border = BorderStroke(
                            width = 1.dp,
                            color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.08f)
                        )
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(24.dp)
                                    .clip(CircleShape)
                                    .background(Color(option.primaryHex))
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = if (language == "EN") option.name else {
                                        when (option.name) {
                                            "Emerald Moss" -> "Smaragdový mach"
                                            "Rustic Amber" -> "Rustikálny jantár"
                                            "Lavender Mist" -> "Levanduľová hmla"
                                            "Coral Reef" -> "Koralový útes"
                                            "Cosmic Slate" -> "Vesmírna bridlica"
                                            else -> option.name
                                        }
                                    },
                                    fontWeight = FontWeight.SemiBold,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                                Text(
                                    text = if (language == "EN") option.descEn else option.descSk,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                                )
                            }
                            if (isSelected) {
                                Text("✓", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text(dismissText)
            }
        }
    )
}

data class ThemeOption(
    val name: String,
    val primaryHex: Long,
    val descEn: String,
    val descSk: String
)

@OptIn(ExperimentalLayoutApi::class, ExperimentalMaterial3Api::class)
@Composable
fun PlantDashApp(
    viewModel: PlantViewModel,
    modifier: Modifier = Modifier
) {
    val plantStatuses by viewModel.plantStatuses.collectAsStateWithLifecycle()
    val wateringId by viewModel.wateringPlantId.collectAsStateWithLifecycle()
    val customRooms by viewModel.customRooms.collectAsStateWithLifecycle()
    val language by viewModel.language.collectAsStateWithLifecycle()
    val currentTheme by viewModel.appTheme.collectAsStateWithLifecycle()
    val roomSunLevels by viewModel.roomSunLevels.collectAsStateWithLifecycle()

    var showThemeDialog by remember { mutableStateOf(false) }

    if (showThemeDialog) {
        ThemeChoiceDialog(
            currentTheme = currentTheme,
            onDismiss = { showThemeDialog = false },
            onSelectTheme = { themeName -> viewModel.setAppTheme(themeName) },
            language = language
        )
    }

    var showAddDialog by remember { mutableStateOf(false) }
    var showAddRoomDialog by remember { mutableStateOf(false) }
    var selectedRoom by remember { mutableStateOf("All Rooms") }

    var selectedPlantForDetail by remember { mutableStateOf<PlantStatus?>(null) }
    var plantToDelete by remember { mutableStateOf<PlantStatus?>(null) }

    // Computations for dashboard statistics
    val totalCount = plantStatuses.size
    val thirstyCount = plantStatuses.count { it.hydration.toInt() in 1..29 }
    val wiltedCount = plantStatuses.count { it.hydration.toInt() == 0 }
    val averageHydration = if (totalCount > 0) plantStatuses.map { it.hydration }.average().toInt() else 100

    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        topBar = {
            LargeTopAppBar(
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Image(
                            painter = androidx.compose.ui.res.painterResource(id = com.example.R.drawable.app_logo_purple_1780335197044),
                            contentDescription = "PlantDash Logo",
                            modifier = Modifier
                                .size(40.dp)
                                .clip(RoundedCornerShape(12.dp))
                        )
                        Column {
                            Text(
                                text = "PlantDash",
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onBackground,
                                fontSize = 20.sp,
                                letterSpacing = (-0.5).sp
                            )
                            Text(
                                text = L10n.t("app_subtitle", language),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
                            )
                        }
                    }
                },
                navigationIcon = {
                    TextButton(
                        onClick = { showThemeDialog = true },
                        modifier = Modifier.padding(start = 8.dp)
                    ) {
                        Text(
                            text = "🎨 " + (if (language == "EN") "Theme" else "Téma"),
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                },
                colors = TopAppBarDefaults.largeTopAppBarColors(
                    containerColor = Color.Transparent
                ),
                actions = {
                    TextButton(
                        onClick = {
                            val nextLang = if (language == "EN") "SK" else "EN"
                            viewModel.setLanguage(nextLang)
                        },
                        modifier = Modifier.padding(end = 8.dp)
                    ) {
                        Text(
                            text = if (language == "EN") "🇬🇧 EN" else "🇸🇰 SK",
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { showAddDialog = true },
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier
                    .navigationBarsPadding()
                    .testTag("add_plant_button"),
                elevation = FloatingActionButtonDefaults.elevation(8.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add plant")
                Spacer(modifier = Modifier.width(6.dp))
                Text(L10n.t("introduce_plant", language), fontWeight = FontWeight.Bold)
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp)
        ) {
            // Dashboard Summary Metric Banner
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 20.dp),
                shape = RoundedCornerShape(32.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primary
                ),
                elevation = CardDefaults.cardElevation(0.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1.3f)) {
                        Text(
                            text = L10n.t("dashboard_status", language),
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = Color.White.copy(alpha = 0.8f),
                            letterSpacing = 1.5.sp
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = when {
                                wiltedCount > 0 -> L10n.t("jungle_wilting", language)
                                thirstyCount > 0 -> L10n.t("jungle_thirsty", language)
                                totalCount == 0 -> L10n.t("jungle_empty", language)
                                else -> L10n.t("jungle_flourishing", language)
                            },
                            fontSize = 24.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color.White,
                            style = MaterialTheme.typography.titleLarge.copy(fontStyle = androidx.compose.ui.text.font.FontStyle.Italic)
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = when {
                                wiltedCount > 0 -> if (language == "EN") "$wiltedCount elements need urgent attention!" else "$wiltedCount rastlín potrebuje naliehavú pozornosť!"
                                thirstyCount > 0 -> if (language == "EN") "$thirstyCount plants are parched" else "$thirstyCount rastlín je vysušených"
                                totalCount == 0 -> L10n.t("ready_greenhouse", language)
                                else -> L10n.t("all_balanced", language)
                            },
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.White.copy(alpha = 0.9f)
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(Color.White.copy(alpha = 0.15f))
                                    .padding(horizontal = 8.dp, vertical = 4.dp)
                            ) {
                                Text(
                                    text = "$totalCount 🌱 " + (if (language == "EN") "Built" else "Zasadené"),
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            }
                            if (thirstyCount > 0) {
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(AlertCrucialRed)
                                        .padding(horizontal = 8.dp, vertical = 4.dp)
                                ) {
                                    Text(
                                        text = "$thirstyCount 💦 " + (if (language == "EN") "Thirsty" else "Smädné"),
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White
                                    )
                                }
                            }
                        }
                    }

                    // Circular Progress readout for overall Happiness Index
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.weight(0.7f)
                    ) {
                        Box(
                            modifier = Modifier.size(72.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator(
                                progress = averageHydration / 100f,
                                modifier = Modifier.fillMaxSize(),
                                color = if (averageHydration < 30) AlertCrucialRed else LightPistachioAccent,
                                trackColor = Color.White.copy(alpha = 0.2f),
                                strokeWidth = 8.dp,
                                strokeCap = StrokeCap.Round
                            )
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center,
                                modifier = Modifier.align(Alignment.Center)
                            ) {
                                Text(
                                    text = "$averageHydration%",
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 15.sp,
                                    color = Color.White,
                                    lineHeight = 16.sp,
                                    modifier = Modifier.padding(0.dp)
                                )
                                Text(
                                    text = if (language == "EN") "Happy" else "Šťastné",
                                    fontSize = 9.sp,
                                    color = Color.White.copy(alpha = 0.8f),
                                    lineHeight = 10.sp,
                                    modifier = Modifier.padding(0.dp)
                                )
                            }
                        }
                    }
                }
            }
 
             // Room Selector Bubble Bar
             Text(
                text = L10n.t("location_rooms", language),
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f),
                letterSpacing = 1.2.sp,
                modifier = Modifier.padding(bottom = 8.dp)
             )
 
             Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 20.dp)
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
             ) {
                 // "All Rooms" Choice Chip
                 val isAllSelected = selectedRoom == "All Rooms"
                 FilterChip(
                     selected = isAllSelected,
                     onClick = { selectedRoom = "All Rooms" },
                     label = { Text(L10n.t("all_rooms", language) + " 🌱") },
                     colors = FilterChipDefaults.filterChipColors(
                         selectedContainerColor = MaterialTheme.colorScheme.primary,
                         selectedLabelColor = Color.White
                     ),
                     shape = RoundedCornerShape(16.dp)
                 )

                // Sort and Display persistent custom/default rooms
                customRooms.sorted().forEach { room ->
                    val isSelected = selectedRoom == room
                    FilterChip(
                        selected = isSelected,
                        onClick = { selectedRoom = room },
                        label = { Text(room) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                            selectedLabelColor = Color.White
                        ),
                        shape = RoundedCornerShape(16.dp),
                        trailingIcon = {
                            // Allow releasing custom, non-default category rooms
                            val isDefaultRoom = false
                            if (isSelected && !isDefaultRoom) {
                                Icon(
                                    imageVector = Icons.Default.Delete,
                                    contentDescription = "Release room",
                                    modifier = Modifier
                                        .size(16.dp)
                                        .clickable {
                                            viewModel.deleteCustomRoom(room)
                                            selectedRoom = "All Rooms"
                                        },
                                    tint = Color.White.copy(alpha = 0.9f)
                                )
                            }
                        }
                    )
                }

                // Add Custom Room trigger card button
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f))
                        .clickable { showAddRoomDialog = true },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Add custom room bubble",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            if (selectedRoom != "All Rooms") {
                val currentLevel = roomSunLevels[selectedRoom.lowercase()] ?: "MEDIUM"
                RoomSunSettingsCard(
                    roomName = selectedRoom,
                    currentSunLevel = currentLevel,
                    onSunLevelChanged = { newLevel ->
                        viewModel.setRoomSunLevel(selectedRoom, newLevel)
                    },
                    language = language
                )
            }

            // Dynamic filter based on chosen horizontal Room bubble
            val filteredPlants = if (selectedRoom == "All Rooms") {
                plantStatuses
            } else {
                plantStatuses.filter { it.entity.room.equals(selectedRoom, ignoreCase = true) }
            }

            // Beautiful Plants Grid
            if (filteredPlants.isEmpty()) {
                // Empty state
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 48.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "🏺🪵🛋️",
                            fontSize = 54.sp,
                            modifier = Modifier.padding(bottom = 12.dp)
                        )
                        Text(
                            text = if (selectedRoom == "All Rooms") L10n.t("greenhouse_empty", language) else "${L10n.t("no_plants_room", language)} $selectedRoom",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = if (selectedRoom == "All Rooms") {
                                L10n.t("click_introduce", language)
                            } else {
                                String.format(L10n.t("no_plants_intro", language), selectedRoom)
                            },
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f),
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(horizontal = 24.dp)
                        )
                    }
                }
            } else {
                // Custom Adaptive grid implementation based on screen size safely inside nested scrolling
                val configuration = LocalConfiguration.current
                val screenWidth = configuration.screenWidthDp
                val columnsCount = when {
                    screenWidth >= 900 -> 3
                    screenWidth >= 600 -> 2
                    else -> 1
                }

                // Chunk our filtered list to represent an adaptive responsive row grid
                val chunkedPlants = remember(filteredPlants, columnsCount) {
                    filteredPlants.chunked(columnsCount)
                }

                chunkedPlants.forEach { rowList ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        rowList.forEach { plantStatus ->
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .fillMaxWidth()
                             ) {
                                PlantCard(
                                    status = plantStatus,
                                    isWatering = wateringId == plantStatus.entity.id,
                                    onWater = { viewModel.waterPlant(plantStatus.entity.id) },
                                    onDetailClick = { selectedPlantForDetail = plantStatus },
                                    onDeleteClick = { plantToDelete = plantStatus },
                                    language = language
                                )
                            }
                        }

                        // Add empty slots so uneven rows align perfectly
                        val emptySlots = columnsCount - rowList.size
                        if (emptySlots > 0) {
                            repeat(emptySlots) {
                                Spacer(modifier = Modifier.weight(1f))
                            }
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(80.dp)) // Spacer so FAB doesn't overlay bottom elements
            }
        }
    }

    // Modal Add Room Dialog
    if (showAddRoomDialog) {
        AddRoomDialog(
            language = language,
            onDismiss = { showAddRoomDialog = false },
            onConfirm = { roomName ->
                viewModel.addCustomRoom(roomName)
                selectedRoom = roomName // switch directly into new room!
                showAddRoomDialog = false
            }
        )
    }

    // Modal dialogue to Add Plant
    if (showAddDialog) {
        AddPlantDialog(
            language = language,
            customRooms = customRooms,
            currentFilteredRoom = selectedRoom,
            onDismiss = { showAddDialog = false },
            onConfirm = { name, key, room ->
                viewModel.addPlant(name, key, room)
                showAddDialog = false
            }
        )
    }

    // Detail Modal Dialog for showing plant scientific profiles
    selectedPlantForDetail?.let { current ->
        val liveStatus = plantStatuses.find { it.entity.id == current.entity.id } ?: current
        PlantDetailDialog(
            language = language,
            status = liveStatus,
            onDismiss = { selectedPlantForDetail = null },
            onFertilize = { viewModel.fertilizePlant(liveStatus.entity.id) },
            onWipeLeaves = { viewModel.wipePlantLeaves(liveStatus.entity.id) }
        )
    }

    // Confirmation dialog for plant deletion
    plantToDelete?.let { status ->
        AlertDialog(
            onDismissRequest = { plantToDelete = null },
            title = { Text(if (language == "EN") "Release Plant?" else "Uvoľniť rastlinu?") },
            text = { Text(if (language == "EN") "Are you sure you want to release ${status.entity.name} from your dashboard collection? This action is irreversible." else "Naozaj chcete uvoľniť ${status.entity.name} z vašej zbierky? Táto akcia je nevratná.") },
            confirmButton = {
                TextButton(
                    onClick = {
                        viewModel.deletePlant(status.entity.id)
                        plantToDelete = null
                    },
                    colors = ButtonDefaults.textButtonColors(contentColor = AlertCrucialRed)
                ) {
                    Text(if (language == "EN") "Release" else "Uvoľniť")
                }
            },
            dismissButton = {
                TextButton(onClick = { plantToDelete = null }) {
                    Text(if (language == "EN") "Keep" else "Ponechať")
                }
            },
            modifier = Modifier.testTag("confirm_delete_dialog")
        )
    }
}

// Compact tag widget
@Composable
fun BadgeItem(text: String, color: Color = MaterialTheme.colorScheme.primary) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .background(color.copy(alpha = 0.1f))
            .border(1.dp, color.copy(alpha = 0.2f), RoundedCornerShape(8.dp))
            .padding(horizontal = 8.dp, vertical = 4.dp)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = color
        )
    }
}

@Composable
fun PlantCard(
    status: PlantStatus,
    isWatering: Boolean,
    onWater: () -> Unit,
    onDetailClick: () -> Unit,
    onDeleteClick: () -> Unit,
    language: String,
    modifier: Modifier = Modifier
) {
    val plant = status.entity
    val info = status.type
    val percent = status.hydration
    val isSad = percent.toInt() in 1..29
    val isDead = percent.toInt() == 0

    val isSystemDark = isSystemInDarkTheme()
    val cardBgColor = when {
        isDead -> if (isSystemDark) Color(0xFF1E293B) else DeadSlateBackground
        isSad -> if (isSystemDark) Color(0xFF2D1616) else AlertRedBackground
        else -> if (isSystemDark) PremiumNighthawkSurface else MintFoliageContainer
    }

    val cardBorderColor = when {
        isDead -> if (isSystemDark) Color(0xFF334155) else PolishedBorderLight
        isSad -> if (isSystemDark) Color(0xFF4C1D1D) else AlertRedBorder
        else -> if (isSystemDark) PolishedBorderDark else PolishedBorderLight
    }

    val badgeBg = when {
        isDead -> if (isSystemDark) Color(0xFF334155) else Color(0xFFE2E8F0)
        isSad -> if (isSystemDark) Color(0xFF4C1D1D) else AlertRedBorder
        else -> if (isSystemDark) BrandGreenPrimary.copy(alpha = 0.25f) else LightPistachioAccent
    }

    val badgeText = when {
        isDead -> DeadSlateGray
        isSad -> AlertCrucialRed
        else -> if (isSystemDark) LightPistachioAccent else BrandGreenPrimary
    }

    val badgeLabel = when {
        isDead -> "WILTING ☠"
        isSad -> "DRY 💦"
        else -> "HEALTHY ✨"
    }

    // Natural elastic animation curves based on plant hydration states
    val infiniteTransition = rememberInfiniteTransition(label = "microLife")
    
    val breathingScale by infiniteTransition.animateFloat(
        initialValue = if (isDead) 0.98f else 0.97f,
        targetValue = if (isDead) 1.0f else 1.03f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = when {
                    isDead -> 4000
                    isSad -> 1400
                    else -> 2800
                },
                easing = FastOutSlowInEasing
            ),
            repeatMode = RepeatMode.Reverse
        ),
        label = "breathing"
    )

    val microMovementAngle by infiniteTransition.animateFloat(
        initialValue = if (isDead) 0f else -1.5f,
        targetValue = if (isDead) 0f else 1.5f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2000, easing = LinearOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "rotation"
    )

    // Custom background for the illustration box
    val containerBgBrush = Brush.verticalGradient(
        if (isSystemDark) listOf(Color(0xFF111F0E), Color(0xFF1B2E17))
        else listOf(Color.White.copy(alpha = 0.7f), Color.White.copy(alpha = 0.5f))
    )

    Card(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(28.dp))
            .border(
                1.dp,
                cardBorderColor,
                RoundedCornerShape(28.dp)
            ),
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(
            containerColor = cardBgColor
        ),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
            ) {
                // Top row actions & identity
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        val displayNameToShow = if (plant.name == info.displayName) {
                            info.getTranslatedName(language)
                        } else {
                            plant.name
                        }
                        Text(
                            text = displayNameToShow,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = info.getTranslatedName(language),
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = if (isSystemDark) LightPistachioAccent else BrandGreenPrimary
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            modifier = Modifier.padding(top = 2.dp)
                        ) {
                            Text(
                                text = "🌿",
                                fontSize = 11.sp
                            )
                            Text(
                                text = plant.room,
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.Medium,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.55f)
                            )
                        }
                    }

                    // Release Bin Action Code
                    IconButton(
                        onClick = onDeleteClick,
                        modifier = Modifier
                            .size(34.dp)
                            .background(
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f),
                                shape = CircleShape
                            )
                    ) {
                        Icon(
                            Icons.Default.Delete,
                            contentDescription = "Release plant",
                            tint = AlertCrucialRed.copy(alpha = 0.8f),
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Ambient botanical illustration pod
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(130.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .background(containerBgBrush)
                        .clickable { onDetailClick() }
                        .padding(12.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = info.icon,
                            fontSize = 62.sp,
                            modifier = Modifier
                                .graphicsLayer {
                                    scaleX = breathingScale
                                    scaleY = breathingScale
                                    rotationZ = microMovementAngle
                                }
                        )
                    }

                    // Floating Category Pill Indicator
                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .clip(RoundedCornerShape(8.dp))
                            .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.85f))
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = info.category,
                            fontSize = 8.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                        )
                    }

                    // Status Ribbon Label Tag overlay
                    Box(
                        modifier = Modifier
                            .align(Alignment.TopStart)
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = badgeBg,
                            shadowElevation = 0.dp
                        ) {
                            Text(
                                text = badgeLabel,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                                color = badgeText,
                                fontSize = 8.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Thirst progress bar meter details
                val progressColor = when {
                    isDead -> DeadSlateGray
                    isSad -> AlertCrucialRed
                    percent.toInt() < 70 -> DarkSlateAccent
                    else -> BrandGreenPrimary
                }
                val animatedProgressWidth by animateFloatAsState(
                    targetValue = (percent / 100f),
                    animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
                    label = "smooth_hydration"
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (isDead) {
                            if (language == "EN") "Soil completely dry ☠" else "Pôda je úplne suchá ☠"
                        } else {
                            if (language == "EN") "Soil Hydration Meter" else "Indikátor vlhkosti pôdy"
                        },
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                    )
                    Text(
                        text = "${percent.toInt()}%",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Black,
                        color = if (isSad) AlertCrucialRed else MaterialTheme.colorScheme.onSurface
                    )
                }

                Spacer(modifier = Modifier.height(6.dp))

                // Progress Bar Track
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(CircleShape)
                        .background(if (isSystemDark) Color(0xFF334155) else PolishedBorderLight)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxHeight()
                            .fillMaxWidth(animatedProgressWidth)
                            .clip(CircleShape)
                            .background(progressColor)
                    )
                }

                // Vitality Index Row
                val vitality = status.vitality
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 6.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (language == "EN") "Vitality Index" else "Index vitality",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.55f)
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = if (vitality >= 80f) "❤️" else if (vitality >= 40f) "🧡" else "💔",
                            fontSize = 11.sp
                        )
                        Text(
                            text = "${vitality.toInt()}%",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = if (vitality >= 80f) BrandGreenPrimary else if (vitality >= 40f) DarkSlateAccent else AlertCrucialRed
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Action Water Button
                if (isSad || isDead) {
                    Button(
                        onClick = onWater,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("water_plant_button_${plant.id}"),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isDead) DeadSlateGray else AlertCrucialRed,
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(16.dp),
                        enabled = !isWatering
                    ) {
                        Icon(
                            Icons.Default.WaterDrop,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (isWatering) {
                                if (language == "EN") "Nourishing..." else "Polievam..."
                            } else {
                                if (language == "EN") "Water Companion" else "Poliať spoločníka"
                            },
                            fontWeight = FontWeight.Bold
                        )
                    }
                } else {
                    OutlinedButton(
                        onClick = onWater,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("water_plant_button_${plant.id}"),
                        colors = ButtonDefaults.outlinedButtonColors(
                            containerColor = if (isSystemDark) Color.Transparent else Color.White,
                            contentColor = if (isSystemDark) LightPistachioAccent else BrandGreenPrimary
                        ),
                        border = BorderStroke(
                            1.dp,
                            if (isSystemDark) PolishedBorderDark else PolishedBorderLight
                        ),
                        shape = RoundedCornerShape(16.dp),
                        enabled = !isWatering
                    ) {
                        Icon(
                            Icons.Default.WaterDrop,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (isWatering) {
                                if (language == "EN") "Nourishing..." else "Polievam..."
                            } else {
                                if (language == "EN") "Water Companion" else "Poliať spoločníka"
                            },
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            // Beautiful watering droplet rain animation overlays
            if (isWatering) {
                WateringOverlay(
                    language = language,
                    modifier = Modifier
                        .matchParentSize()
                        .clip(RoundedCornerShape(28.dp))
                )
            }
        }
    }
}

// Gorgeous High-Fidelity Canvas Watering animation overlay with interactive particles, magic sparks, and ripples
@Composable
fun WateringOverlay(language: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .background(
                Brush.radialGradient(
                    colors = listOf(
                        Color(0xFF0F172A).copy(alpha = 0.72f),
                        Color(0xFF020617).copy(alpha = 0.94f)
                    )
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        val infiniteTransition = rememberInfiniteTransition(label = "watering_precip")

        // Rotating/tilting angle of watering can
        val tiltingAngle by infiniteTransition.animateFloat(
            initialValue = 0f,
            targetValue = -35f,
            animationSpec = infiniteRepeatable(
                animation = tween(450, easing = FastOutSlowInEasing),
                repeatMode = RepeatMode.Reverse
            ),
            label = "can_tilt"
        )

        // Organic item bouncing
        val itemBouncingY by infiniteTransition.animateFloat(
            initialValue = 0f,
            targetValue = -12f,
            animationSpec = infiniteRepeatable(
                animation = tween(600, easing = FastOutSlowInEasing),
                repeatMode = RepeatMode.Reverse
            ),
            label = "bounce"
        )

        // General progress time ticks to drive continuous particle streams in DrawScope
        val tickTime by infiniteTransition.animateFloat(
            initialValue = 0f,
            targetValue = 1f,
            animationSpec = infiniteRepeatable(
                animation = tween(1800, easing = LinearEasing),
                repeatMode = RepeatMode.Restart
            ),
            label = "time_tick"
        )

        // Glowing pulsating backdrop aura representing energy hydration field
        val auraScale by infiniteTransition.animateFloat(
            initialValue = 0.85f,
            targetValue = 1.15f,
            animationSpec = infiniteRepeatable(
                animation = tween(1200, easing = FastOutSlowInEasing),
                repeatMode = RepeatMode.Reverse
            ),
            label = "aura_pulsate"
        )

        Canvas(modifier = Modifier.fillMaxSize()) {
            val width = size.width
            val height = size.height

            // 1. Draw glowing background magic aura representing life field
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        Color(0xFF22C55E).copy(alpha = 0.28f * auraScale),
                        Color(0xFF3B82F6).copy(alpha = 0.16f * auraScale),
                        Color.Transparent
                    )
                ),
                radius = width * 0.48f * auraScale,
                center = Offset(width * 0.5f, height * 0.62f)
            )

            // Calculate precise nozzle coords of watering can at tilt
            val nozzleX = width * 0.42f
            val nozzleY = height * 0.28f + itemBouncingY

            // 2. Draw multiple falling high-fidelity water droplets with glowing cores
            val waterDropsCount = 22
            for (i in 0 until waterDropsCount) {
                val offsetPhase = (i.toFloat() / waterDropsCount) + tickTime
                val phase = offsetPhase % 1f

                val startX = nozzleX
                val startY = nozzleY
                // Spanning target landing area beautifully
                val endX = width * 0.5f + (i * 3.8f - waterDropsCount * 1.9f) * 1.4f
                val endY = height * 0.76f

                // Interpolated trajectory with wave swaying
                val currentX = startX + (endX - startX) * phase + (Math.sin(phase * Math.PI * 2) * 10f).toFloat()
                val currentY = startY + (endY - startY) * phase

                // Outer glowing blur corona
                drawCircle(
                    color = Color(0x3B38BDF8),
                    radius = 8.dp.toPx() * (1f - phase * 0.15f),
                    center = Offset(currentX, currentY)
                )
                // Inner bright Core Droplet
                drawCircle(
                    color = Color(0xE0F2FE),
                    radius = 3.dp.toPx() * (1f - phase * 0.25f),
                    center = Offset(currentX, currentY)
                )

                // Splash effect at hitting target
                if (phase > 0.82f) {
                    val splashFactor = (phase - 0.82f) / 0.18f
                    val splashR = 14.dp.toPx() * splashFactor
                    // Spray droplets shooting upwards
                    drawCircle(
                        color = Color(0xAA7DD3FC),
                        radius = 1.8.dp.toPx() * (1f - splashFactor),
                        center = Offset(endX - splashR * 0.7f, endY - splashR * 0.6f)
                    )
                    drawCircle(
                        color = Color(0xAA7DD3FC),
                        radius = 1.8.dp.toPx() * (1f - splashFactor),
                        center = Offset(endX + splashR * 0.7f, endY - splashR * 0.6f)
                    )
                    drawCircle(
                        color = Color(0xDDFFFFFF),
                        radius = 1.2.dp.toPx() * (1f - splashFactor),
                        center = Offset(endX + (Math.sin(splashFactor * Math.PI) * 10f).toFloat(), endY - splashR * 0.9f)
                    )
                }
            }

            // 3. Draw magic rising "vitality sparks" and green leaf particles floating upwards in spiraling paths
            val magicCount = 12
            for (m in 0 until magicCount) {
                val magicPhase = (tickTime + (m.toFloat() / magicCount)) % 1f
                val startX = width * 0.45f + (m * 5f)
                val endX = startX + (Math.sin(magicPhase * Math.PI * 6 + m) * 24f).toFloat()
                // Floats up from ground (76% height) to upper-middle part of screen smoothly
                val currentY = height * 0.76f - (height * 0.52f * magicPhase)
                
                val alpha = Math.sin(magicPhase * Math.PI).toFloat().coerceIn(0f, 1f) // organic fade-in and fade-out

                if (m % 3 == 0) {
                    // Golden glowing core spark
                    drawCircle(
                        color = Color(0xFFFBBF24).copy(alpha = alpha * 0.95f),
                        radius = 3.5.dp.toPx(),
                        center = Offset(endX, currentY)
                    )
                    drawCircle(
                        color = Color.White.copy(alpha = alpha * 0.9f),
                        radius = 1.2.dp.toPx(),
                        center = Offset(endX, currentY)
                    )
                } else if (m % 3 == 1) {
                    // Deep energetic emerald light pulse
                    drawCircle(
                        color = Color(0xFF22C55E).copy(alpha = alpha * 0.90f),
                        radius = 4.dp.toPx(),
                        center = Offset(endX, currentY)
                    )
                } else {
                    // Custom double-circle vegetative Leaf particle
                    drawCircle(
                        color = Color(0xFF4ADE80).copy(alpha = alpha * 0.85f),
                        radius = 2.8.dp.toPx(),
                        center = Offset(endX, currentY)
                    )
                    drawCircle(
                        color = Color(0xFF15803D).copy(alpha = alpha * 0.75f),
                        radius = 1.5.dp.toPx(),
                        center = Offset(endX + 1.2.dp.toPx(), currentY - 1.2.dp.toPx())
                    )
                }
            }

            // 4. Concentric water ripples at the base
            val rippleCount = 4
            for (r in 0 until rippleCount) {
                val rPhase = (tickTime + (r.toFloat() / rippleCount)) % 1f
                val rippleRadius = 10.dp.toPx() + rPhase * 44.dp.toPx()
                val rippleAlpha = Math.sin(rPhase * Math.PI).toFloat().coerceIn(0f, 1f) * 0.65f

                drawOval(
                    color = Color(0xFF38BDF8).copy(alpha = rippleAlpha * 0.7f),
                    topLeft = Offset(width * 0.5f - rippleRadius, height * 0.76f - rippleRadius * 0.22f),
                    size = Size(rippleRadius * 2f, rippleRadius * 0.44f),
                    style = androidx.compose.ui.graphics.drawscope.Stroke(width = 2.dp.toPx())
                )
            }
        }

        // Overlay visuals
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding(bottom = 12.dp)
        ) {
            // Animated tilting Watering Can
            Text(
                text = "🚿",
                fontSize = 52.sp,
                modifier = Modifier.graphicsLayer {
                    rotationZ = tiltingAngle
                    translationY = itemBouncingY
                    scaleX = 1.15f
                    scaleY = 1.15f
                }
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = if (language == "EN") "Nourishing..." else "Polievam...",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.ExtraBold,
                color = Color.White,
                letterSpacing = 1.5.sp,
                modifier = Modifier.graphicsLayer {
                    alpha = 0.95f
                }
            )
            Text(
                text = if (language == "EN") "Boosting Vitality! ✨" else "Zvyšujem vitalitu! ✨",
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF4ADE80),
                modifier = Modifier.graphicsLayer {
                    alpha = 0.9f
                }
            )
        }
    }
}

// Segmented Room Solar Settings Card Component
@Composable
fun RoomSunSettingsCard(
    roomName: String,
    currentSunLevel: String,
    onSunLevelChanged: (String) -> Unit,
    language: String
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 20.dp)
            .testTag("room_sun_settings_card"),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
        ),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.12f))
    ) {
        Column(
            modifier = Modifier.padding(14.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(
                    imageVector = Icons.Default.WbSunny,
                    contentDescription = "Solar config icon",
                    tint = Color(0xFFFBBF24),
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = String.format(L10n.t("room_settings", language), roomName),
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = L10n.t("sun_intensity", language),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.75f)
            )
            Spacer(modifier = Modifier.height(10.dp))
            
            // Styled segmented row button triggers
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                val levels = listOf(
                    Triple("LOW", L10n.t("sun_low", language), Color(0xFF38BDF8)),
                    Triple("MEDIUM", L10n.t("sun_medium", language), Color(0xFFFBBF24)),
                    Triple("HIGH", L10n.t("sun_high", language), Color(0xFFF97316))
                )
                
                levels.forEach { (levelKey, label, activeColor) ->
                    val isSelected = currentSunLevel == levelKey
                    Button(
                        onClick = { onSunLevelChanged(levelKey) },
                        modifier = Modifier
                            .weight(1f)
                            .height(34.dp)
                            .testTag("room_sun_btn_$levelKey"),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isSelected) activeColor else MaterialTheme.colorScheme.surface,
                            contentColor = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant
                        ),
                        shape = RoundedCornerShape(8.dp),
                        contentPadding = PaddingValues(horizontal = 2.dp, vertical = 2.dp),
                        border = if (!isSelected) BorderStroke(1.dp, MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.1f)) else null,
                        elevation = if (isSelected) ButtonDefaults.buttonElevation(defaultElevation = 2.dp) else null
                    ) {
                        Text(
                            text = label,
                            fontSize = 10.5.sp,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = when (currentSunLevel) {
                    "LOW" -> L10n.t("sun_desc_low", language)
                    "HIGH" -> L10n.t("sun_desc_high", language)
                    else -> L10n.t("sun_desc_medium", language)
                },
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.65f),
                lineHeight = 13.5.sp
            )
        }
    }
}

// Custom Room Dialog component
@Composable
fun AddRoomDialog(
    language: String,
    onDismiss: () -> Unit,
    onConfirm: (roomName: String) -> Unit
) {
    var roomName by remember { mutableStateOf("") }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = L10n.t("add_room_title", language),
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.titleMedium
            )
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = L10n.t("add_room_desc", language),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                )
                OutlinedTextField(
                    value = roomName,
                    onValueChange = { roomName = it },
                    placeholder = { Text(if (language == "EN") "Kitchen Windowsill" else "Kuchynský parapet") },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = { if (roomName.trim().isNotEmpty()) onConfirm(roomName.trim()) },
                enabled = roomName.trim().isNotEmpty(),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(L10n.t("create_location", language))
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(L10n.t("cancel", language))
            }
        },
        modifier = Modifier.testTag("add_room_dialog")
    )
}

// Upgraded high-performance AddPlantDialog choosing from 500+ items using search and LazyColumn
@Composable
fun AddPlantDialog(
    language: String,
    customRooms: Set<String>,
    currentFilteredRoom: String,
    onDismiss: () -> Unit,
    onConfirm: (name: String, key: String, room: String) -> Unit
) {
    var petName by remember { mutableStateOf("") }
    var selectedRoom by remember { 
        mutableStateOf(if (currentFilteredRoom == "All Rooms") {
            customRooms.sorted().firstOrNull() ?: ""
        } else {
            currentFilteredRoom
        }) 
    }
    
    // Define categories available in modern dynamic catalog
    val categories = listOf(
        "Tropical Foliage",
        "Succulents & Cacti",
        "Flowering Plants",
        "Herbs & Edibles",
        "Ferns & Mosses",
        "Air Purifiers",
        "Orchids & Bromeliads",
        "Carnivorous Plants",
        "Bonsai & Trees",
        "Climbing & Vines"
    )
    var selectedCategory by remember { mutableStateOf("Tropical Foliage") }
    var searchQuery by remember { mutableStateOf("") }
    var isListExpanded by remember { mutableStateOf(false) }
    
    // Filter the 500+ plants by selected category and search query instantly
    val filteredCatalog = remember(selectedCategory, searchQuery) {
        PlantType.entries.filter { plantType ->
            plantType.category == selectedCategory &&
            (searchQuery.isBlank() || 
             plantType.displayName.contains(searchQuery, ignoreCase = true) ||
             plantType.getTranslatedName("SK").contains(searchQuery, ignoreCase = true) ||
             plantType.scientificName.contains(searchQuery, ignoreCase = true))
        }
    }
    
    // Track selected type (init initially to first entry of categories)
    var selectedType by remember { 
        mutableStateOf(PlantType.entries.find { it.category == "Tropical Foliage" } ?: PlantType.PEACE_LILY) 
    }

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(32.dp),
            tonalElevation = 6.dp,
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.85f),
            color = MaterialTheme.colorScheme.background
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Text(
                    text = L10n.t("introduce_title", language),
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.primary
                )

                if (!isListExpanded) {
                    // 1. Nickname Input Field
                    OutlinedTextField(
                        value = petName,
                        onValueChange = { petName = it },
                        label = { Text(L10n.t("nickname_label", language)) },
                        placeholder = { Text(selectedType.getTranslatedName(language)) },
                        modifier = Modifier.fillMaxWidth().testTag("nickname_field"),
                        shape = RoundedCornerShape(12.dp),
                        singleLine = true
                    )

                    // 2. Room Location Selection
                    Column {
                        Text(
                            text = L10n.t("assign_room", language),
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        if (customRooms.isEmpty()) {
                            OutlinedTextField(
                                value = selectedRoom,
                                onValueChange = { selectedRoom = it },
                                placeholder = { Text(if (language == "EN") "Type room name (e.g. Living Room)" else "Zadajte izbu (napr. Obývačka)") },
                                modifier = Modifier.fillMaxWidth().testTag("dialog_inline_room_field"),
                                shape = RoundedCornerShape(12.dp),
                                singleLine = true
                            )
                        } else {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                customRooms.sorted().forEach { room ->
                                    val isRoomSelected = selectedRoom == room
                                    FilterChip(
                                        selected = isRoomSelected,
                                        onClick = { selectedRoom = room },
                                        label = { Text(room, fontSize = 11.sp) },
                                        shape = RoundedCornerShape(8.dp)
                                    )
                                }
                            }
                        }
                    }

                    HorizontalDivider(color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.08f))
                }

                // 3. Category & Search Specimen Selector
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = L10n.t("choose_botanics", language),
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
                    )
                    TextButton(
                        onClick = { isListExpanded = !isListExpanded },
                        contentPadding = PaddingValues(0.dp),
                        modifier = Modifier.height(28.dp)
                    ) {
                        Text(
                            text = if (isListExpanded) {
                                if (language == "EN") "Show Form ↑" else "Zobraziť formulár ↑"
                            } else {
                                if (language == "EN") "Expand Full View ↓" else "Rozbaliť náhľad ↓"
                            },
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }

                // Horizontal Category Roll Selection
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    categories.forEach { category ->
                        val isCatSelected = selectedCategory == category
                        FilterChip(
                            selected = isCatSelected,
                            onClick = { 
                                selectedCategory = category 
                                searchQuery = "" // Reset search when category changes
                                // Auto Select first item in the newly selected category
                                val firstInCat = PlantType.entries.find { it.category == category }
                                if (firstInCat != null) {
                                    selectedType = firstInCat
                                }
                            },
                            label = { 
                                val translatedCat = if (language == "EN") category else {
                                    when (category) {
                                        "Tropical Foliage" -> "Tropické listy"
                                        "Succulents & Cacti" -> "Sukulenty a kaktusy"
                                        "Flowering Plants" -> "Kvitnúce rastliny"
                                        "Herbs & Edibles" -> "Bylinky a plodiny"
                                        "Ferns & Mosses" -> "Kapradiny a machy"
                                        "Air Purifiers" -> "Čističe vzduchu"
                                        "Orchids & Bromeliads" -> "Orchidey a bromélie"
                                        "Carnivorous Plants" -> "Mäsožravé rastliny"
                                        "Bonsai & Trees" -> "Bonzaje a stromy"
                                        "Climbing & Vines" -> "Popínavé rastliny"
                                        else -> category
                                    }
                                }
                                Text(translatedCat, fontSize = 11.sp) 
                            },
                            shape = RoundedCornerShape(8.dp),
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        )
                    }
                }

                // Dynamic Search Bar
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text(L10n.t("search_placeholder", language), fontSize = 12.sp) },
                    modifier = Modifier.fillMaxWidth().height(48.dp),
                    shape = RoundedCornerShape(8.dp),
                    singleLine = true,
                    textStyle = MaterialTheme.typography.bodySmall
                )

                // LazyColumn for 500+ species to enjoy butter-smooth visual scrolling performance
                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.4f))
                        .border(1.dp, MaterialTheme.colorScheme.onSurface.copy(alpha = 0.08f), RoundedCornerShape(12.dp))
                        .padding(4.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    items(filteredCatalog) { plantType ->
                        val isMatched = selectedType.key == plantType.key
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { selectedType = plantType },
                            shape = RoundedCornerShape(10.dp),
                            color = if (isMatched) Color(plantType.secondaryColor).copy(alpha = 0.85f) else Color.Transparent,
                            border = BorderStroke(
                                1.dp,
                                if (isMatched) Color(plantType.primaryColor) else Color.Transparent
                            )
                        ) {
                            Row(
                                modifier = Modifier.padding(10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Text(text = plantType.icon, fontSize = 24.sp)
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = plantType.getTranslatedName(language),
                                        fontWeight = FontWeight.Bold,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = plantType.scientificName,
                                        style = MaterialTheme.typography.labelSmall,
                                        fontFamily = FontFamily.Monospace,
                                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                                    )
                                }
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(6.dp))
                                        .background(Color(plantType.primaryColor).copy(alpha = 0.15f))
                                        .padding(horizontal = 6.dp, vertical = 2.dp)
                                ) {
                                    Text(
                                        text = "${plantType.realWaterDays} " + (if (language == "EN") "d cycle" else "d cyklus"),
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(plantType.primaryColor)
                                    )
                                }
                            }
                        }
                    }
                }

                // Dialog Buttons row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextButton(onClick = onDismiss) {
                        Text(L10n.t("cancel", language))
                    }
                    Spacer(modifier = Modifier.width(6.dp))
                    Button(
                        onClick = {
                            val finalNick = petName.trim().ifEmpty { selectedType.displayName }
                            onConfirm(finalNick, selectedType.key, selectedRoom)
                        },
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary
                        ),
                        modifier = Modifier.testTag("dialog_confirm_button")
                    ) {
                        Text(if (language == "EN") "Seed Plant" else "Zasadiť rastlinu", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

// Bezier curve visualization of soil moisture statistics over the last 10 watering sessions
@Composable
fun HydrationHistoryCurve(
    language: String,
    history: List<Float>,
    primaryColor: Color,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(MaterialTheme.colorScheme.onBackground.copy(alpha = 0.03f))
            .border(1.dp, MaterialTheme.colorScheme.onBackground.copy(alpha = 0.06f), RoundedCornerShape(20.dp))
            .padding(14.dp)
    ) {
        Text(
            text = if (language == "EN") "Hydration Pattern (Last 10 Sessions)" else "Krivka hydratácie (Posledných 10 zálievok)",
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.height(10.dp))
        
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(95.dp)
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val width = size.width
                val height = size.height
                val paddingX = 12.dp.toPx()
                val paddingY = 8.dp.toPx()
                
                val usableWidth = width - 2 * paddingX
                val usableHeight = height - 2 * paddingY
                
                if (history.size < 2) return@Canvas
                
                val pointsCount = history.size
                val stepX = usableWidth / (pointsCount - 1)
                
                fun mapToY(value: Float): Float {
                    val clamped = value.coerceIn(0f, 100f)
                    return height - paddingY - (clamped / 100f) * usableHeight
                }
                
                val curvePath = Path()
                val fillPath = Path()
                
                val startX = paddingX
                val startY = mapToY(history[0])
                
                curvePath.moveTo(startX, startY)
                fillPath.moveTo(startX, height - paddingY)
                fillPath.lineTo(startX, startY)
                
                for (i in 1 until pointsCount) {
                    val currentX = paddingX + i * stepX
                    val currentY = mapToY(history[i])
                    
                    val prevX = paddingX + (i - 1) * stepX
                    val prevY = mapToY(history[i - 1])
                    
                    val controlX1 = prevX + stepX * 0.5f
                    val controlY1 = prevY
                    val controlX2 = prevX + stepX * 0.5f
                    val controlY2 = currentY
                    
                    curvePath.cubicTo(controlX1, controlY1, controlX2, controlY2, currentX, currentY)
                    fillPath.cubicTo(controlX1, controlY1, controlX2, controlY2, currentX, currentY)
                }
                
                val endX = paddingX + (pointsCount - 1) * stepX
                fillPath.lineTo(endX, height - paddingY)
                fillPath.close()
                
                // Area shade
                drawPath(
                    path = fillPath,
                    brush = Brush.verticalGradient(
                        colors = listOf(primaryColor.copy(alpha = 0.25f), Color.Transparent),
                        startY = 0f,
                        endY = height
                    )
                )
                
                // Curve stroke
                drawPath(
                    path = curvePath,
                    color = primaryColor,
                    style = androidx.compose.ui.graphics.drawscope.Stroke(
                        width = 2.5.dp.toPx(),
                        cap = StrokeCap.Round,
                        join = androidx.compose.ui.graphics.StrokeJoin.Round
                    )
                )
                
                // Dashed baseline indicator (50% hydration marker)
                val midY = mapToY(50f)
                drawLine(
                    color = Color.Gray.copy(alpha = 0.2f),
                    start = Offset(paddingX, midY),
                    end = Offset(width - paddingX, midY),
                    strokeWidth = 1.dp.toPx(),
                    pathEffect = androidx.compose.ui.graphics.PathEffect.dashPathEffect(floatArrayOf(10f, 10f), 0f)
                )
                
                // Mini dots
                for (i in 0 until pointsCount) {
                    val pX = paddingX + i * stepX
                    val pY = mapToY(history[i])
                    
                    drawCircle(
                        color = primaryColor.copy(alpha = 0.35f),
                        radius = 4.5.dp.toPx(),
                        center = Offset(pX, pY)
                    )
                    drawCircle(
                        color = primaryColor,
                        radius = 2.5.dp.toPx(),
                        center = Offset(pX, pY)
                    )
                }
            }
        }
        
        Row(
            modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = if (language == "EN") "Earlier" else "Staršie",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.4f)
            )
            Text(
                text = if (language == "EN") "Latest (10th)" else "Posledná (10.)",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.4f),
                fontWeight = FontWeight.Bold
            )
        }
    }
}

// Information dialog for specific plant types, offering advanced boosters and history monitoring docs
@Composable
fun PlantDetailDialog(
    language: String,
    status: PlantStatus,
    onDismiss: () -> Unit,
    onFertilize: () -> Unit,
    onWipeLeaves: () -> Unit
) {
    val info = status.type
    val entity = status.entity

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(32.dp),
            color = MaterialTheme.colorScheme.background,
            tonalElevation = 6.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Headline Specimen Title
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(text = info.icon, fontSize = 38.sp)
                    Column {
                        Text(
                            text = info.getTranslatedName(language),
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.ExtraBold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = (if (language == "EN") "Family: " else "Čeľaď: ") + info.scientificName,
                            style = MaterialTheme.typography.labelSmall,
                            fontFamily = FontFamily.Monospace,
                            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
                        )
                    }
                }

                HorizontalDivider(color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.08f))

                // Vitality Boosting Center
                val vitality = status.vitality
                val hasFBoost = status.hasFertilizerBoost
                val hasWBoost = status.hasWipeBoost
                
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(20.dp))
                        .background(MaterialTheme.colorScheme.onBackground.copy(alpha = 0.02f))
                        .border(1.dp, MaterialTheme.colorScheme.onBackground.copy(alpha = 0.05f), RoundedCornerShape(20.dp))
                        .padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (language == "EN") "Vitality Index & Boosters" else "Index vitality a vylepšenia",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color(info.primaryColor)
                        )
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text("❤️", fontSize = 14.sp)
                            Text(
                                text = "${vitality.toInt()}%",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Black,
                                color = if (vitality >= 80f) BrandGreenPrimary else if (vitality >= 50f) DarkSlateAccent else AlertCrucialRed
                            )
                        }
                    }
                    
                    // Vitality gauge meter
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(6.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.onBackground.copy(alpha = 0.08f))
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxHeight()
                                .fillMaxWidth(vitality / 100f)
                                .clip(CircleShape)
                                .background(
                                    Brush.horizontalGradient(
                                        listOf(AlertCrucialRed, DarkSlateAccent, BrandGreenPrimary)
                                    )
                                )
                        )
                    }
                    
                    // Booster micro descriptions
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(if (hasFBoost) "🧪" else "💤", fontSize = 12.sp)
                            Text(
                                text = if (hasFBoost) {
                                    if (language == "EN") "Fertilized (+10%)" else "Hnojené (+10%)"
                                } else {
                                    if (language == "EN") "Needs Fertilizer" else "Bez hnojiva"
                                },
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = if (hasFBoost) FontWeight.Bold else FontWeight.Normal,
                                color = if (hasFBoost) BrandGreenPrimary else MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)
                            )
                        }
                        
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(if (hasWBoost) "✨" else "💨", fontSize = 12.sp)
                            Text(
                                text = if (hasWBoost) {
                                    if (language == "EN") "Leaves Clean (+10%)" else "Čisté listy (+10%)"
                                } else {
                                    if (language == "EN") "Wipe Needed" else "Zanesené listy"
                                },
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = if (hasWBoost) FontWeight.Bold else FontWeight.Normal,
                                color = if (hasWBoost) BrandGreenPrimary else MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)
                            )
                        }
                    }
                    
                    // Booster action buttons
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = onFertilize,
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (hasFBoost) MaterialTheme.colorScheme.onBackground.copy(alpha = 0.08f) else Color(info.primaryColor),
                                contentColor = if (hasFBoost) MaterialTheme.colorScheme.onBackground.copy(alpha = 0.4f) else Color.White
                            ),
                            enabled = !hasFBoost
                        ) {
                            Text(
                                text = if (hasFBoost) {
                                    if (language == "EN") "Fertilized" else "Hnojené"
                                } else {
                                    if (language == "EN") "Fertilize" else "Hnojiť"
                                },
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        
                        Button(
                            onClick = onWipeLeaves,
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (hasWBoost) MaterialTheme.colorScheme.onBackground.copy(alpha = 0.08f) else Color(info.primaryColor),
                                contentColor = if (hasWBoost) MaterialTheme.colorScheme.onBackground.copy(alpha = 0.4f) else Color.White
                            ),
                            enabled = !hasWBoost
                        ) {
                            Text(
                                text = if (hasWBoost) {
                                    if (language == "EN") "Polished" else "Vyleštené"
                                } else {
                                    if (language == "EN") "Wipe Leaves" else "Utrieť listy"
                                },
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                // Solar Compatibility Row
                val preferredSun = status.preferredSunLevel
                val actualSun = status.roomSunLevel
                val isSunPerfect = preferredSun == actualSun
                val isSunTerrible = (preferredSun == "HIGH" && actualSun == "LOW") || (preferredSun == "LOW" && actualSun == "HIGH")

                val preferredSunFormatted = when (preferredSun) {
                    "LOW" -> if (language == "EN") "Low / Shade ☁️" else "Tieň / Slabé slnko ☁️"
                    "HIGH" -> if (language == "EN") "High / Direct Sun ☀️" else "Priame / Silné slnko ☀️"
                    else -> if (language == "EN") "Medium / Indirect Sun ⛅" else "Stredné / Rozptýlené slnko ⛅"
                }
                
                val actualSunFormatted = when (actualSun) {
                    "LOW" -> if (language == "EN") "Low / Shade ☁️" else "Tieň / Slabé slnko ☁️"
                    "HIGH" -> if (language == "EN") "High / Direct Sun ☀️" else "Priame / Silné slnko ☀️"
                    else -> if (language == "EN") "Medium / Indirect Sun ⛅" else "Stredné / Rozptýlené slnko ⛅"
                }

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(
                            if (isSunPerfect) BrandGreenPrimary.copy(alpha = 0.06f)
                            else if (isSunTerrible) AlertCrucialRed.copy(alpha = 0.06f)
                            else Color(0xFFFBBF24).copy(alpha = 0.06f)
                        )
                        .border(
                            1.dp,
                            if (isSunPerfect) BrandGreenPrimary.copy(alpha = 0.15f)
                            else if (isSunTerrible) AlertCrucialRed.copy(alpha = 0.15f)
                            else Color(0xFFFBBF24).copy(alpha = 0.15f),
                            RoundedCornerShape(16.dp)
                        )
                        .padding(12.dp)
                ) {
                    Text(
                        text = if (language == "EN") "Solar Compatibility" else "Kompatibilita so slnečným svetlom",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = if (isSunPerfect) BrandGreenPrimary else if (isSunTerrible) AlertCrucialRed else Color(0xFFD97706)
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text(
                                text = if (language == "EN") "Preferred Light:" else "Vyžadované svetlo:",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
                            )
                            Text(
                                text = preferredSunFormatted,
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                        }
                        Column(horizontalAlignment = Alignment.End) {
                            Text(
                                text = if (language == "EN") "Room Atmosphere:" else "Svetlo v izbe:",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
                            )
                            Text(
                                text = actualSunFormatted,
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = if (isSunPerfect) {
                            if (language == "EN") "✅ Perfect placement! The plant is absorbing ideal light spectra."
                            else "✅ Perfektné umiestnenie! Izba poskytuje ideálne slnečné spektrum."
                        } else if (isSunTerrible) {
                            if (language == "EN") "❌ Mismatched exposure! Extreme solar light imbalance damages health."
                            else "❌ Nevhodné stanovište! Veľký rozdiel svetla znižuje vitalitu rastliny."
                        } else {
                            if (language == "EN") "⚠️ Moderate balance. Growth and transpiration rates are slightly altered."
                            else "⚠️ Priemerné prostredie. Rýchlosť rastu a vyparovania sú čiastočne oslabené."
                        },
                        style = MaterialTheme.typography.labelSmall,
                        color = if (isSunPerfect) BrandGreenPrimary else if (isSunTerrible) AlertCrucialRed else Color(0xFFD97706),
                        lineHeight = 13.sp
                    )
                }

                // Detailed Bio Description if requested
                Column {
                    Text(
                        text = if (language == "EN") "Specimen Profile" else "Profil exempláru",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color(info.primaryColor)
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = info.getTranslatedDescription(language),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }

                // Botanical Care Tip
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color(info.secondaryColor).copy(alpha = 0.35f))
                        .padding(12.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text("💡", fontSize = 16.sp)
                        Text(
                            text = if (language == "EN") "Horticultural Guideline" else "Záhradnícke pokyny",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color(info.primaryColor)
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = info.getTranslatedCareTip(language),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.8f)
                    )
                }

                // Session History Bezier curve track
                HydrationHistoryCurve(
                    language = language,
                    history = status.wateringHistoryList,
                    primaryColor = Color(info.primaryColor),
                    modifier = Modifier.fillMaxWidth()
                )

                // Schedule statistics
                Column(
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    MetricStatisticRow(
                        label = if (language == "EN") "Thirst Interval" else "Interval zalievania",
                        value = if (language == "EN") "Every ${info.realWaterDays} days" else "Každé ${info.realWaterDays} dni"
                    )
                    MetricStatisticRow(
                        label = if (language == "EN") "Greenhouse Room Location" else "Izbové umiestnenie v skleníku",
                        value = entity.room,
                        isHighlighted = true,
                        highlightColor = Color(info.primaryColor)
                    )
                }

                Button(
                    onClick = onDismiss,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text(if (language == "EN") "Close Specimen" else "Zavrieť exemplár", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun MetricStatisticRow(
    label: String,
    value: String,
    isHighlighted: Boolean = false,
    highlightColor: Color = Color.Unspecified
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = if (isHighlighted) FontWeight.Bold else FontWeight.Normal,
            color = if (isHighlighted) highlightColor else MaterialTheme.colorScheme.onBackground
        )
    }
}
