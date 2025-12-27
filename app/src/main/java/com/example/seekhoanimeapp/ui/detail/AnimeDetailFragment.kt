package com.example.seekhoanimeapp.ui.detail

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.seekhoanimeapp.R
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayer
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.AbstractYouTubePlayerListener
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView

class AnimeDetailFragment : Fragment(R.layout.fragment_anime_detail) {

    private val viewModel: AnimeDetailViewModel by viewModels()
    private lateinit var castAdapter: CastAdapter
    private var youtubePlayerView: YouTubePlayerView? = null

    private var mYouTubePlayer: YouTubePlayer? = null
    private var pendingVideoId: String? = null

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val animeId = arguments?.getInt("animeId") ?: return

        setupRecyclerView(view)
        setupYouTubePlayer(view)
        setupObservers(view)

        viewModel.loadAnime(animeId)
    }

    private fun setupRecyclerView(view: View) {
        castAdapter = CastAdapter()
        val rvCharacters = view.findViewById<RecyclerView>(R.id.rvCharacters)
        rvCharacters.layoutManager = LinearLayoutManager(requireContext())
        rvCharacters.adapter = castAdapter
    }

    private fun setupYouTubePlayer(view: View) {
        youtubePlayerView = view.findViewById(R.id.youtubePlayerView)
        lifecycle.addObserver(youtubePlayerView!!)

        youtubePlayerView?.addYouTubePlayerListener(object : AbstractYouTubePlayerListener() {
            override fun onReady(youTubePlayer: YouTubePlayer) {
                mYouTubePlayer = youTubePlayer
                pendingVideoId?.let {
                    youTubePlayer.loadVideo(it, 0f)
                    pendingVideoId = null
                }
            }
        })
    }

    private fun setupObservers(view: View) {
        val ivPoster = view.findViewById<ImageView>(R.id.ivPoster)
        val tvTitle = view.findViewById<TextView>(R.id.tvTitle)
        val tvRating = view.findViewById<TextView>(R.id.tvRating)
        val tvEpisodes = view.findViewById<TextView>(R.id.tvEpisodes)
        val tvGenres = view.findViewById<TextView>(R.id.tvGenres)
        val tvSynopsis = view.findViewById<TextView>(R.id.tvSynopsis)
        val progressBar = view.findViewById<ProgressBar>(R.id.progressBarDetail)
        val detailContent = view.findViewById<View>(R.id.detailContent)

        viewModel.isLoading.observe(viewLifecycleOwner) { isLoading ->
            progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
            detailContent.visibility = if (isLoading) View.INVISIBLE else View.VISIBLE
        }

        viewModel.animeDetail.observe(viewLifecycleOwner) { anime ->
            tvTitle.text = anime.title
            tvSynopsis.text = anime.synopsis ?: "No synopsis available."
            tvRating.text = "Rating: ${anime.score ?: "N/A"}"
            tvEpisodes.text = "Episodes: ${anime.episodes ?: "Unknown"}"
            tvGenres.text = "Genres: ${anime.genres.joinToString { it.name }}"

            val youtubeId = anime.trailer?.youtube_id
            if (!youtubeId.isNullOrEmpty()) {
                youtubePlayerView?.visibility = View.VISIBLE
                ivPoster.visibility = View.GONE

                if (mYouTubePlayer != null) {
                    mYouTubePlayer?.loadVideo(youtubeId, 0f)
                } else {
                    pendingVideoId = youtubeId
                }
            } else {
                youtubePlayerView?.visibility = View.GONE
                ivPoster.visibility = View.VISIBLE
                Glide.with(this)
                    .load(anime.images.jpg.image_url)
                    .into(ivPoster)
            }
        }

        viewModel.animeCharacters.observe(viewLifecycleOwner) { characters ->
            castAdapter.submitList(characters)
        }

        viewModel.error.observe(viewLifecycleOwner) { error ->
            error?.let {
                Toast.makeText(requireContext(), it, Toast.LENGTH_LONG).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        mYouTubePlayer = null
    }
}
