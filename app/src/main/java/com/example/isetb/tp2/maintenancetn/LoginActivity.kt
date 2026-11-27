package com.example.isetb.tp2.maintenancetn

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.RequestBody.Companion.toRequestBody
import okhttp3.ResponseBody
import org.json.JSONObject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val etUsername = findViewById<EditText>(R.id.etUsername)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val btnGoToSignUp = findViewById<Button>(R.id.btnGoToSignUp)

        btnGoToSignUp.setOnClickListener {
            val intent = Intent(this, SignUpActivity::class.java)
            startActivity(intent)
        }

        btnLogin.setOnClickListener {

            val username = etUsername.text.toString().trim()
            val password = etPassword.text.toString()

            if (username.isEmpty() || password.isEmpty()) {

                Toast.makeText(this, "Remplis tous les champs", Toast.LENGTH_SHORT).show()

            } else {

                val json = JSONObject().apply {
                    put("email", username)
                    put("mdp", password)
                }

                val requestBody = json.toString().toRequestBody(
                    "application/json; charset=utf-8".toMediaType()
                )

                RetrofitClient.api.login(requestBody).enqueue(
                    object : Callback<ResponseBody> {

                        override fun onResponse(
                            call: Call<ResponseBody>,
                            response: Response<ResponseBody>
                        ) {

                            if (response.isSuccessful) {

                                val result = response.body()?.string()

                                try {
                                    val jsonResponse = JSONObject(result ?: "")

                                    val role = jsonResponse.optString("role", "")
                                    val clientId = jsonResponse.optInt("id", -1)

                                    if (role.isEmpty()) {

                                        Toast.makeText(this@LoginActivity, "Role is missing", Toast.LENGTH_LONG).show()

                                    } else {

                                        val normalizedRole = role.trim().uppercase()

                                        if (normalizedRole == "CLIENT") {

                                            Toast.makeText(this@LoginActivity, "Login successful!", Toast.LENGTH_SHORT).show()

                                            val intent = Intent(this@LoginActivity, UserHomeActivity::class.java
                                            )
                                            intent.putExtra("clientId", clientId)
                                            startActivity(intent)
                                            finish()

                                        } else if (normalizedRole == "RESPONSABLE" ||
                                            normalizedRole == "RESPONSABLE") {

                                            Toast.makeText(this@LoginActivity, "Login successful!", Toast.LENGTH_SHORT).show()

                                            val intent = Intent(this@LoginActivity, ResponsableActivity::class.java)

                                            intent.putExtra("USERNAME", username)
                                            startActivity(intent)
                                            finish()

                                        } else {

                                            Toast.makeText(this@LoginActivity, "Unknown role: $role", Toast.LENGTH_LONG).show()
                                        }
                                    }

                                } catch (e: Exception) {

                                    Toast.makeText(this@LoginActivity, "Invalid server response: ${e.message}", Toast.LENGTH_LONG).show()
                                }

                            } else {

                                val error = response.errorBody()?.string()

                                Toast.makeText(this@LoginActivity, "Login failed: ${response.code()} $error", Toast.LENGTH_LONG).show()
                            }
                        }

                        override fun onFailure(
                            call: Call<ResponseBody>,
                            t: Throwable
                        ) {

                            Toast.makeText(this@LoginActivity, "Connection error: ${t.message}", Toast.LENGTH_LONG).show()
                        }
                    }
                )
            }
        }
    }
}