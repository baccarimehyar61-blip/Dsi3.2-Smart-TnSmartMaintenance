package com.example.isetb.tp2.maintenancetn

data class Demande(
    val id: Int,
    val description: String,
    val localisation: String,
    val type: String,
    val priorite: String,
    val statut: String
)
