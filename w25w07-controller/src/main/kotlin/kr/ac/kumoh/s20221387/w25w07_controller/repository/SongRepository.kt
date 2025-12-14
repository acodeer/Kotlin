package kr.ac.kumoh.s20221387.w25w07_controller.repository

import kr.ac.kumoh.s20221387.w25w07_controller.model.Song
import org.springframework.stereotype.Repository

@Repository
class SongRepository {
    private val songs = listOf(
        Song(1 , "Golden" , " HUNTR/X"),
        Song(2 , "Blud valentine" , "NMIXX"),
        Song(3 , "두 사랑" , "다비치")
    )
    fun findAll() = songs
}