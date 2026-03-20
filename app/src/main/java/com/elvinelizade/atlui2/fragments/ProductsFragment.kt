package com.elvinelizade.atlui2.fragments

import android.app.AlertDialog
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import com.elvinelizade.atlui2.Product
import com.elvinelizade.atlui2.ProductsRecyclerViewAdapter
import com.elvinelizade.atlui2.databinding.FragmentProductsBinding

class ProductsFragment : Fragment() {

    private var _binding: FragmentProductsBinding? = null
    private val binding get() = _binding!!

    lateinit var productAdapter: ProductsRecyclerViewAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentProductsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val productList: List<Product> = getList()

        productAdapter = ProductsRecyclerViewAdapter(requireContext(), productList)
        productAdapter.setProductList(productList)


        binding.productsRecyclerView.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false)

        binding.productsRecyclerView.adapter = productAdapter

        productAdapter.onClickitem= {
            showAlert(it)
        }

    }


        fun getList(): List<Product> {

            val productList: MutableList<Product> = mutableListOf(

                Product(
                    "HP",
                    "https://e7.pngegg.com/pngimages/174/713/png-clipart-black-desktop-computer-set-illustration-desktop-computer-personal-computer-computer-desktop-pc-computer-network-electronics-thumbnail.png",
                    "Mövcuddur",
                    "1700 manat",
                    true
                ),
                Product(
                    "Asus",
                    "https://e7.pngegg.com/pngimages/174/713/png-clipart-black-desktop-computer-set-illustration-desktop-computer-personal-computer-computer-desktop-pc-computer-network-electronics-thumbnail.png",
                    "Mövcuddur",
                    "2400 manat",
                    false
                ),
                Product(
                    "Lenova",
                    "https://e7.pngegg.com/pngimages/174/713/png-clipart-black-desktop-computer-set-illustration-desktop-computer-personal-computer-computer-desktop-pc-computer-network-electronics-thumbnail.png",
                    "Mövcud Deyil",
                    "2000 manat",
                    true
                ),
                Product(
                    "MAC",
                    "https://e7.pngegg.com/pngimages/174/713/png-clipart-black-desktop-computer-set-illustration-desktop-computer-personal-computer-computer-desktop-pc-computer-network-electronics-thumbnail.png",
                    "Mövcud Deyil",
                    "3000 manat",
                    true
                ),
                Product(
                    "Acer",
                    "https://e7.pngegg.com/pngimages/174/713/png-clipart-black-desktop-computer-set-illustration-desktop-computer-personal-computer-computer-desktop-pc-computer-network-electronics-thumbnail.png",
                    "Mövcuddur",
                    "1500 manat",
                    false
                ),
                Product(
                    "HP",
                    "https://e7.pngegg.com/pngimages/174/713/png-clipart-black-desktop-computer-set-illustration-desktop-computer-personal-computer-computer-desktop-pc-computer-network-electronics-thumbnail.png",
                    "Mövcuddur",
                    "1700 manat",
                    true
                ),
                Product(
                    "Asus",
                    "https://e7.pngegg.com/pngimages/174/713/png-clipart-black-desktop-computer-set-illustration-desktop-computer-personal-computer-computer-desktop-pc-computer-network-electronics-thumbnail.png",
                    "Mövcuddur",
                    "2400 manat",
                    false
                ),
                Product(
                    "Lenova",
                    "https://e7.pngegg.com/pngimages/174/713/png-clipart-black-desktop-computer-set-illustration-desktop-computer-personal-computer-computer-desktop-pc-computer-network-electronics-thumbnail.png",
                    "Mövcud Deyil",
                    "2000 manat",
                    true
                ),
                Product(
                    "MAC",
                    "https://e7.pngegg.com/pngimages/174/713/png-clipart-black-desktop-computer-set-illustration-desktop-computer-personal-computer-computer-desktop-pc-computer-network-electronics-thumbnail.png",
                    "Mövcud Deyil",
                    "3000 manat",
                    true
                ),
                Product(
                    "Acer",
                    "https://e7.pngegg.com/pngimages/174/713/png-clipart-black-desktop-computer-set-illustration-desktop-computer-personal-computer-computer-desktop-pc-computer-network-electronics-thumbnail.png",
                    "Mövcuddur",
                    "1500 manat",
                    false
                ),
                Product(
                    "HP",
                    "https://e7.pngegg.com/pngimages/174/713/png-clipart-black-desktop-computer-set-illustration-desktop-computer-personal-computer-computer-desktop-pc-computer-network-electronics-thumbnail.png",
                    "Mövcuddur",
                    "1700 manat",
                    true
                ),
                Product(
                    "Asus",
                    "https://e7.pngegg.com/pngimages/174/713/png-clipart-black-desktop-computer-set-illustration-desktop-computer-personal-computer-computer-desktop-pc-computer-network-electronics-thumbnail.png",
                    "Mövcuddur",
                    "2400 manat",
                    false
                ),
                Product(
                    "Lenova",
                    "https://e7.pngegg.com/pngimages/174/713/png-clipart-black-desktop-computer-set-illustration-desktop-computer-personal-computer-computer-desktop-pc-computer-network-electronics-thumbnail.png",
                    "Mövcud Deyil",
                    "2000 manat",
                    true
                ),
                Product(
                    "MAC",
                    "https://e7.pngegg.com/pngimages/174/713/png-clipart-black-desktop-computer-set-illustration-desktop-computer-personal-computer-computer-desktop-pc-computer-network-electronics-thumbnail.png",
                    "Mövcud Deyil",
                    "3000 manat",
                    true
                ),
                Product(
                    "Acer",
                    "https://e7.pngegg.com/pngimages/174/713/png-clipart-black-desktop-computer-set-illustration-desktop-computer-personal-computer-computer-desktop-pc-computer-network-electronics-thumbnail.png",
                    "Mövcuddur",
                    "1500 manat",
                    false
                ),
            )
            return productList
        }

    fun showAlert(product:Product){
        val alertDialog = AlertDialog.Builder(context)
        val message  = if(product.isActive){
            "Do you want to remove select?"
        }else{
            "Do yo want to select?"
        }

        alertDialog.setMessage(message)
        alertDialog.setCancelable(true)
        alertDialog.setPositiveButton("Yes"){
                dialog,_ ->

            product.isActive = !product.isActive
            Toast.makeText(context, "Action confirmed", Toast.LENGTH_SHORT).show()
        }

        alertDialog.setNegativeButton("No"){
                dialog, _ ->
            dialog.dismiss()
        }

        val dialog = alertDialog.create()
        dialog.show()


    }






}