package com.example.myfitness.Detail

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import androidx.cardview.widget.CardView
import com.example.myfitness.ActivityHome
import com.example.myfitness.Detail.abs.Abs10Activity
import com.example.myfitness.Detail.abs.Abs11Activity
import com.example.myfitness.Detail.abs.Abs12Activity
import com.example.myfitness.Detail.abs.Abs13Activity
import com.example.myfitness.Detail.abs.Abs14Activity
import com.example.myfitness.Detail.abs.Abs15Activity
import com.example.myfitness.Detail.abs.Abs1Activity
import com.example.myfitness.Detail.abs.Abs2Activity
import com.example.myfitness.Detail.abs.Abs3Activity
import com.example.myfitness.Detail.abs.Abs4Activity
import com.example.myfitness.Detail.abs.Abs5Activity
import com.example.myfitness.Detail.abs.Abs6Activity
import com.example.myfitness.Detail.abs.Abs7Activity
import com.example.myfitness.Detail.abs.Abs8Activity
import com.example.myfitness.Detail.abs.Abs9Activity
import com.example.myfitness.R

class ABSActivity : AppCompatActivity() {
    lateinit var btnbackabs : ImageView
lateinit var imgcardabs1 : CardView
lateinit var imgcardabs2 : CardView
lateinit var imgcardabs3 : CardView
lateinit var imgcardabs4 : CardView
lateinit var imgcardabs5 : CardView
lateinit var imgcardabs6 : CardView
lateinit var imgcardabs7 : CardView
lateinit var imgcardabs8 : CardView
lateinit var imgcardabs9 : CardView
lateinit var imgcardabs10 : CardView
lateinit var imgcardabs11 : CardView
lateinit var imgcardabs12 : CardView
lateinit var imgcardabs13 : CardView
lateinit var imgcardabs14 : CardView
lateinit var imgcardabs15 : CardView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_absactivity)

        initView1()
        initView2()
        initView3()
        initView4()
        initView5()
        initView6()
        initView7()
        initView8()
        initView9()
        initView10()
        initView11()
        initView12()
        initView13()
        initView14()
        initView15()
        initView()
    }

    private fun initView15() {
        imgcardabs15 = findViewById(R.id.imgcardabs15)
        imgcardabs15.setOnClickListener {
            startActivity(Intent(this , Abs15Activity::class.java))
        }
    }

    private fun initView14() {
        imgcardabs14 = findViewById(R.id.imgcardabs14)
        imgcardabs14.setOnClickListener {
            startActivity(Intent(this , Abs14Activity::class.java))
        }    }

    private fun initView13() {
        imgcardabs13 = findViewById(R.id.imgcardabs13)
        imgcardabs13.setOnClickListener {
            startActivity(Intent(this , Abs13Activity::class.java))
        }
    }

    private fun initView12() {
        imgcardabs12 = findViewById(R.id.imgcardabs12)
        imgcardabs12.setOnClickListener {
            startActivity(Intent(this , Abs12Activity::class.java))
        }
    }

    private fun initView11() {
        imgcardabs11 = findViewById(R.id.imgcardabs11)
        imgcardabs11.setOnClickListener {
            startActivity(Intent(this , Abs11Activity::class.java))
        }
    }

    private fun initView10() {
        imgcardabs10 = findViewById(R.id.imgcardabs10)
        imgcardabs10.setOnClickListener {
            startActivity(Intent(this , Abs10Activity::class.java))
        }
    }

    private fun initView9() {
        imgcardabs9 = findViewById(R.id.imgcardabs9)
        imgcardabs9.setOnClickListener {
            startActivity(Intent(this , Abs9Activity::class.java))
        }
    }

    private fun initView8() {
        imgcardabs8 = findViewById(R.id.imgcardabs8)
        imgcardabs8.setOnClickListener {
            startActivity(Intent(this , Abs8Activity::class.java))
        }
    }

    private fun initView7() {
        imgcardabs7 = findViewById(R.id.imgcardabs7)
        imgcardabs7.setOnClickListener {
            startActivity(Intent(this , Abs7Activity::class.java))
        }
    }

    private fun initView6() {
        imgcardabs6 = findViewById(R.id.imgcardabs6)
        imgcardabs6.setOnClickListener {
            startActivity(Intent(this , Abs6Activity::class.java))
        }
    }

    private fun initView5() {
        imgcardabs5 = findViewById(R.id.imgcardabs5)
        imgcardabs5.setOnClickListener {
            startActivity(Intent(this , Abs5Activity::class.java))

        }
    }

    private fun initView4() {
        imgcardabs4 = findViewById(R.id.imgcardabs4)
        imgcardabs4.setOnClickListener {
            startActivity(Intent(this , Abs4Activity::class.java))
        }
    }

    private fun initView3() {
        imgcardabs3 = findViewById(R.id.imgcardabs3)
        imgcardabs3.setOnClickListener {
            startActivity(Intent(this , Abs3Activity::class.java))

        }
    }

    private fun initView() {
        btnbackabs = findViewById(R.id.btnbackabs)
        btnbackabs.setOnClickListener {
            startActivity(Intent(this , ActivityHome::class.java))
            finish()
        }
    }

    private fun initView2() {
        imgcardabs2 = findViewById(R.id.imgcardabs2)
        imgcardabs2.setOnClickListener {
            startActivity(Intent(this , Abs2Activity::class.java))
        }
    }

    private fun initView1() {
        imgcardabs1  = findViewById(R.id.imgcardabs1)
        imgcardabs1.setOnClickListener {
            startActivity(Intent(this , Abs1Activity::class.java))

        }
    }
}