package com.shilpakala.app

import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import okhttp3.*
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONArray
import org.json.JSONObject
import java.io.IOException

class AiChatActivity : AppCompatActivity() {

    private val apiKey = BuildConfig.GROQ_API_KEY
    private val client = OkHttpClient()
    private lateinit var chatMessages: LinearLayout
    private lateinit var scrollView: ScrollView
    private lateinit var userInput: EditText
    private lateinit var sendButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ai_chat)

        chatMessages = findViewById(R.id.chatMessages)
        scrollView = findViewById(R.id.scrollView)
        userInput = findViewById(R.id.userInput)
        sendButton = findViewById(R.id.sendButton)

        // Back button
        findViewById<TextView>(R.id.btnBack).setOnClickListener {
            finish()
        }

        sendButton.setOnClickListener {
            val message = userInput.text.toString().trim()
            if (message.isNotEmpty()) {
                addMessage(message, isUser = true)
                userInput.setText("")
                sendToGroq(message)
            } else {
                Toast.makeText(this, "Please enter a message", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun addMessage(text: String, isUser: Boolean) {
        val textView = TextView(this).apply {
            this.text = text
            textSize = 14f
            setPadding(24, 16, 24, 16)

            val params = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                setMargins(16, 8, 16, 8)
                gravity = if (isUser) Gravity.END else Gravity.START
            }
            layoutParams = params

            setBackgroundResource(
                if (isUser) R.drawable.bg_user_message
                else R.drawable.bg_ai_message
            )
            setTextColor(
                if (isUser)
                    resources.getColor(R.color.black, null)
                else
                    resources.getColor(R.color.text_primary, null)
            )
        }

        chatMessages.addView(textView)
        scrollView.post {
            scrollView.fullScroll(ScrollView.FOCUS_DOWN)
        }
    }

    private fun sendToGroq(userMessage: String) {
        // Show typing indicator
        addMessage("Typing...", isUser = false)

        val json = JSONObject().apply {
            put("model", "llama3-8b-8192")
            put("messages", JSONArray().apply {
                put(JSONObject().apply {
                    put("role", "system")
                    put("content", "You are a helpful assistant for Shilpa Kala, an art and sculpture showcase app. Answer questions about sculptures, art, and heritage.")
                })
                put(JSONObject().apply {
                    put("role", "user")
                    put("content", userMessage)
                })
            })
        }

        val requestBody = json.toString()
            .toRequestBody("application/json".toMediaType())

        val request = Request.Builder()
            .url("https://api.groq.com/openai/v1/chat/completions")
            .addHeader("Authorization", "Bearer $apiKey")
            .addHeader("Content-Type", "application/json")
            .post(requestBody)
            .build()

        client.newCall(request).enqueue(object : Callback {
            override fun onFailure(call: Call, e: IOException) {
                runOnUiThread {
                    // Remove typing indicator
                    chatMessages.removeViewAt(chatMessages.childCount - 1)
                    Toast.makeText(
                        this@AiChatActivity,
                        "Network error: ${e.message}",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }

            override fun onResponse(call: Call, response: Response) {
                val responseBody = response.body?.string()
                runOnUiThread {
                    // Remove typing indicator
                    chatMessages.removeViewAt(chatMessages.childCount - 1)
                    try {
                        val jsonResponse = JSONObject(responseBody ?: "")
                        val aiMessage = jsonResponse
                            .getJSONArray("choices")
                            .getJSONObject(0)
                            .getJSONObject("message")
                            .getString("content")
                        addMessage(aiMessage, isUser = false)
                    } catch (e: Exception) {
                        Toast.makeText(
                            this@AiChatActivity,
                            "Error: ${e.message}",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }
            }
        })
    }
}