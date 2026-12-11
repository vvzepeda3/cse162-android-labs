package com.example.victoria_zepedacse162_1bfragmentlab

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity

// Implements OnHeadlineSelectedListener to receive click events from HeadlineFragment
class MainActivity : AppCompatActivity(),
    HeadlineFragment.OnHeadlineSelectedListener {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Loads layout/activity_main.xml in portrait, layout-land/activity_main.xml in landscape
        setContentView(R.layout.activity_main)

        // fragment_container only exists in the portrait layout
        val container = findViewById<View>(R.id.fragment_container)
        val existing = supportFragmentManager.findFragmentById(R.id.fragment_container)

        if (container != null) {
            // Portrait: start with just the headlines list
            if (existing == null) {
                val tx = supportFragmentManager.beginTransaction()
                // Remove leftover fragments from the landscape layout (after rotating)
                listOf(R.id.headlines_fragment, R.id.news_fragment).forEach { id ->
                    supportFragmentManager.findFragmentById(id)?.let { tx.remove(it) }
                }
                tx.add(R.id.fragment_container, HeadlineFragment()).commit()
            }
        } else if (existing != null) {
            // Landscape: remove leftover fragment from the portrait layout (after rotating)
            supportFragmentManager.beginTransaction().remove(existing).commit()
        }
    }

    // Called when a headline is clicked
    override fun onArticleSelected(position: Int) {
        val newsFragment = supportFragmentManager
            .findFragmentById(R.id.news_fragment) as? NewsFragment

        if (newsFragment != null) {
            // Landscape: NewsFragment is already on screen, just update it
            newsFragment.updateArticleView(position)
        } else {
            // Portrait: swap the headlines list for a NewsFragment showing the article
            val newFragment = NewsFragment().apply {
                arguments = Bundle().apply {
                    putInt(NewsFragment.ARG_POSITION, position)
                }
            }
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, newFragment)
                .addToBackStack(null) // lets the back button return to the list
                .commit()
        }
    }
}