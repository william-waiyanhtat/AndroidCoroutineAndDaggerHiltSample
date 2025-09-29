package com.trio.couroutinesample

import kotlinx.coroutines.delay
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserRepository @Inject constructor() {
    suspend fun loadUserName(): String{
        println("UserRepository: Start long operation ...")
        delay(2000)
        println("UserRepository: Operation finished.")
        return "John Doe"
    }
}