
package com.example.isetb.tp2.maintenancetn

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class DemandeAdapter(
    private val listeDemandes: ArrayList<Demande>
) : RecyclerView.Adapter<DemandeAdapter.DemandeViewHolder>() {

    // 1. ViewHolder
    class DemandeViewHolder(view: View) :
        RecyclerView.ViewHolder(view) {

        val id: TextView = view.findViewById(R.id.textId)
        val description: TextView = view.findViewById(R.id.textDescription)
        val localisation: TextView = view.findViewById(R.id.textLocalisation)
        val type: TextView = view.findViewById(R.id.textType)
        val priorite: TextView = view.findViewById(R.id.textPriorite)
        val statut: TextView = view.findViewById(R.id.textStatut)
    }

    // 2. onCreateViewHolder
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): DemandeViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_demande, parent, false)

        return DemandeViewHolder(view)
    }

    // 3. onBindViewHolder
    override fun onBindViewHolder(
        holder: DemandeViewHolder,
        position: Int
    ) {

        val demande = listeDemandes[position]

        holder.id.text = "Demande #${demande.id}"
        holder.description.text = "Description : ${demande.description}"
        holder.localisation.text = "Localisation : ${demande.localisation}"
        holder.type.text = "Type : ${demande.type}"
        holder.priorite.text = "Priorité : ${demande.priorite}"
        holder.statut.text = "Statut : ${demande.statut}"
    }

    // 4. getItemCount
    override fun getItemCount(): Int {
        return listeDemandes.size
    }
}
