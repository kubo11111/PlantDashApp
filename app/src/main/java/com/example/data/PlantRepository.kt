package com.example.data

import kotlinx.coroutines.flow.Flow

class PlantRepository(private val plantDao: PlantDao) {
    val allPlants: Flow<List<PlantEntity>> = plantDao.getAllPlants()

    suspend fun insertPlant(plant: PlantEntity) {
        plantDao.insertPlant(plant)
    }

    suspend fun updatePlant(plant: PlantEntity) {
        plantDao.updatePlant(plant)
    }

    suspend fun deletePlant(id: Int) {
        plantDao.deletePlantById(id)
    }
}
