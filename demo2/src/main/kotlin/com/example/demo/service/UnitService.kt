package com.example.demo.service

import org.springframework.stereotype.Service

@Service
class UnitService(
    private val repository: UnitRepository
) {
    fun getAllEnemy() = repository.findAll()
    fun getEnemyBylevel(id :Int) = repository.findByLevel(id)
    fun getRandom() = repository.findAll().randomOrNull()

}