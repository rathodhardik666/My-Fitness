package com.example.myfitness.Detail.forearm

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import com.example.myfitness.Detail.ForearmActivity
import com.example.myfitness.R

class Fore1Activity : AppCompatActivity() {
    lateinit var btnforback1 : ImageView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_fore1)

        initView()
    }

    private fun initView() {
        btnforback1 = findViewById(R.id.btnforback1)
        btnforback1.setOnClickListener {
            startActivity(Intent(this , ForearmActivity::class.java))
            finish()
        }
    }
}