package com.example.myapplication

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView


class ItemListFragment : Fragment() {

    private val items = listOf(
        Item(1, "GTA_V", "Dogshit game", R.drawable.pic1, "https://www.fortnite.com/"),
        Item(2, "Game 2", "Another great game", R.drawable.sample2, "https://example.com/2"),
        Item(3, "Game 2", "Another great game", R.drawable.sample2, "https://example.com/2"),
        Item(4, "Game 2", "Another great game", R.drawable.sample2, "https://example.com/2"),
        Item(5, "Game 2", "Another great game", R.drawable.sample2, "https://example.com/2"),
        Item(6, "Game 2", "Another great game", R.drawable.sample2, "https://example.com/2"),
        Item(7, "Game 2", "Another great game", R.drawable.sample2, "https://example.com/2"),
        Item(8, "Game 2", "Another great game", R.drawable.sample2, "https://example.com/2"),
        Item(9, "Game 2", "Another great game", R.drawable.sample2, "https://example.com/2"),
        Item(10, "Game 2", "Another great game", R.drawable.sample2, "https://example.com/2"),
        Item(11, "Game 2", "Another great game", R.drawable.sample2, "https://example.com/2"),
        Item(12, "Game 2", "Another great game", R.drawable.sample2, "https://example.com/2"),
        Item(13, "Game 2", "Another great game", R.drawable.sample2, "https://example.com/2"),
        Item(14, "Game 2", "Another great game", R.drawable.sample2, "https://example.com/2"),
        Item(15, "Game 2", "Another great game", R.drawable.sample2, "https://example.com/2"),
        Item(16, "Game 2", "Another great game", R.drawable.sample2, "https://example.com/2"),
        Item(17, "Game 2", "Another great game", R.drawable.sample2, "https://example.com/2"),
        Item(18, "Game 2", "Another great game", R.drawable.sample2, "https://example.com/2"),
        Item(19, "Game 2", "Another great game", R.drawable.sample2, "https://example.com/2"),
        Item(20, "Game 2", "Another great game", R.drawable.sample2, "https://example.com/2"),

        )

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_item_list, container, false)

        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = ItemAdapter(items) { selectedItem ->
            val bundle = Bundle().apply { putParcelable("item_key", selectedItem) }
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, ItemDetailFragment().apply { arguments = bundle })
                .addToBackStack(null)
                .commit()
        }

        return view
    }
}
