package com.diran.bukuharrypotter

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.diran.bukuharrypotter.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val cover = intent.getStringExtra("cover")
        val title = intent.getStringExtra("title")
        val originalTitle = intent.getStringExtra("originalTitle")
        val releaseDate = intent.getStringExtra("releaseDate")
        val pages = intent.getIntExtra("pages", 0)
        val description = intent.getStringExtra("description")


        Glide.with(binding.root.context)
            .load(cover)
            .placeholder(R.drawable.ic_launcher_background)
            .error(R.drawable.ic_launcher_foreground)
            .into(binding.txtDetailCover)

        binding.txtDetailTitle.text = title
        binding.txtDetailOriginalTitle.text = originalTitle
        binding.txtDetailRelease.text = releaseDate
        binding.txtDetailPages.text = "Pages: $pages"
        binding.txtDetailDesc.text = description



        binding.btnBack.setOnClickListener {
            finish()
        }
    }
}