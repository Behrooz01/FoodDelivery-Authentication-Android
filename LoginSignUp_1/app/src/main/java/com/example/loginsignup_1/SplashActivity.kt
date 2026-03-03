package com.example.loginsignup_1

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.loginsignup_1.databinding.ActivityMainBinding
import com.example.loginsignup_1.databinding.ActivitySignUpBinding
import com.example.loginsignup_1.databinding.ActivitySplashBinding
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class SplashActivity : AppCompatActivity() {

    lateinit var binding: ActivitySplashBinding
    lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        initAuth()

    }

    private fun initAuth() {
        auth = FirebaseAuth.getInstance()
    }

    override fun onStart() {
        super.onStart()

        lifecycleScope.launch {

            delay(2000) // splash delay (2 sec)

            checkUser()
        }
    }

    private fun checkUser() {

        val user = auth.currentUser

        if (user != null) {

            // Sync with Firebase server
            user.reload().addOnCompleteListener {

                if (auth.currentUser != null) {
                    startActivity(Intent(this, MainActivity::class.java))
                } else {
                    auth.signOut()
                    startActivity(Intent(this, LoginActivity::class.java))
                }

                finish()
            }

        } else {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }
}