package com.example.myfitness.Detail.lag

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import com.example.myfitness.Detail.LagActivity
import com.example.myfitness.R

class Lag2Activity : AppCompatActivity() {
    lateinit var btnlagback2 : ImageView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lag2)

        initView()

    }

    private fun initView() {
        btnlagback2 = findViewById(R.id.btnlagback2)
        btnlagback2.setOnClickListener {
            startActivity(Intent(this , LagActivity::class.java))
            finish()
        }
    }
}