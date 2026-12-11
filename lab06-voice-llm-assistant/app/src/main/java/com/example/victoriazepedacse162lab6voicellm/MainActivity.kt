package com.example.victoriazepedacse162lab6voicellm

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.Intent
import android.os.Bundle
import android.speech.RecognizerIntent
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import org.json.JSONArray
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

class MainActivity : AppCompatActivity() {

    // Lab 6: LLM web API (Eden AI, OpenAI-compatible). Paste your own Eden AI API key below.
    private val apiUrl = "https://api.edenai.run/v3/chat/completions"
    private val apiKey = "YOUR_API_KEY_HERE"

    private lateinit var etQuestion: EditText
    private lateinit var tvAnswer: TextView

    // Part 1: speech to text. The Google speech recognizer returns a list of guesses.
    private val speechToText =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            val results = result.data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)
            if (result.resultCode == Activity.RESULT_OK && !results.isNullOrEmpty()) {
                val spokenText = results[0]
                etQuestion.setText(spokenText)
                askLlm(spokenText)
            } else {
                tvAnswer.text = "No speech recognized"
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(bars.left + 32, bars.top + 32, bars.right + 32, bars.bottom + 32)
            insets
        }

        etQuestion = findViewById(R.id.etQuestion)
        tvAnswer = findViewById(R.id.tvAnswer)
        findViewById<Button>(R.id.btnSpeak).setOnClickListener { startListening() }
        findViewById<Button>(R.id.btnAsk).setOnClickListener {
            askLlm(etQuestion.text.toString())
        }
    }

    private fun startListening() {
        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_PROMPT, "Ask me anything")
            putExtra(RecognizerIntent.EXTRA_SPEECH_INPUT_MINIMUM_LENGTH_MILLIS, 5000L)
            putExtra(RecognizerIntent.EXTRA_SPEECH_INPUT_COMPLETE_SILENCE_LENGTH_MILLIS, 3000L)
            putExtra(RecognizerIntent.EXTRA_SPEECH_INPUT_POSSIBLY_COMPLETE_SILENCE_LENGTH_MILLIS, 3000L)
        }
        try {
            speechToText.launch(intent)
        } catch (e: ActivityNotFoundException) {
            tvAnswer.text = "Speech recognition is not available. Install the Google app."
        }
    }

    // Part 2: send the question to the LLM and show its reply
    private fun askLlm(question: String) {
        if (question.isBlank()) {
            tvAnswer.text = "Please say or type a question first"
            return
        }
        tvAnswer.text = "Thinking..."
        // Network calls are not allowed on the main (UI) thread
        Thread {
            val answer = try {
                callLlm(question)
            } catch (e: Exception) {
                Log.e("VoiceLLM", "LLM request failed", e)
                "Error: ${e.message}"
            }
            runOnUiThread { tvAnswer.text = answer }
        }.start()
    }

    // Builds the JSON request, sends it with HTTP POST, and reads the reply text
    private fun callLlm(question: String): String {
        val message = JSONObject().put("role", "user").put("content", question)
        val body = JSONObject()
            .put("model", "openai/gpt-4o-mini")
            .put("messages", JSONArray().put(message))

        val conn = URL(apiUrl).openConnection() as HttpURLConnection
        conn.requestMethod = "POST"
        conn.setRequestProperty("Authorization", "Bearer $apiKey")
        conn.setRequestProperty("Content-Type", "application/json")
        conn.doOutput = true
        conn.outputStream.use { it.write(body.toString().toByteArray()) }

        if (conn.responseCode != 200) {
            val error = conn.errorStream?.bufferedReader()?.readText()
            throw Exception("HTTP ${conn.responseCode} $error")
        }
        val reply = JSONObject(conn.inputStream.bufferedReader().readText())
        return reply.getJSONArray("choices").getJSONObject(0)
            .getJSONObject("message").getString("content")
    }
}