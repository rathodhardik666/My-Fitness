package com.example.myfitness.Detail

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import androidx.cardview.widget.CardView
import com.example.myfitness.ActivityHome
import com.example.myfitness.Detail.forearm.Fore1Activity
import com.example.myfitness.Detail.forearm.Fore2Activity
import com.example.myfitness.Detail.forearm.Fore3Activity
import com.example.myfitness.Detail.forearm.Fore4Activity
import com.example.myfitness.Detail.forearm.Fore5Activity
import com.example.myfitness.Detail.forearm.Fore6Activity
import com.example.myfitness.R

class ForearmActivity : AppCompatActivity() {
    lateinit var imagcardf1 : CardView
    lateinit var imagcardf2 : CardView
    lateinit var imagcardf3 : CardView
    lateinit var imagcardf4 : CardView
    lateinit var imagcardf5 : CardView
    lateinit var imagcardf6 : CardView
    lateinit var btnbackf : ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_forearm)

        initViewf1()
        initViewf2()
        initViewf3()
        initViewf4()
        initViewf5()
        initViewf6()
        initViewbtn()
    }

    private fun initViewf6() {
        imagcardf6 = findViewById(R.id.imagcardf6)
        imagcardf6.setOnClickListener {
            startActivity(Intent(this , Fore6Activity::class.java))
        }
    }

    private fun initViewf5() {
        imagcardf5 = findViewById(R.id.imagcardf5)
        imagcardf5.setOnClickListener {
            startActivity(Intent(this , Fore5Activity::class.java))
        }
    }

    private fun initViewf4() {
        imagcardf4 = findViewById(R.id.imagcardf4)
        imagcardf4.setOnClickListener {
            startActivity(Intent(this , Fore4Activity::class.java))
        }
    }

    private fun initViewf3() {
        imagcardf3 = findViewById(R.id.imagcardf3)
        imagcardf3.setOnClickListener {
            startActivity(Intent(this , Fore3Activity::class.java))
        }
    }

    private fun initViewf2() {
        imagcardf2 = findViewById(R.id.imagcardf2)
        imagcardf2.setOnClickListener {
            startActivity(Intent(this , Fore2Activity::class.java))
        }
    }

    private fun initViewbtn() {
        btnbackf = findViewById(R.id.btnbackf)
        btnbackf.setOnClickListener {
            startActivity(Intent(this , ActivityHome::class.java))
            finish()
        }
    }

    private fun initViewf1() {
        imagcardf1 = findViewById(R.id.imagcardf1)
        imagcardf1.setOnClickListener {
            startActivity(Intent(this , Fore1Activity::class.java))

        }
    }
}