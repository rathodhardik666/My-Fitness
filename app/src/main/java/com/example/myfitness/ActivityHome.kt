package com.example.myfitness

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.cardview.widget.CardView
import com.example.myfitness.Detail.ABSActivity
import com.example.myfitness.Detail.BicepActivity
import com.example.myfitness.Detail.ForearmActivity
import com.example.myfitness.Detail.LagActivity

class ActivityHome : AppCompatActivity() {
    lateinit var car1 : CardView
    lateinit var card2 : CardView
    lateinit var card3 : CardView
    lateinit var cardLag : CardView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        initView()
        initViewfor()
        initViewabs()
        initViewlag()
    }

    private fun initViewlag() {
        cardLag = findViewById(R.id.cardLag)
        cardLag.setOnClickListener {
            startActivity(Intent(this , LagActivity::class.java))

        }
    }

    private fun initViewabs() {
        card3 = findViewById(R.id.card3)
        card3.setOnClickListener {
            startActivity(Intent(this , ABSActivity::class.java))

        }
    }

    private fun initViewfor() {
        card2 = findViewById(R.id.card2)
        card2.setOnClickListener {
            startActivity(Intent(this , ForearmActivity::class.java))

        }
    }

    private fun initView() {
        car1 = findViewById(R.id.car1)
        car1.setOnClickListener {
                startActivity(Intent(this , BicepActivity::class.java))

        }
    }
}
