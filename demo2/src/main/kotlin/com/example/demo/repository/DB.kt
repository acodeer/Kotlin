package com.example.demo.repository

import com.example.demo.model.Xcom_Enemy
import org.springframework.stereotype.Repository

@Repository
class DB : EnemyRepository{
    private val _enemies : MutableList<Xcom_Enemy> = mutableListOf()
    override val Enemy
        get() = _enemies.toList()

    override fun save(enemy: Xcom_Enemy){
        if(_enemies.contains(enemy))
            _enemies.add(enemy)
    }
    override fun deleteAll(){
        _enemies.clear()
    }
}