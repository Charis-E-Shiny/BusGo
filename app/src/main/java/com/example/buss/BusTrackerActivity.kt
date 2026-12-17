package com.example.buss

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ImageButton
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomnavigation.BottomNavigationView

class BusTrackerActivity : AppCompatActivity() {

    private val routes = listOf("Select Route", "201R (Majestic)", "335E (KBS)", "500C (Silk Board)")
    private lateinit var routeSpinner: Spinner
    private lateinit var statusTextView: TextView
    private lateinit var scheduleRecyclerView: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bus_tracker)

        findViewById<ImageButton>(R.id.btnBack).setOnClickListener {
            finish()
        }

        routeSpinner = findViewById(R.id.routeSpinner)
        statusTextView = findViewById(R.id.statusTextView)
        scheduleRecyclerView = findViewById(R.id.scheduleRecyclerView)

        findViewById<Button>(R.id.btnOfficialBmtc).setOnClickListener {
            val portalIntent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse(getString(R.string.official_bmtc_portal_url))
            )
            try {
                startActivity(portalIntent)
            } catch (e: ActivityNotFoundException) {
                Toast.makeText(this, R.string.no_browser_available, Toast.LENGTH_SHORT).show()
            }
        }

        setupSpinner()
        scheduleRecyclerView.layoutManager = LinearLayoutManager(this)

        setupBottomNavigation()
    }

    private fun setupBottomNavigation() {
        val bottomNavigation: BottomNavigationView = findViewById(R.id.bottomNavigation)
        // Bus Tracker is a sub-page, but we show the footer for navigation consistency
        // Since it's not a main tab, we can leave selectedItem as none or home
        bottomNavigation.selectedItemId = R.id.nav_home 

        bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    startActivity(Intent(this, HomeActivity::class.java))
                    finish()
                    true
                }
                R.id.nav_search -> {
                    startActivity(Intent(this, RouteSearchActivity::class.java))
                    finish()
                    true
                }
                R.id.nav_favorites -> {
                    startActivity(Intent(this, FavouritesActivity::class.java))
                    finish()
                    true
                }
                R.id.nav_profile -> {
                    startActivity(Intent(this, ProfileActivity::class.java))
                    finish()
                    true
                }
                else -> false
            }
        }
    }

    private fun setupSpinner() {
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, routes)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        routeSpinner.adapter = adapter

        routeSpinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                if (position == 0) {
                    statusTextView.visibility = View.GONE
                    scheduleRecyclerView.adapter = null
                    return
                }

                showSampleSchedule()
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }
    }

    private fun showSampleSchedule() {
        val selectedRoute = routeSpinner.selectedItem.toString()
        statusTextView.text = getString(R.string.sample_schedule_status, selectedRoute)
        statusTextView.visibility = View.VISIBLE

        val sampleSchedules = listOf(
            BusSchedule("10:00 AM", "Electronic City", "Sample"),
            BusSchedule("10:15 AM", "Silk Board", "Sample"),
            BusSchedule("10:30 AM", "HSR Layout", "Sample"),
            BusSchedule("10:45 AM", "Koramangala", "Sample")
        )
        scheduleRecyclerView.adapter = BusScheduleAdapter(sampleSchedules)
    }

    class BusScheduleAdapter(private val schedules: List<BusSchedule>) :
        RecyclerView.Adapter<BusScheduleAdapter.ViewHolder>() {

        class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
            val timeTextView: TextView = view.findViewById(R.id.timeTextView)
            val stopNameTextView: TextView = view.findViewById(R.id.stopNameTextView)
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            val view = LayoutInflater.from(parent.context).inflate(R.layout.item_bus_schedule, parent, false)
            return ViewHolder(view)
        }

        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            val item = schedules[position]
            holder.timeTextView.text = item.arrivalTime
            holder.stopNameTextView.text = item.stopName
        }

        override fun getItemCount() = schedules.size
    }
}
