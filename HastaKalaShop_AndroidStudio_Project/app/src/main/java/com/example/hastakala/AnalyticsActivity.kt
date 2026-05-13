package com.example.hastakala

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.hastakala.databinding.ActivityAnalyticsBinding
import com.github.mikephil.charting.data.BarData
import com.github.mikephil.charting.data.BarDataSet
import com.github.mikephil.charting.data.BarEntry

class AnalyticsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAnalyticsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityAnalyticsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val entries = ArrayList<BarEntry>()
        entries.add(BarEntry(1f, 5000f))
        entries.add(BarEntry(2f, 7000f))
        entries.add(BarEntry(3f, 9000f))

        val dataSet = BarDataSet(entries, "Weekly Sales")
        binding.barChart.data = BarData(dataSet)
        binding.barChart.invalidate()

        binding.tvBestProduct.text = "Best Selling Product: Banana Bag"
        binding.tvBestColor.text = "Most Profitable Color: Red"
        binding.tvProfit.text = "Estimated Profit: ₹15000"
    }
}