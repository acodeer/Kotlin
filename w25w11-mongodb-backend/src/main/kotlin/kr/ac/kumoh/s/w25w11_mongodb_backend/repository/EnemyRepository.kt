package kr.ac.kumoh.s.w25w11_mongodb_backend.repository

import kr.ac.kumoh.s.w25w11_mongodb_backend.model.Enemy
import org.springframework.data.mongodb.repository.MongoRepository

interface EnemyRepository : MongoRepository<Enemy , String> {
    fun findByName(name : String) : List<Enemy>
}