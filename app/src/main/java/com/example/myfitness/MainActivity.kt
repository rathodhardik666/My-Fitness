package com.example.myfitness

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.Handler
import android.os.Looper

class MainActivity : AppCompatActivity() {
    val SCRINTIMEOUT = 3000
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        initView()
    }

    private fun initView() {
        Handler(Looper.getMainLooper())
            .postDelayed(
                {
                    startActivity(Intent(this , ActivityHome ::class.java))
                    finish()

                },SCRINTIMEOUT.toLong())
    }
}