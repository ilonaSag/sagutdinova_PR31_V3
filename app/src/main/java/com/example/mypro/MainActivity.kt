package com.example.mypro

import android.content.Intent
import android.content.SharedPreferences
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AlertDialog


class MainActivity : AppCompatActivity() {
    private lateinit var etLogin: EditText
    private lateinit var etPassword: EditText
    private lateinit var btnLogin: Button
    private lateinit var sharedPreferences: SharedPreferences

    companion object {
        private const val PREF_NAME = "LoginPrefs"
        private const val KEY_LOGIN = "login"
        private const val KEY_PASSWORD = "password"
        private const val KEY_FIRST_RUN = "first_run"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etLogin = findViewById(R.id.etLogin)
        etPassword = findViewById(R.id.etPassword)
        btnLogin = findViewById(R.id.btnLogin)

        sharedPreferences = getSharedPreferences(PREF_NAME, MODE_PRIVATE)

        btnLogin.setOnClickListener {
            val login = etLogin.text.toString().trim()
            val password = etPassword.text.toString().trim()

            if (login.isEmpty() || password.isEmpty()) {
                showAlertDialog("Введите логин и пароль")
                return@setOnClickListener
            }

            val isFirstRun = sharedPreferences.getBoolean(KEY_FIRST_RUN, true)
            val savedLogin = sharedPreferences.getString(KEY_LOGIN, "")
            val savedPassword = sharedPreferences.getString(KEY_PASSWORD, "")

            if (isFirstRun) {
                sharedPreferences.edit().apply {
                    putString(KEY_LOGIN, login)
                    putString(KEY_PASSWORD, password)
                    putBoolean(KEY_FIRST_RUN, false)
                    apply()
                }
                navigateToCalculator()
            } else {
                if (login == savedLogin && password == savedPassword) {
                    navigateToCalculator()
                } else {
                    showAlertDialog("Неверный логин или пароль")
                }
            }
        }
    }

    private fun showAlertDialog(message: String) {
        AlertDialog.Builder(this)
            .setTitle("Ошибка")
            .setMessage(message)
            .setPositiveButton("OK", null)
            .show()
    }

    private fun navigateToCalculator() {
        val intent = Intent(this, CountActivity::class.java)
        startActivity(intent)
        finish()
    }

    private fun clearSavedData() {
        sharedPreferences.edit().apply {
            remove(KEY_LOGIN)
            remove(KEY_PASSWORD)
            putBoolean(KEY_FIRST_RUN, true)
            apply()
        }
    }
}