package kr.ac.kumoh.s.w25w11_mongodb_backend.controller

import kr.ac.kumoh.s.w25w11_mongodb_backend.model.Enemy
import kr.ac.kumoh.s.w25w11_mongodb_backend.service.EnemyService
import org.springframework.web.bind.annotation.CrossOrigin
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/enemies")
@CrossOrigin(origins = ["*"])
class Controller(private val service: EnemyService) {
    @GetMapping
    fun getAllEnemy() : List<Enemy> = service.getAllEnemy()

    @GetMapping("/{id}")
    fun getEnemyById(@PathVariable id : String) : Enemy? = service.getEnemyId(id)
}