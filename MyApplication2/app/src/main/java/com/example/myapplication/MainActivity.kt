package com.example.myapplication

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputLayout

class MainActivity : AppCompatActivity() {

    private var isLoginMode = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val title = findViewById<TextView>(R.id.form_title)
        val btnAction = findViewById<Button>(R.id.btn_action)
        val tvToggle = findViewById<TextView>(R.id.tv_toggle)
        val confirmPasswordLayout = findViewById<TextInputLayout>(R.id.layout_confirm_password)

        tvToggle.setOnClickListener {
            if (isLoginMode) {
                // Switch to Register
                title.text = "Register"
                btnAction.text = "Sign Up"
                tvToggle.text = "Already have an account? Login"
                confirmPasswordLayout.visibility = View.VISIBLE
                isLoginMode = false
            } else {
                // Switch to Login
                title.text = "Login"
                btnAction.text = "Login"
                tvToggle.text = "Don't have an account? Register"
                confirmPasswordLayout.visibility = View.GONE
                isLoginMode = true
            }
        }

        btnAction.setOnClickListener {
            // Add your login/register logic here
        }
    }
}