package com.example.campsitecommander

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // Declare views - must match XML IDs
    private lateinit var etGearName: EditText
    private lateinit var etCategory: EditText
    private lateinit var etQuantity: EditText
    private lateinit var etComments: EditText
    private lateinit var btnAdd: Button
    private lateinit var btnViewList: Button
    private lateinit var txtTotal: TextView

    // Store gear items
    private val gearArrayList = ArrayList<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Link XML views - IDs must match activity_main.xml exactly
        etGearName = findViewById(R.id.etGearName)
        etCategory = findViewById(R.id.etCategory)
        etQuantity = findViewById(R.id.etQuantity)
        etComments = findViewById(R.id.etComments)
        btnAdd = findViewById(R.id.btnAdd)
        btnViewList = findViewById(R.id.btnViewList)
        txtTotal = findViewById(R.id.txtTotal)

        // Add Gear button click
        btnAdd.setOnClickListener {
            addGearItem()
        }

        // View List button click
        btnViewList.setOnClickListener {
            val intent = Intent(this, DetailActivity::class.java)
            intent.putStringArrayListExtra("GEAR_LIST", gearArrayList)
            startActivity(intent)
        }
    }

    private fun addGearItem() {
        val name = etGearName.text.toString().trim()
        val category = etCategory.text.toString().trim()
        val qty = etQuantity.text.toString().trim()
        val comments = etComments.text.toString().trim()

        // Basic validation
        if (name.isEmpty() || category.isEmpty() || qty.isEmpty()) {
            Toast.makeText(this, "Please fill Gear Name, Category, and Quantity", Toast.LENGTH_SHORT).show()
            return
        }

        // Format: Name | Category | Qty | Comments
        val gearItem = "$name | $category | Qty: $qty | $comments"
        gearArrayList.add(gearItem)

        // Update total
        txtTotal.text = "Total Items Packed: ${gearArrayList.size}"

        // Clear fields
        etGearName.text.clear()
        etCategory.text.clear()
        etQuantity.text.clear()
        etComments.text.clear()

        Toast.makeText(this, "Gear Added!", Toast.LENGTH_SHORT).show()
    }
}