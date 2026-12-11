package com.example.victoria_zepedacse162_1bfragmentlab


import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment

class NewsFragment : Fragment() {

    companion object {
        // Key for saving/restoring article position
        const val ARG_POSITION = "position"
    }

    // Tracks which article is currently displayed
    private var mCurrentPosition = -1

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Restore position if fragment is recreated
        if (savedInstanceState != null) {
            mCurrentPosition = savedInstanceState.getInt(ARG_POSITION)
        }
        return inflater.inflate(R.layout.fragment_news, container, false)
    }

    override fun onStart() {
        super.onStart()
        val args = arguments
        // Load article from arguments or restore previous position
        if (args != null) {
            updateArticleView(args.getInt(ARG_POSITION))
        } else if (mCurrentPosition >= 0) {
            updateArticleView(mCurrentPosition)
        }
    }

    // Updates the TextView with the selected article content
    fun updateArticleView(position: Int) {
        val article = requireView().findViewById<TextView>(R.id.news)
        article.text = Ipsum.Articles[position]
        article.visibility = View.VISIBLE
        mCurrentPosition = position
    }

    // Save current position when screen rotates or app pauses
    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt(ARG_POSITION, mCurrentPosition)
    }
}