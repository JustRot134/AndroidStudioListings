package com.example.movies

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.doAfterTextChanged
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.movies.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    private val adapter = MovieAdapter { movie -> openDetails(movie) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        var sortingClickCount = 1

        binding.rvMovies.layoutManager = LinearLayoutManager(this)
        binding.rvMovies.adapter = adapter

        adapter.submitList(MovieRepository.movies)

        binding.etSearch.doAfterTextChanged { text ->
            val query = text.toString().trim()
            val filtered = MovieRepository.movies.filter {
                it.title.contains(query, ignoreCase = true) || it.genre.contains(query, ignoreCase = true)
            }
            binding.tvEmpty.visibility = if (filtered.isEmpty()) View.VISIBLE else View.GONE
            adapter.submitList(filtered)
        }

        binding.btnSorting.setOnClickListener {
            when (sortingClickCount) {
                1 -> {
                    val sorted = MovieRepository.movies.sortedByDescending { it.rating }
                    binding.etSearch.setText("")
                    sortingClickCount++

                    binding.btnSorting.text = "Лучшее"
                    adapter.submitList(sorted)
                }
                2 -> {
                    val sorted = MovieRepository.movies.sortedBy { it.rating }
                    sortingClickCount++
                    binding.etSearch.setText("")

                    binding.btnSorting.text = "Худшее"
                    adapter.submitList(sorted)
                }
                3 -> {
                    sortingClickCount = 1
                    binding.etSearch.setText("")

                    binding.btnSorting.text = "Фильтровать по рейтингу"
                    adapter.submitList(MovieRepository.movies)
                }
            }
        }
    }

    private fun openDetails(movie: Movie) {
        val intent = Intent(this, DetailsActivity::class.java)

        intent.putExtra(DetailsActivity.EXTRA_MOVIE_ID, movie.id)
        startActivity(intent)
    }
}