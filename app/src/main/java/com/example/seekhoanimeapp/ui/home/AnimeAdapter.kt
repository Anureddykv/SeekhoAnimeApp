package com.example.seekhoanimeapp.ui.home

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.seekhoanimeapp.R
import com.example.seekhoanimeapp.data.local.AnimeEntity

class AnimeAdapter(
    private val onClick: (AnimeEntity) -> Unit
) : RecyclerView.Adapter<AnimeAdapter.ViewHolder>() {

    private val items = mutableListOf<AnimeEntity>()

    fun submitList(list: List<AnimeEntity>) {
        items.clear()
        items.addAll(list)
        notifyDataSetChanged()
    }

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val title: TextView = view.findViewById(R.id.tvTitle)
        val rating: TextView = view.findViewById(R.id.tvRating)
        val image: ImageView = view.findViewById(R.id.ivPoster)
        val episodes: TextView = view.findViewById(R.id.tvEpisodes)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) : ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_anime, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val anime = items[position]
        holder.title.text = anime.title
        holder.rating.text = "⭐ ${anime.rating ?: "N/A"}"
        holder.episodes.text = "Episodes: ${anime.episodes ?: "Unknown"}"

        Glide.with(holder.image)
            .load(anime.imageUrl)
            .into(holder.image)

        holder.itemView.setOnClickListener { onClick(anime) }
    }

    override fun getItemCount() = items.size
}
