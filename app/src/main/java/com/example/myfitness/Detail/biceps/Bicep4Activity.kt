package com.example.myfitness.Detail.biceps

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import com.example.myfitness.Detail.BicepActivity
import com.example.myfitness.R

class Bicep4Activity : AppCompatActivity() {
    lateinit var btnback4 : ImageView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bicep4)

        initView()
    }

    private fun initView() {
        btnback4 = findViewById(R.id.btnback4)
        btnback4.setOnClickListener {
            startActivity(Intent(this , BicepActivity::class.java))
            finish()
        }
    }
}