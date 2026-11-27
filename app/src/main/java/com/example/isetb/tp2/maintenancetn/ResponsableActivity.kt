package com.example.isetb.tp2.maintenancetn

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import okhttp3.ResponseBody
import org.json.JSONArray
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class ResponsableActivity : AppCompatActivity() {

    private lateinit var lvRepairs: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_responsable)

        lvRepairs = findViewById(R.id.lvRepairs)
        lvRepairs.layoutManager = LinearLayoutManager(this)

        chargerDemandes()
    }

    private fun chargerDemandes() {

        RetrofitClient.api.getDemandes().enqueue(object :
            Callback<ResponseBody> {

            override fun onResponse(
                call: Call<ResponseBody>,
                response: Response<ResponseBody>
            ) {

                if (response.isSuccessful) {

                    val result = response.body()?.string() ?: ""

                    val jsonArray = JSONArray(result)

                    val listeDemandes = ArrayList<Demande>()

                    for (i in 0 until jsonArray.length()) {

                        val demande = jsonArray.getJSONObject(i)

                        val id = demande.optInt("id")
                        val description = demande.optString("description")
                        val localisation = demande.optString("localisation")
                        val type = demande.optString("typeIntervention")
                        val priorite = demande.optString("priorite")
                        val statut = demande.optString("statut")

                        listeDemandes.add(
                            Demande(
                                id = id,
                                description = description,
                                localisation = localisation,
                                type = type,
                                priorite = priorite,
                                statut = statut
                            )
                        )
                    }

                    lvRepairs.adapter = DemandeAdapter(listeDemandes)

                } else {
                    Toast.makeText(
                        this@ResponsableActivity,
                        "Erreur lors du chargement des demandes",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }

            override fun onFailure(
                call: Call<ResponseBody>,
                t: Throwable
            ) {

                Toast.makeText(
                    this@ResponsableActivity,
                    "Erreur : ${t.message}",
                    Toast.LENGTH_LONG
                ).show()
            }
        })
    }
}
