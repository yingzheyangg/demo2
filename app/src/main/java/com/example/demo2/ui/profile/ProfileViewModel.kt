package com.example.demo2.ui.profile

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData

class ProfileViewModel(app: Application) : AndroidViewModel(app) {
    private val prefs = app.getSharedPreferences("profile", Context.MODE_PRIVATE)

    val name = MutableLiveData<String>()
    val sign = MutableLiveData<String>()

    init {
        val n = prefs.getString("name", "用户名") ?: "用户名"
        val s = prefs.getString("sign", "欢迎使用信息App") ?: "欢迎使用信息App"
        name.value = n
        sign.value = s
    }

    fun saveProfile(n: String, s: String) {
        prefs.edit().putString("name", n).putString("sign", s).apply()
        name.value = n
        sign.value = s
    }
}

