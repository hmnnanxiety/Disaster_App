package com.example.disasterapp

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.disasterapp.databinding.ActivityMainBinding



class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // set binding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // generate data dummy
        val disasters = generateDummy()

        // init adapter dengan klik listener
        val adapterDisaster = DisasterAdapter(disasters) { disaster ->
            Toast.makeText(
                this@MainActivity,
                "You clicked on ${disaster.Disastername}",
                Toast.LENGTH_SHORT
            ).show()
        }

        // assign adapter ke RecyclerView
        with(binding) {
//            rvDisaster.apply {
//                adapter = adapterDisaster
//                layoutManager = LinearLayoutManager(this@MainActivity)
//            }
            rvDisaster.apply {
                adapter = adapterDisaster
                layoutManager = GridLayoutManager(this@MainActivity,2)
            }
        }
    }

    private fun generateDummy(): List<Disaster> {
        return listOf(
            Disaster("Earthquake", "Natural"),
            Disaster("Flood", "Natural"),
            Disaster("Radiation", "Man-made"),
            Disaster("Tornado", "Natural"),
            Disaster("Tsunami", "Natural"),
            Disaster("Volcanic Eruption", "Natural"),
            Disaster("Crime", "Man-made"),
            Disaster("Vandalism", "Man-made"),
            Disaster("Anarcism", "Man-made")
        )
    }
}
