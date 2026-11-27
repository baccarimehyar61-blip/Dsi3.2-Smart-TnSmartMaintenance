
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

class SignUpActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sign_up)

        val nom = findViewById<EditText>(R.id.etSignUpNom)
        val prenom = findViewById<EditText>(R.id.etSignUpPrenom)
        val email = findViewById<EditText>(R.id.etSignUpEmail)
        val password = findViewById<EditText>(R.id.etSignUpPassword)

        val btnSignUp = findViewById<Button>(R.id.btnSignUp)
        val btnLogin = findViewById<Button>(R.id.btnGoToLogin)

        btnSignUp.setOnClickListener {

            val nomText = nom.text.toString()
            val prenomText = prenom.text.toString()
            val emailText = email.text.toString()
            val passwordText = password.text.toString()

            if (nomText.isEmpty() || prenomText.isEmpty() ||
                emailText.isEmpty() || passwordText.isEmpty()) {

                Toast.makeText(this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show()

            } else {
                val personne = JSONObject()

                personne.put("nom", nomText)
                personne.put("prenom", prenomText)
                personne.put("email", emailText)
                personne.put("mdp", passwordText)
                personne.put("role", "CLIENT")

                val body = personne.toString().toRequestBody(
                    "application/json".toMediaType()
                )

                RetrofitClient.api.inscrire(body).enqueue(
                    object : Callback<ResponseBody> {

                        override fun onResponse(
                            call: Call<ResponseBody>,
                            response: Response<ResponseBody>
                        ) {

                            if (response.isSuccessful) {

                                Toast.makeText(
                                    this@SignUpActivity,
                                    "Compte créé avec succès !",
                                    Toast.LENGTH_SHORT
                                ).show()

                                val intent = Intent(
                                    this@SignUpActivity,
                                    LoginActivity::class.java
                                )

                                startActivity(intent)
                                finish()

                            } else {

                                Toast.makeText(
                                    this@SignUpActivity,
                                    "Erreur lors de l'inscription",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        }

                        override fun onFailure(
                            call: Call<ResponseBody>,
                            t: Throwable
                        ) {

                            Toast.makeText(
                                this@SignUpActivity,
                                "Erreur : ${t.message}",
                                Toast.LENGTH_LONG
                            ).show()
                        }
                    }
                )
            }
        }

        btnLogin.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}
