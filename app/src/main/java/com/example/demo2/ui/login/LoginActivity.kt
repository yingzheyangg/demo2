package com.example.demo2.ui.login

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.demo2.R
import com.example.demo2.ui.MainActivity

class LoginActivity : AppCompatActivity() {
    private lateinit var etUser: EditText
    private lateinit var etPass: EditText
    private lateinit var btnLogin: Button
    private lateinit var ivWeChat: View
    private lateinit var ivApple: View
    private lateinit var viewModel: LoginViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)

        etUser = findViewById(R.id.etUsername)
        etPass = findViewById(R.id.etPassword)
        btnLogin = findViewById(R.id.btnLogin)
        ivWeChat = findViewById(R.id.btnWeChat)
        ivApple = findViewById(R.id.btnApple)

        viewModel = ViewModelProvider(this)[LoginViewModel::class.java]

        btnLogin.setOnClickListener {
            val user = etUser.text?.toString()?.trim() ?: ""
            val pass = etPass.text?.toString()?.trim() ?: ""
            viewModel.login(user, pass)
        }

        ivWeChat.setOnClickListener {
            Toast.makeText(this, "微信登录点击", Toast.LENGTH_SHORT).show()
        }
        ivApple.setOnClickListener {
            Toast.makeText(this, "Apple登录点击", Toast.LENGTH_SHORT).show()
        }

        viewModel.loginState.observe(this) { state ->
            when (state) {
                is LoginState.Success -> {
                    val intent = Intent(this, MainActivity::class.java)
                    intent.putExtra(MainActivity.EXTRA_OPEN_TAB, MainActivity.TAB_PROFILE)
                    startActivity(intent)
                    finish()
                }
                is LoginState.Error -> Toast.makeText(this, state.message, Toast.LENGTH_SHORT).show()
                else -> {}
            }
        }
    }
}

