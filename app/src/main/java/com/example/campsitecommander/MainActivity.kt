package com.example.campsitecommander

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var edtName: EditText
    private lateinit var edtCategory: EditText
    private lateinit var edtQty: EditText
    private lateinit var edtComments: EditText
    private lateinit var btnAdd: Button
    private lateinit var btnViewList: Button
    private lateinit var txtTotal: TextView

    private val gearArrayList = ArrayList<String>()
    private var totalItems = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        edtName = findViewById(R.id.edtName)
        edtCategory = findViewById(R.id.edtCategory)
        edtQty = findViewById(R.id.edtQty)
        edtComments = findViewById(R.id.edtComments)
        btnAdd = findViewById(R.id.btnAdd)
        btnViewList = findViewById(R.id.btnViewList)
        txtTotal = findViewById(R.id.txtTotal)

        btnAdd.setOnClickListener {
            addGearItem()
        }

        btnViewList.setOnClickListener {
            val intent = Intent(this, DetailActivity::class.java)
            intent.putStringArrayListExtra("GEAR_LIST", gearArrayList)
            startActivity(intent)
        }
    }

    private fun addGearItem() {
        val name = edtName.text.toString().trim()
        val category = edtCategory.text.toString().trim()
        val qtyStr = edtQty.text.toString().trim()
        val comments = edtComments.text.toString().trim()

        if (name.isEmpty() || category.isEmpty() || qtyStr.isEmpty()) {
            Toast.makeText(this, "Please fill Name, Category and Quantity", Toast.LENGTH_SHORT).show()
            return
        }

        val qty = qtyStr.toIntOrNull()
        if (qty == null || qty <= 0) {
            Toast.makeText(this, "Enter a valid quantity", Toast.LENGTH_SHORT).show()
            return
        }

        val item = "$name - $category - Qty: $qty - $comments"
        gearArrayList.add(item)

        totalItems += qty
        txtTotal.text = "Total Items Packed: $totalItems"

        edtName.text.clear()
        edtCategory.text.clear()
        edtQty.text.clear()
        edtComments.text.clear()

        Toast.makeText(this, "Gear added!", Toast.LENGTH_SHORT).show()
    }
}