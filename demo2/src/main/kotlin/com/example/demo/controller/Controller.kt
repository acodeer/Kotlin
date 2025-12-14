package com.example.demo.controller

import com.example.demo.service.UnitService
import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.GetMapping

@Controller
class Controller(
    private val service: UnitService
) {
    @GetMapping("/")
        fun getXcom2() : String {
            return "random"
        }

    @GetMapping("/enemy")
    fun getRandomEnemy(model: Model) : String {
        model.addAttribute(
            "enemy",
            "lancer.webp"
        )
        return "random"
    }
}