package com.example.myfitness.Detail.abs

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import com.example.myfitness.Detail.ABSActivity
import com.example.myfitness.R

class Abs8Activity : AppCompatActivity() {
    lateinit var btnabsback8 : ImageView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_abs8)

        iniView()

    }

    private fun iniView() {
        btnabsback8 = findViewById(R.id.btnabsback8)
        btnabsback8.setOnClickListener {
            startActivity(Intent(this , ABSActivity::class.java))
            finish()
        }
    }
}