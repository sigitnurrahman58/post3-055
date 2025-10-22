package com.sigit.per3_sigit

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.sigit.per3_sigit.databinding.ActivityResultBinding // Impor binding class

class ResultActivity : AppCompatActivity() {

    private lateinit var binding: ActivityResultBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Hapus ActionBar bawaan jika Anda menggunakan tema NoActionBar
        // (Jika tidak, baris ini mungkin tidak perlu)
        supportActionBar?.hide()

        // Ambil data dari Intent
        val fullName = intent.getStringExtra("EXTRA_FULL_NAME")
        val username = intent.getStringExtra("EXTRA_USERNAME")
        val age = intent.getStringExtra("EXTRA_AGE")
        val email = intent.getStringExtra("EXTRA_EMAIL")
        val gender = intent.getStringExtra("EXTRA_GENDER")

        // Tampilkan data ke TextViews (HANYA nilainya)
        binding.tvFullName.text = fullName
        binding.tvUsername.text = username
        binding.tvAge.text = age
        binding.tvEmail.text = email
        binding.tvGender.text = gender
    }
}