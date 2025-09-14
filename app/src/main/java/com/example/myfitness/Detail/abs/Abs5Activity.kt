package com.example.myfitness.Detail.abs

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import com.example.myfitness.Detail.ABSActivity
import com.example.myfitness.R

class Abs5Activity : AppCompatActivity() {
    lateinit var btnabsback5 : ImageView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_abs5)

        initView()

    }

    private fun initView() {
        btnabsback5 = findViewById(R.id.btnabsback5)
        btnabsback5.setOnClickListener {
            startActivity(Intent(this , ABSActivity::class.java))
            finish()
        }
    }
}