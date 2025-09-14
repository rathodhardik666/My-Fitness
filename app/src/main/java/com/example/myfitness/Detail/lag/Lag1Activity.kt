package com.example.myfitness.Detail.lag

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import com.example.myfitness.Detail.LagActivity
import com.example.myfitness.R

class Lag1Activity : AppCompatActivity() {
    lateinit var btnlagback1 : ImageView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lag1)

        initView()

    }

    private fun initView() {
        btnlagback1 = findViewById(R.id.btnlagback1)
        btnlagback1.setOnClickListener {
            startActivity(Intent(this , LagActivity::class.java))
            finish() 
        }
    }
}