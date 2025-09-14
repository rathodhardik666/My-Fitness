package com.example.myfitness.Detail.forearm

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import com.example.myfitness.Detail.ForearmActivity
import com.example.myfitness.R

class Fore2Activity : AppCompatActivity() {
    lateinit var btnforback2 : ImageView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_fore2)

        initView()
    }

    private fun initView() {
        btnforback2 = findViewById(R.id.btnforback2)
        btnforback2.setOnClickListener {
            startActivity(Intent(this , ForearmActivity::class.java))
            finish()
        }
    }
}