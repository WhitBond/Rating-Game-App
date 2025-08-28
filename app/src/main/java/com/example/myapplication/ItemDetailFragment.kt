package com.example.myapplication

import android.content.Intent
import android.net.Uri
import android.os.*
import android.view.*
import androidx.fragment.app.Fragment
import android.widget.*

class ItemDetailFragment : Fragment() {

    private var item: Item? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        item = arguments?.getParcelable("item_key")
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

        item?.let {
            image.setImageResource(it.imageRes)
            title.text = it.title
            desc.text = it.description
            favorite.isChecked = it.isFavorite

            link.setOnClickListener {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(item!!.externalLink))
                startActivity(intent)
            }

            favorite.setOnCheckedChangeListener { _, isChecked ->
                item?.isFavorite = isChecked
                Toast.makeText(requireContext(),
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
