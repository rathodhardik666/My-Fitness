package com.example.myfitness.Detail

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import androidx.cardview.widget.CardView
import com.example.myfitness.ActivityHome
import com.example.myfitness.Detail.biceps.Bicep10Activity
import com.example.myfitness.Detail.biceps.Bicep11Activity
import com.example.myfitness.Detail.biceps.Bicep1Activity
import com.example.myfitness.Detail.biceps.Bicep2Activity
import com.example.myfitness.Detail.biceps.Bicep3Activity
import com.example.myfitness.Detail.biceps.Bicep4Activity
import com.example.myfitness.Detail.biceps.Bicep5Activity
import com.example.myfitness.Detail.biceps.Bicep6Activity
import com.example.myfitness.Detail.biceps.Bicep7Activity
import com.example.myfitness.Detail.biceps.Bicep8Activity
import com.example.myfitness.Detail.biceps.Bicep9Activity
import com.example.myfitness.R

class BicepActivity : AppCompatActivity() {
        lateinit var btnback : ImageView
        lateinit var imgcard1 : CardView
        lateinit var imgcard2 : CardView
        lateinit var imgcard3 : CardView
        lateinit var imgcard4 : CardView
        lateinit var imgcard5 : CardView
        lateinit var imgcard6 : CardView
        lateinit var imgcard7 : CardView
        lateinit var imgcard8 : CardView
        lateinit var imgcard9 : CardView
        lateinit var imgcard10 : CardView
        lateinit var imgcard11 : CardView


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bicep)

        initView()
        initCard1()
        initCard2()
        initCard3()
        initCard4()
        initCard5()
        initCard6()
        initCard7()
        initCard8()
        initCard9()
        initCard10()
        initCard11()

    }

    private fun initCard11() {
        imgcard11 = findViewById(R.id.imgcard11)
        imgcard11.setOnClickListener {
            startActivity(Intent(this , Bicep11Activity::class.java))
        }
    }

    private fun initCard10() {
        imgcard10 =findViewById(R.id.imgcard10)
        imgcard10.setOnClickListener {
            startActivity(Intent(this , Bicep10Activity::class.java))

        }
    }

    private fun initCard9() {
        imgcard9 = findViewById(R.id.imgcard9)
        imgcard9.setOnClickListener {
            startActivity(Intent(this , Bicep9Activity::class.java))
        }
    }

    private fun initCard8() {
        imgcard8 = findViewById(R.id.imgcard8)
        imgcard8.setOnClickListener {
            startActivity(Intent(this , Bicep8Activity::class.java))
        }
    }

    private fun initCard7() {
        imgcard7 = findViewById(R.id.imgcard7)
        imgcard7.setOnClickListener {
            startActivity(Intent(this , Bicep7Activity::class.java))
        }
    }
    private fun initCard6() {
        imgcard6 = findViewById(R.id.imgcard6)
        imgcard6.setOnClickListener {
            startActivity(Intent(this , Bicep6Activity::class.java))

        }
    }

    private fun initCard5() {
        imgcard5 = findViewById(R.id.imgcard5)
        imgcard5.setOnClickListener {
            startActivity(Intent(this , Bicep5Activity::class.java))
        }
    }

    private fun initCard4() {
        imgcard4 = findViewById(R.id.imgcard4)
        imgcard4.setOnClickListener {
            startActivity(Intent(this , Bicep4Activity::class.java))

        }
    }

    private fun initCard3() {
        imgcard3 = findViewById(R.id.imgcard3)
        imgcard3.setOnClickListener {
            startActivity(Intent(this , Bicep3Activity::class.java))

        }
    }

    private fun initCard2() {
        imgcard2 = findViewById(R.id.imgcard2)
        imgcard2.setOnClickListener {
            startActivity(Intent(this , Bicep2Activity::class.java))

        }
    }

    private fun initCard1() {
        imgcard1 = findViewById(R.id.imgcard1)
        imgcard1.setOnClickListener {
            startActivity(Intent(this , Bicep1Activity::class.java))

        }
    }

    private fun initView() {
        btnback = findViewById(R.id.btnback)
        btnback.setOnClickListener {
            startActivity(Intent(this , ActivityHome::class.java))
            finish()
        }

    }
}