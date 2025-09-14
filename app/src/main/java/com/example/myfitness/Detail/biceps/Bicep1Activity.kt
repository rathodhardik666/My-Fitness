package com.example.myfitness.Detail.biceps

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import com.example.myfitness.Detail.BicepActivity
import com.example.myfitness.R

class Bicep1Activity : AppCompatActivity() {
    lateinit var btnback1 : ImageView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bicep1)

        initView()
    }

    private fun initView() {
        btnback1 = findViewById(R.id.btnback1)
        btnback1.setOnClickListener {
            startActivity(Intent(this , BicepActivity::class.java))
            finish()
        }

    }
}