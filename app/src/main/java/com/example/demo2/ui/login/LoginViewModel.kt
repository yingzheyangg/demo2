package com.example.demo2.ui.login

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import com.example.demo2.data.repository.UserRepository

sealed class LoginState {
    data object Idle : LoginState()
    data object Loading : LoginState()
    data object Success : LoginState()
    data class Error(val message: String) : LoginState()
}

class LoginViewModel(app: Application) : AndroidViewModel(app) {
    private val repo = UserRepository(app)

    val loginState = MutableLiveData<LoginState>(LoginState.Idle)

    fun login(username: String, password: String) {
        if (username.isBlank() || password.isBlank()) {
            loginState.value = LoginState.Error("请填写账号和密码")
            return
        }
        loginState.value = LoginState.Loading
        val ok = repo.validateUser(username, password)
        loginState.value = if (ok) LoginState.Success else LoginState.Error("账号或密码错误")
    }
}

