package me.aydgn.direksiyonakademi

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform