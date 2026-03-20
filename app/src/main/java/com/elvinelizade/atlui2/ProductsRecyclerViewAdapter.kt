package com.elvinelizade.atlui2

import android.app.AlertDialog
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.ContentProviderCompat.requireContext
import androidx.recyclerview.widget.RecyclerView
import coil.load

class ProductsRecyclerViewAdapter(private val context:Context,private val list:List<Product>)
    : RecyclerView.Adapter<ProductsRecyclerViewAdapter.ProductViewHolder>() {

        lateinit var product:Product
        var onClickitem: ((Product)->Unit)? = null

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val inflater  = LayoutInflater.from(parent.context)
        return ProductViewHolder(inflater.inflate(R.layout.products_layout,parent,false))
    }

    override fun getItemCount(): Int {
        return list.size
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val obyekt = list[position]

        holder.productName.text = obyekt.name
        holder.description.text = obyekt.description
        holder.price.text = obyekt.price
        holder.isActive.isChecked = obyekt.isActive
        holder.image.load("https://e7.pngegg.com/pngimages/174/713/png-clipart-black-desktop-computer-set-illustration-desktop-computer-personal-computer-computer-desktop-pc-computer-network-electronics-thumbnail.png")

        holder.image.setOnClickListener {
            Toast.makeText(context, "${holder.productName.text}", Toast.LENGTH_SHORT).show()
        }

        holder.itemView.setOnClickListener{

            onClickitem?.invoke(obyekt)

        }

    }

    inner class ProductViewHolder(view: View):RecyclerView.ViewHolder(view){

        val productName =view.findViewById<TextView>(R.id.productName)
        val description =view.findViewById<TextView>(R.id.productDescription)
        val price =view.findViewById<TextView>(R.id.productPrice)
        val isActive =view.findViewById<CheckBox>(R.id.checkBox)
        val image =view.findViewById<ImageView>(R.id.productImage)

    }
    

    fun setProductList(productList: List<Product>){
        this.list
        notifyDataSetChanged()
    }


    }