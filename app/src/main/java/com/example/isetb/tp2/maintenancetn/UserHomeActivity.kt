package com.example.isetb.tp2.maintenancetn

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

class UserHomeActivity : AppCompatActivity() {

    private var clientId = -1

    private lateinit var etMachineName: EditText
    private lateinit var etMachineCategory: EditText
    private lateinit var etMachineLocation: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_user_home)

        clientId = intent.getIntExtra("clientId", -1)

        etMachineName = findViewById(R.id.etMachineName)
        etMachineCategory = findViewById(R.id.etMachineCategory)
        etMachineLocation = findViewById(R.id.etMachineLocation)

        val btnAddMachine = findViewById<Button>(R.id.btnAddMachine)

        btnAddMachine.setOnClickListener {
            ajouterEquipement()
        }

        if (clientId == -1) {
            Toast.makeText(
                this,
                "Client ID introuvable",
                Toast.LENGTH_LONG
            ).show()
        }
    }

    private fun ajouterEquipement() {

        val description = etMachineName.text.toString().trim()
        val categorie = etMachineCategory.text.toString().trim()
        val localisation = etMachineLocation.text.toString().trim()

        if (description.isEmpty() || categorie.isEmpty() || localisation.isEmpty()) {

            Toast.makeText(
                this,
                "Veuillez remplir tous les champs",
                Toast.LENGTH_SHORT
            ).show()

        } else if (clientId == -1) {

            Toast.makeText(
                this,
                "Identifiant client introuvable",
                Toast.LENGTH_SHORT
            ).show()

        } else {

            val equipement = JSONObject()

            equipement.put("description", description)
            equipement.put("categorie", categorie)
            equipement.put("localisation", localisation)
            equipement.put("statut", "Actif")
            equipement.put("clientId", clientId)

            val body = equipement.toString().toRequestBody(
                "application/json; charset=utf-8".toMediaType()
            )

            RetrofitClient.api.ajouterEquipement(body)
                .enqueue(object : Callback<ResponseBody> {

                    override fun onResponse(
                        call: Call<ResponseBody>,
                        response: Response<ResponseBody>
                    ) {

                        if (response.isSuccessful) {

                            Toast.makeText(
                                this@UserHomeActivity,
                                "Équipement ajouté avec succès !",
                                Toast.LENGTH_LONG
                            ).show()

                            etMachineName.text.clear()
                            etMachineCategory.text.clear()
                            etMachineLocation.text.clear()

                        } else {

                            Toast.makeText(
                                this@UserHomeActivity,
                                "Erreur : ${response.code()}",
                                Toast.LENGTH_LONG
                            ).show()
                        }
                    }

                    override fun onFailure(
                        call: Call<ResponseBody>,
                        t: Throwable
                    ) {

                        Toast.makeText(
                            this@UserHomeActivity,
                            "Erreur de connexion : ${t.message}",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                })
        }
    }
}