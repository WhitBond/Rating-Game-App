package com.example.myapplication

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class FavoritesFragment : Fragment() {

    private val viewModel: ItemViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_favorites, container, false)

        val recyclerView = view.findViewById<RecyclerView>(R.id.favoritesRecyclerView)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        // ListAdapter automatically handles submitList
        val adapter = ItemAdapter { selectedItem ->
            val bundle = Bundle().apply { putParcelable("item_key", selectedItem) }
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, ItemDetailFragment().apply { arguments = bundle })
                .addToBackStack(null)
                .commit()
        }
        recyclerView.adapter = adapter

        // Observe favorite items from ViewModel
        viewModel.favoriteItems.observe(viewLifecycleOwner) { favorites ->
            adapter.submitList(favorites)
        }

        return view
    }
}
