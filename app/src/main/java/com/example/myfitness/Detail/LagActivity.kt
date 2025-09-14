package com.example.myfitness.Detail

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import androidx.cardview.widget.CardView
import com.example.myfitness.ActivityHome
import com.example.myfitness.Detail.lag.Lag1Activity
import com.example.myfitness.Detail.lag.Lag2Activity
import com.example.myfitness.Detail.lag.Lag3Activity
import com.example.myfitness.Detail.lag.Lag4Activity
import com.example.myfitness.Detail.lag.Lag5Activity
import com.example.myfitness.Detail.lag.Lag6Activity
import com.example.myfitness.Detail.lag.Lag7Activity
import com.example.myfitness.Detail.lag.Lag8Activity
import com.example.myfitness.R

class LagActivity : AppCompatActivity() {
    lateinit var btnbacklag : ImageView
    lateinit var imgcardlag1 : CardView
    lateinit var imgcardlag2 : CardView
    lateinit var imgcardlag3 : CardView
    lateinit var imgcardlag4 : CardView
    lateinit var imgcardlag5 : CardView
    lateinit var imgcardlag6 : CardView
    lateinit var imgcardlag7 : CardView
    lateinit var imgcardlag8 : CardView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.lag_main)

        initView()
        initViewcard1()
        initViewcard2()
        initViewcard3()
        initViewcard4()
        initViewcard5()
        initViewcard6()
        initViewcard7()
        initViewcard8()


    }

    private fun initViewcard8() {
        imgcardlag8 = findViewById(R.id.imgcardlag8)
        imgcardlag8.setOnClickListener {
            startActivity(Intent(this , Lag8Activity::class.java))

        }
    }

    private fun initViewcard7() {
        imgcardlag7 = findViewById(R.id.imgcardlag7)
        imgcardlag7.setOnClickListener {
            startActivity(Intent(this , Lag7Activity::class.java))

        }
    }

    private fun initViewcard6() {
        imgcardlag6 = findViewById(R.id.imgcardlag6)
        imgcardlag6.setOnClickListener {
            startActivity(Intent(this , Lag6Activity::class.java))

        }
    }

    private fun initViewcard5() {
        imgcardlag5 = findViewById(R.id.imgcardlag5)
        imgcardlag5.setOnClickListener {
            startActivity(Intent(this , Lag5Activity::class.java))

        }
    }

    private fun initViewcard4() {
        imgcardlag4 = findViewById(R.id.imgcardlag4)
        imgcardlag4.setOnClickListener {
            startActivity(Intent(this , Lag4Activity::class.java))

        }
    }

    private fun initViewcard3() {
        imgcardlag3 = findViewById(R.id.imgcardlag3)
        imgcardlag3.setOnClickListener {
            startActivity(Intent(this , Lag3Activity::class.java))

        }
    }

    private fun initViewcard2() {
        imgcardlag2 = findViewById(R.id.imgcardlag2)
        imgcardlag2.setOnClickListener {
            startActivity(Intent(this , Lag2Activity::class.java))

        }    }
    private fun initViewcard1() {
        imgcardlag1 = findViewById(R.id.imgcardlag1)
        imgcardlag1.setOnClickListener {
            startActivity(Intent(this , Lag1Activity::class.java))

        }
    }

    private fun initView() {
        btnbacklag = findViewById(R.id.btnbacklag)
        btnbacklag.setOnClickListener {
            startActivity(Intent(this , ActivityHome::class.java))
            finish()
        }
    }
}