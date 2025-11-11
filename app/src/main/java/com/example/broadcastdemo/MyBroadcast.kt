package com.example.broadcastdemo

import android.app.Activity
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.widget.TextView

class MyBroadcast(var textView: TextView): BroadcastReceiver() {
    override fun onReceive(context: Context?, intent: Intent?) {
        var battery = intent?.getIntExtra("level", 0)

        //method 1
//        if (battery!! > 0)
//            textView.text = battery.toString()
//        else
//            " "

        //method 2
        textView.text = if (battery!! > 0) battery.toString() else "0"
    }
}