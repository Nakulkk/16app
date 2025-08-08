package com.example.a16app

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.ListView

class MainActivity : AppCompatActivity() {

    lateinit var arrayList: ArrayList<User>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val names = arrayOf("Name1", "Name2", "Name3")
        val messages = arrayOf("Message1", "Message2", "Message3")
        val images = intArrayOf(R.drawable.pic11, R.drawable.pic3, R.drawable.pic4, )

        arrayList = ArrayList()
        for (i in names.indices) {
            val user = User(names[i], messages[i], images[i])
            arrayList.add(user)
        }

        val listView = findViewById<ListView>(R.id.listview1)
        listView.adapter = Adapter(this, arrayList)
        listView.isClickable = true



    }
}