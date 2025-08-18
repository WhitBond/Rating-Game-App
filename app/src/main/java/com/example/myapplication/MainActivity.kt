package com.example.myapplication

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // Search components
    private lateinit var searchView: SearchView
    private lateinit var resultTextView: TextView

    // New buttons
    private lateinit var buttonShowAllGames: Button
    private lateinit var buttonGenrePick: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        searchView = findViewById(R.id.searchView)
        resultTextView = findViewById(R.id.resultTextView)

        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                resultTextView.text = "You searched for: $query"
                searchView.clearFocus()
                return true
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                if (newText.isNullOrEmpty()) {
                    resultTextView.text = "Search results will appear here"
                } else {
                    resultTextView.text = "Searching for: $newText"
                }
                return true
            }
        })


        buttonShowAllGames = findViewById(R.id.buttonShowAllGames)
        buttonGenrePick = findViewById(R.id.buttonGenrePick)

        // Set click listeners
        buttonShowAllGames.setOnClickListener {
            Toast.makeText(this, "Loading all games...", Toast.LENGTH_SHORT).show()
            // TODO: Navigate to AllGamesActivity or Fragment
        }

        buttonGenrePick.setOnClickListener {
            Toast.makeText(this, "Opening genre picker...", Toast.LENGTH_SHORT).show()
            // TODO: Open Genre Selection Screen
        }
    }
}