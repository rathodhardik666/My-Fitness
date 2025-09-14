package com.example.myfitness.Detail.lag

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import com.example.myfitness.Detail.LagActivity
import com.example.myfitness.R

class Lag7Activity : AppCompatActivity() {
    lateinit var btnlagback7 : ImageView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lag7)

        initView()

    }

    private fun initView() {
        btnlagback7 = findViewById(R.id.btnlagback7)
        btnlagback7.setOnClickListener {
            startActivity(Intent(this , LagActivity::class.java))
            finish()
        }
    }
}