package com.example.myfitness.Detail.abs

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import com.example.myfitness.Detail.ABSActivity
import com.example.myfitness.R

class Abs11Activity : AppCompatActivity() {
    lateinit var  btnabsback11 : ImageView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_abs11)

        initView()

    }

    private fun initView() {
        btnabsback11 = findViewById(R.id.btnabsback11)
        btnabsback11.setOnClickListener {
            startActivity(Intent(this , ABSActivity::class.java))
            finish()
        }
    }
}