package com.elvinelizade.atlui2

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import coil.load

class ClientsRecyclerViewAdapter(private val context: Context, private val list:List<Client>)
    : RecyclerView.Adapter<ClientsRecyclerViewAdapter.ClientViewHolder>() {



    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ClientViewHolder {
        val inflater  = LayoutInflater.from(parent.context)
        return ClientViewHolder(inflater.inflate(R.layout.clients_layout,parent,false))    }

    override fun getItemCount(): Int {
        return list.size
    }

    override fun onBindViewHolder(holder: ClientViewHolder, position: Int) {
        val clientObject = list[position]
        holder.clientName.text = clientObject.name
        holder.clientDescription.text = clientObject.description
        holder.clientImage.load("")
    }

    inner class ClientViewHolder(view: View):RecyclerView.ViewHolder(view){

        val clientName = view.findViewById<TextView>(R.id.clientName)
        val clientDescription = view.findViewById<TextView>(R.id.clientDescription)
        val clientImage = view.findViewById<ImageView>(R.id.clientImage)

    }

    fun setClientList(clientList: List<Client>){
        this.list
        notifyDataSetChanged()
    }

}