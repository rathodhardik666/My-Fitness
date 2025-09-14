package com.example.myfitness.Detail.forearm

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import com.example.myfitness.Detail.ForearmActivity
import com.example.myfitness.R

class Fore5Activity : AppCompatActivity() {
    lateinit var btnforback5 : ImageView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_fore5)

        initView()
    }

    private fun initView() {
        btnforback5 = findViewById(R.id.btnforback5)
        btnforback5.setOnClickListener {
            startActivity(Intent(this , ForearmActivity::class.java))
            finish()
        }
    }
}