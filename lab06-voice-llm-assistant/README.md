# Lab 6 – Voice LLM Assistant

A voice assistant: tap **Tap to Speak**, ask a question out loud, and the app turns your speech into text, sends it to a large language model, and shows the answer. You can also type a question and tap **Ask LLM**.

## Key concepts
- Speech-to-text with `RecognizerIntent.ACTION_RECOGNIZE_SPEECH` and the Activity Result API
- Calling a REST API with `HttpURLConnection` (HTTP POST, `Authorization: Bearer` header, JSON body)
- Building and parsing JSON with `org.json` (an OpenAI-compatible chat completions request and response)
- Running network work on a background `Thread` and updating the UI with `runOnUiThread`
- `INTERNET` permission

## Libraries / APIs
- Android `RecognizerIntent` (Google speech recognition)
- [Eden AI](https://www.edenai.co/) chat completions endpoint (OpenAI-compatible), model `openai/gpt-4o-mini`
- AndroidX AppCompat, ConstraintLayout, Material Components

## How to run
1. Get an API key from Eden AI.
2. In `app/src/main/java/.../MainActivity.kt`, replace `YOUR_API_KEY_HERE` with your key:
   ```kotlin
   private val apiKey = "YOUR_API_KEY_HERE"
   ```
   Don't commit your real key.
3. Open this folder in Android Studio, sync Gradle, and run it on a device with the Google app installed (needed for speech recognition).

![screenshot](screenshot.png)
