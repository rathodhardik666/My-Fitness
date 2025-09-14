package com.example.myfitness.Detail.abs

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import com.example.myfitness.Detail.ABSActivity
import com.example.myfitness.R

class Abs13Activity : AppCompatActivity() {
    lateinit var btnabsback13 : ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_abs13)

        initView()
    }

    private fun initView() {
        btnabsback13 = findViewById(R.id.btnabsback13)
        btnabsback13.setOnClickListener {
            startActivity(Intent(this , ABSActivity::class.java))
            finish()
        }
    }
}