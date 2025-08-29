package com.example.myapplication

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ItemListFragment : Fragment() {

    // Shared ViewModel across fragments
    private val viewModel: ItemViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_item_list, container, false)

        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        // ✅ Use new adapter (with DiffUtil)
        val adapter = ItemAdapter { selectedItem ->
            // Navigate to detail fragment
            val bundle = Bundle().apply { putParcelable("item_key", selectedItem) }
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, ItemDetailFragment().apply { arguments = bundle })
                .addToBackStack(null)
                .commit()
        }
        recyclerView.adapter = adapter

        // ✅ Observe ViewModel list (keeps UI in sync)
        viewModel.allItems.observe(viewLifecycleOwner) { itemList ->
            adapter.submitList(itemList)
        }


        return view
    }
}
