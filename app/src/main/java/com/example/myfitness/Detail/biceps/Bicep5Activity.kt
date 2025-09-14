package com.example.myfitness.Detail.biceps

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import com.example.myfitness.Detail.BicepActivity
import com.example.myfitness.R

class Bicep5Activity : AppCompatActivity() {
        lateinit var btnback5 : ImageView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bicep5)

        initView()
    }

    private fun initView() {
        btnback5 = findViewById(R.id.btnback5)
        btnback5.setOnClickListener {
            startActivity(Intent(this , BicepActivity::class.java))
            finish()
        }
    }
}