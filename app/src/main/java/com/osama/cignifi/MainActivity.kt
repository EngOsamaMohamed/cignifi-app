package com.osama.cignifi

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.osama.cignifi.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        installSplashScreen()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            insets
        }
        binding.btnSignIn4a.setOnClickListener {
            val email = binding.etEmaila.text.toString()
            val password = binding.etPassworda.text.toString()
            if (email.isNotEmpty() || password.isNotEmpty()) {
                if (email == password) {
                    Toast.makeText(this, "Welcome to our app", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(this, "Invalid Email or Password", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}

//        binding.ibtn_google.setOnClickListener {
//            Toast.makeText(this, "Google Sign In Clicked", Toast.LENGTH_SHORT).show()
//        }