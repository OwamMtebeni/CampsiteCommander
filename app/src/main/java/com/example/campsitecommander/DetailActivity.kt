package com.example.campsitecommander

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val lvGearList: ListView = findViewById(R.id.lvGearList)
        val btnBack: Button = findViewById(R.id.btnBack)

        // Get the list from MainActivity
        val gearList = intent.getStringArrayListExtra("GEAR_LIST")

        if (gearList != null && gearList.isNotEmpty()) {
            // Show list in ListView
            val adapter = ArrayAdapter(
                this,
                android.R.layout.simple_list_item_1,
                gearList
            )
            lvGearList.adapter = adapter
        } else {
            // Show empty message if no items
            val emptyList = arrayListOf("No gear packed yet!")
            val adapter = ArrayAdapter(
                this,
                android.R.layout.simple_list_item_1,
                emptyList
            )
            lvGearList.adapter = adapter
        }

        // Back button
        btnBack.setOnClickListener {
            finish() // Closes DetailActivity and returns to MainActivity
        }
    }
}