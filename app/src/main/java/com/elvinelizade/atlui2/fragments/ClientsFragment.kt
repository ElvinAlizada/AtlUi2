package com.elvinelizade.atlui2.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.elvinelizade.atlui2.Client
import com.elvinelizade.atlui2.ClientsRecyclerViewAdapter
import com.elvinelizade.atlui2.ProductsRecyclerViewAdapter
import com.elvinelizade.atlui2.R
import com.elvinelizade.atlui2.databinding.FragmentClientsBinding
import com.elvinelizade.atlui2.databinding.FragmentProductsBinding

class ClientsFragment : Fragment() {

    private var _binding: FragmentClientsBinding? = null
    private val binding get() = _binding!!

    lateinit var clientAdapter: ClientsRecyclerViewAdapter


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentClientsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val clientList: List<Client> = getList()

        clientAdapter = ClientsRecyclerViewAdapter(requireContext(), clientList)
        clientAdapter.setClientList(clientList)


        binding.clientsRecyclerView.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false)

        binding.clientsRecyclerView.adapter = clientAdapter

    }

    fun getList():List<Client>{
        val clientList : MutableList<Client> = mutableListOf(

            Client(
                "Elvin",
                "",
                "Ətraflı məlumat"
            ),
            Client(
                "Əli",
                "",
                "Ətraflı məlumat"
            ),
            Client(
                "Orxan",
                "",
                "Ətraflı məlumat"
            ),
            Client(
                "Emil",
                "",
                "Ətraflı məlumat"
            ),
            Client(
                "Əziz",
                "",
                "Ətraflı məlumat"
            )
        )
        return clientList
    }

}