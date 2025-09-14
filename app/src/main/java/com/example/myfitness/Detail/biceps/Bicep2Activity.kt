package com.example.myfitness.Detail.biceps

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import com.example.myfitness.Detail.BicepActivity
import com.example.myfitness.R

class Bicep2Activity : AppCompatActivity() {
    lateinit var btnback2 : ImageView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bicep2)

        initView()
    }

    private fun initView() {
        btnback2=findViewById(R.id.btnback2)
        btnback2.setOnClickListener {
            startActivity(Intent(this , BicepActivity::class.java))
            finish()
        }
    }
}