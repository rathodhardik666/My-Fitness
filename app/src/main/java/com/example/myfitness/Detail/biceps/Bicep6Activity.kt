package com.example.myfitness.Detail.biceps

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import com.example.myfitness.Detail.BicepActivity
import com.example.myfitness.R

class Bicep6Activity : AppCompatActivity() {
    lateinit var btnback6 : ImageView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bicep6)


        initView()
    }

    private fun initView() {
        btnback6 = findViewById(R.id.btnback6)
        btnback6.setOnClickListener {
            startActivity(Intent(this , BicepActivity::class.java))
            finish()
        }
    }
}