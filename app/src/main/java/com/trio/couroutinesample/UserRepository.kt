package com.trio.couroutinesample

import kotlinx.coroutines.delay

class UserRepository {
    suspend fun loadUserName(): String{
        println("UserRepository: Start long operation ...")
        delay(2000)
        println("UserRepository: Operation finished.")
        return "John Doe"
    }
}