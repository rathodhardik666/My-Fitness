package com.example.myfitness.Detail.lag

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import com.example.myfitness.Detail.LagActivity
import com.example.myfitness.R

class Lag6Activity : AppCompatActivity() {
    lateinit var btnlagback6 : ImageView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lag6)

        initView()

    }

    private fun initView() {
        btnlagback6 = findViewById(R.id.btnlagback6)
        btnlagback6.setOnClickListener {
                startActivity(Intent(this , LagActivity::class.java))
            finish()
        }
    }
}