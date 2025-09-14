package com.example.myfitness.Detail.lag

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import com.example.myfitness.Detail.LagActivity
import com.example.myfitness.R

class Lag8Activity : AppCompatActivity() {
    lateinit var btnlagback8 : ImageView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lag8)

        initView()

    }

    private fun initView() {
        btnlagback8 = findViewById(R.id.btnlagback8)
        btnlagback8.setOnClickListener {
            startActivity(Intent(this , LagActivity::class.java))
            finish()
        }
    }
}