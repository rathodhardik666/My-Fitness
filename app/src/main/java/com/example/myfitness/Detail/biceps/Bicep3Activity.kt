package com.example.myfitness.Detail.biceps

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import com.example.myfitness.Detail.BicepActivity
import com.example.myfitness.R

class Bicep3Activity : AppCompatActivity() {
    lateinit var btnback3 : ImageView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bicep3)

        initView()
    }

    private fun initView() {
        btnback3 = findViewById(R.id.btnback3)
        btnback3.setOnClickListener {
            startActivity(Intent(this , BicepActivity::class.java))
            finish()
        }
    }
}