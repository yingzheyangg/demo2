package com.example.demo2.data.repository

import android.content.Context
import com.example.demo2.data.UserDbHelper

class UserRepository(private val context: Context) {
    private val db by lazy { UserDbHelper(context) }

    fun validateUser(username: String, password: String): Boolean =
        db.validateUser(username, password)

    fun createUser(username: String, password: String): Boolean =
        db.createUser(username, password)
}

