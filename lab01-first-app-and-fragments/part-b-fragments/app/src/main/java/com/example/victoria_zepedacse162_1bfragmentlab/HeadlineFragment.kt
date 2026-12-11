package com.example.victoria_zepedacse162_1bfragmentlab

import android.content.Context
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.fragment.app.ListFragment

class HeadlineFragment : ListFragment() {

    // Interface for MainActivity to implement
    interface OnHeadlineSelectedListener {
        fun onArticleSelected(position: Int)
    }

    // Reference to the callback (MainActivity)
    private var mCallback: OnHeadlineSelectedListener? = null

    // Connect Fragment to Activity, verify interface is implemented
    override fun onAttach(context: Context) {
        super.onAttach(context)
        try {
            mCallback = context as OnHeadlineSelectedListener
        } catch (e: ClassCastException) {
            throw ClassCastException("$context must implement OnHeadlineSelectedListener")
        }
    }

    // Load headlines into the list
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val layout = android.R.layout.simple_list_item_activated_1
        listAdapter = ArrayAdapter(
            requireActivity(),
            layout,
            Ipsum.Headlines
        )
    }

    // Enable single selection mode if NewsFragment exists
    override fun onStart() {
        super.onStart()
        if (parentFragmentManager.findFragmentById(R.id.news_fragment) != null) {
            listView.choiceMode = ListView.CHOICE_MODE_SINGLE
        }
    }

    // Notify MainActivity when a headline is clicked
    override fun onListItemClick(l: ListView, v: View, position: Int, id: Long) {
        mCallback?.onArticleSelected(position)
        listView.setItemChecked(position, true)
    }

    // Clean up callback when Fragment detaches
    override fun onDetach() {
        super.onDetach()
        mCallback = null
    }
}