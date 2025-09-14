package com.example.myfitness.Detail.lag

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import com.example.myfitness.Detail.LagActivity
import com.example.myfitness.R

class Lag3Activity : AppCompatActivity() {
    lateinit var btnlagback3 : ImageView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lag3)

        initView()

    }

    private fun initView() {
        btnlagback3 = findViewById(R.id.btnlagback3)
        btnlagback3.setOnClickListener {
            startActivity(Intent(this , LagActivity::class.java))
            finish()
        }
    }
}