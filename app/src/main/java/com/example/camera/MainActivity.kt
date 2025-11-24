package com.example.camera

import android.annotation.SuppressLint
import android.app.ActivityManager
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.view.View
import com.example.camera.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    lateinit var bindingClass: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        bindingClass = ActivityMainBinding.inflate(layoutInflater)
        setContentView(bindingClass.root)


        bindingClass.result.setOnClickListener {
            val resultR = bindingClass.enter.text.toString().toInt()
            Log.i("MyLog", " Result: $resultR")

            when(resultR) {
                in 0..1000 -> {
                    bindingClass.textView.visibility = View.VISIBLE
                    bindingClass.textView.text = "Вы начинающий блогер"
                }
                in 1000..100000 -> {
                    bindingClass.textView.visibility = View.VISIBLE
                    bindingClass.textView.text = "Вы средний блогер"
                }
                else -> {
                    bindingClass.textView.visibility = View.VISIBLE
                    bindingClass.textView.text = "Вы супер звезда!"
                }
            }
        }

    }



}