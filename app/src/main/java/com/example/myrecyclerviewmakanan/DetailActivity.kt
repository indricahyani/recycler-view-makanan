package com.example.myrecyclerviewmakanan

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val imgPhoto = findViewById<ImageView>(R.id.detail_photo)
        val tvName = findViewById<TextView>(R.id.detail_name)
        val tvDescription = findViewById<TextView>(R.id.detail_description)

        val name = intent.getStringExtra("name")
        val description = intent.getStringExtra("description")
        val photo = intent.getIntExtra("photo", 0)

        tvName.text = name
        tvDescription.text = description
        imgPhoto.setImageResource(photo)
    }
}