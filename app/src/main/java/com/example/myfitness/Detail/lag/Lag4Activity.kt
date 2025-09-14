package com.example.myfitness.Detail.lag

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import com.example.myfitness.Detail.LagActivity
import com.example.myfitness.R

class Lag4Activity : AppCompatActivity() {
    lateinit var btnlagback4 : ImageView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lag4)

        initView()
    }

    private fun initView() {
        btnlagback4 = findViewById(R.id.btnlagback4)
        btnlagback4.setOnClickListener {
            startActivity(Intent(this  , LagActivity::class.java))
            finish()
        }
    }
}