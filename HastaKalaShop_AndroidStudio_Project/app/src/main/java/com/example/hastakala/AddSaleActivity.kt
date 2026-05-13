package com.example.hastakala

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.hastakala.databinding.ActivityAddSaleBinding

class AddSaleActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddSaleBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityAddSaleBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSave.setOnClickListener {
            Toast.makeText(this, "Sale Saved", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}