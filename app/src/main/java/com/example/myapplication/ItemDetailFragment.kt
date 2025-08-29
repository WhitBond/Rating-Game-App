package com.example.myapplication

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.*
import android.widget.*
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider

class ItemDetailFragment : Fragment() {

    private var item: Item? = null
    private lateinit var viewModel: ItemViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        item = arguments?.getParcelable("item_key")
        viewModel = ViewModelProvider(requireActivity()).get(ItemViewModel::class.java)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_item_detail, container, false)

        val image = view.findViewById<ImageView>(R.id.detailImage)
        val title = view.findViewById<TextView>(R.id.detailTitle)
        val desc = view.findViewById<TextView>(R.id.detailDescription)
        val link = view.findViewById<Button>(R.id.externalLinkButton)
        val favorite = view.findViewById<ToggleButton>(R.id.favoriteButton)
        val close = view.findViewById<Button>(R.id.closeButton)

        item?.let { currentItem ->
            image.setImageResource(currentItem.imageRes)
            title.text = currentItem.title
            desc.text = currentItem.description
            favorite.isChecked = currentItem.isFavorite

            link.setOnClickListener {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(currentItem.externalLink))
                startActivity(intent)
            }

            favorite.setOnCheckedChangeListener { _, isChecked ->
                viewModel.toggleFavorite(currentItem) // ✅ Update ViewModel
                Toast.makeText(
                    requireContext(),
                    if (isChecked) "Added to favourites" else "Removed from favourites",
                    Toast.LENGTH_SHORT
                ).show()
            }

            close.setOnClickListener {
                parentFragmentManager.popBackStack()
            }
        }

        return view
    }
}
