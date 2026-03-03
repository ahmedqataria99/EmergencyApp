package com.emergencyapp

import android.os.Bundle
import androidx.activity.addCallback
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val emergencyList = arrayListOf<Emergency>(
        )
        emergencyList.add(Emergency(R.drawable.baseline_child_care_24,
            getString(R.string.child_care), "16000"))
        emergencyList.add(Emergency(R.drawable.baseline_local_fire_department_24,
            getString(R.string.fire_department), "180"))
        emergencyList.add(Emergency(R.drawable.police, getString(R.string.police), "122"))

        val adapter = EmergencyAdapter(this, emergencyList)
        val recyclerView = findViewById<RecyclerView>(R.id.recycler_view)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        onBackPressedDispatcher.addCallback(this) {
            val exit = ExitDialog()
            exit.isCancelable = false
            exit.show(supportFragmentManager, null)
        }
    }



}