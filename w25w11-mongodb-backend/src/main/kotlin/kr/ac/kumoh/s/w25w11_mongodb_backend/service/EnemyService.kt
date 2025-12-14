package kr.ac.kumoh.s.w25w11_mongodb_backend.service

import kr.ac.kumoh.s.w25w11_mongodb_backend.model.Enemy
import kr.ac.kumoh.s.w25w11_mongodb_backend.repository.EnemyRepository
import org.springframework.stereotype.Service

@Service
class EnemyService(
    private val repository: EnemyRepository
) {
    fun getAllEnemy() : List<Enemy> = repository.findAll()
    fun getEnemyId(id : String) : Enemy? = repository.findById(id).orElse(null)

}