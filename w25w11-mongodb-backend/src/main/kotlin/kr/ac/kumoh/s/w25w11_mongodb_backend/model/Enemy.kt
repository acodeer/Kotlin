package kr.ac.kumoh.s.w25w11_mongodb_backend.model

import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document

@Document(collection = "enemies")
data class Enemy(
    @Id val id: String? = null,
    val affiliation: String,
    val class_ : String,
    val name: String,
)
