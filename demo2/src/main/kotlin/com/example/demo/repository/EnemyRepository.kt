package com.example.demo.repository

import com.example.demo.model.Xcom_Enemy

interface EnemyRepository {
    val Enemy : List<Xcom_Enemy>
    fun save(enemy : Xcom_Enemy)
    fun deleteAll()
}