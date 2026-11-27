package com.example.isetb.tp2.maintenancetn

import okhttp3.RequestBody
import okhttp3.ResponseBody
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface ApiService {

    @POST("api/auth/login")
    fun login(@Body request: RequestBody): Call<ResponseBody>

    @POST("api/demandes")
    fun ajouterDemande(@Body demande: RequestBody): Call<ResponseBody>

    @GET("api/demandes/client/{clientId}")
    fun getDemandesClient(@Path("clientId") clientId: Int): Call<ResponseBody>

    @POST("api/equipements")
    fun ajouterEquipement(@Body equipement: RequestBody): Call<ResponseBody>

    @GET("api/demandes")
    fun getDemandes(): Call<ResponseBody>
    @POST("api/auth/register")
    fun inscrire(@Body personne: RequestBody): Call<ResponseBody>
}