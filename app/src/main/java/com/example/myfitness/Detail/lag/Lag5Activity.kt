package com.example.myfitness.Detail.lag

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import com.example.myfitness.Detail.LagActivity
import com.example.myfitness.R

class Lag5Activity : AppCompatActivity() {
    lateinit var btnlagback5 : ImageView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lag5)

        initView()

    }

    private fun initView() {
        btnlagback5 = findViewById(R.id.btnlagback5)
        btnlagback5.setOnClickListener {
            startActivity(Intent(this , LagActivity::class.java))
            finish()
        }
    }
}