package com.example.myfitness.Detail.forearm

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import com.example.myfitness.Detail.ForearmActivity
import com.example.myfitness.R

class Fore6Activity : AppCompatActivity() {
    lateinit var btnforback6 : ImageView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_fore6)

        initView()

    }

    private fun initView() {
        btnforback6 = findViewById(R.id.btnforback6)
        btnforback6.setOnClickListener {
            startActivity(Intent(this , ForearmActivity::class.java))
            finish()
        }
    }
}