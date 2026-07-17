package com.example.vroschat

import android.annotation.SuppressLint
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.io.BufferedReader
import java.io.InputStreamReader
import java.io.PrintWriter
import java.net.Socket

class ChatActivity : AppCompatActivity() {

    private lateinit var socket: Socket
    private lateinit var writer: PrintWriter
    private lateinit var reader: BufferedReader
    private lateinit var chatText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_chat)

        val ip = intent.getStringExtra("IP") ?: ""
        val port = intent.getIntExtra("PORT", 34)
        chatText = findViewById(R.id.textViewChat)
        val messageField = findViewById<EditText>(R.id.editTextMessage)
        val sendButton = findViewById<Button>(R.id.buttonSend)

        // Start connection in new thread
        Thread {
            try {
                socket = Socket(ip, port)
                writer = PrintWriter(socket.getOutputStream())
                reader = BufferedReader(InputStreamReader(socket.getInputStream()))

                // Update UI - Connection successful
                runOnUiThread {
                    findViewById<TextView>(R.id.textConnectionStatus).apply {
                        text = "Connected to $ip:$port"
                        setBackgroundColor(Color.GREEN)
                    }
                }

                // Start message receiver
                Thread {
                    try {
                        while (!socket.isClosed) {
                            val message = reader.readLine() ?: break  // Will be null if disconnected
                            runOnUiThread {
                                chatText.append("Server: $message\n")
                            }
                        }
                    } catch (e: Exception) {
                        runOnUiThread {
                            Toast.makeText(this, "Server disconnected", Toast.LENGTH_LONG).show()
                            finish()  // Close chat screen
                        }
                    }
                }.start()

            } catch (e: Exception) {
                runOnUiThread {
                    Toast.makeText(this, "Connection failed: ${e.message}", Toast.LENGTH_SHORT).show()
                    finish()
                }
            }
        }.start()

        // Send button click
        sendButton.setOnClickListener {
            val message = messageField.text.toString()
            if (message.isNotBlank()) {
                Thread {
                    try {
                        writer.println(message)
                        writer.flush()
                        runOnUiThread {
                            chatText.append("You: $message\n")
                            messageField.text.clear()
                        }
                    } catch (e: Exception) {
                        runOnUiThread {
                            Toast.makeText(this, "Send failed", Toast.LENGTH_SHORT).show()
                        }
                    }
                }.start()
            }
        }
    }

    // Add the onBackPressed method here
    @SuppressLint("GestureBackNavigation")
    override fun onBackPressed() {
        super.onBackPressed()
        Toast.makeText(this, "Disconnecting...", Toast.LENGTH_SHORT).show()
        try {
            writer.close()
            reader.close()
            socket.close()
        } catch (e: Exception) {
            // Ignore
        }
        finish()  // Close the activity
    }

    override fun onDestroy() {
        super.onDestroy()
        try {
            writer.close()
            reader.close()
            socket.close()
        } catch (e: Exception) {
            // Ignore
        }
    }
}
