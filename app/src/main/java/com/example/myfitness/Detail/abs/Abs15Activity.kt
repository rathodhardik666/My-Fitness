package com.example.myfitness.Detail.abs

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import com.example.myfitness.Detail.ABSActivity
import com.example.myfitness.R

class Abs15Activity : AppCompatActivity() {
    lateinit var btnabsback15:ImageView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_abs15)

        initView()

    }

    private fun initView() {
        btnabsback15 = findViewById(R.id.btnabsback15)
        btnabsback15.setOnClickListener {
            startActivity(Intent(this , ABSActivity::class.java))
            finish()
        }
    }
}