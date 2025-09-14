package com.example.myfitness.Detail.abs

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import com.example.myfitness.Detail.ABSActivity
import com.example.myfitness.R

class Abs3Activity : AppCompatActivity() {
    lateinit var btnabsback3 : ImageView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_abs3)

        initView()
    }

    private fun initView() {
        btnabsback3 = findViewById(R.id.btnabsback3)
        btnabsback3.setOnClickListener {
            startActivity(Intent(this , ABSActivity::class.java))
            finish()

        }
    }
}