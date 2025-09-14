package com.example.myfitness.Detail.forearm

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import com.example.myfitness.Detail.ForearmActivity
import com.example.myfitness.R

class Fore3Activity : AppCompatActivity() {
    lateinit var btnforback3 : ImageView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_fore3)

        initView()
    }

    private fun initView() {
        btnforback3 = findViewById(R.id.btnforback3)
        btnforback3.setOnClickListener {
            startActivity(Intent(this , ForearmActivity::class.java))
            finish()
        }
    }
}