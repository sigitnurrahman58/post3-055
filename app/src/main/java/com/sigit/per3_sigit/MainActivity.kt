package com.sigit.per3_sigit

import android.content.Intent
import android.os.Bundle
import android.widget.RadioButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.sigit.per3_sigit.databinding.ActivityMainBinding // Impor binding class

class MainActivity : AppCompatActivity() {

    // Deklarasikan variabel binding
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Inflate layout menggunakan View Binding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Set listener untuk tombol submit
        binding.btnSubmit.setOnClickListener {
            submitForm()
        }
    }

    private fun submitForm() {
        // Ambil data dari semua field
        val fullName = binding.etFullName.text.toString().trim()
        val username = binding.etUsername.text.toString().trim()
        val age = binding.etAge.text.toString().trim()
        val email = binding.etEmail.text.toString().trim()
        val password = binding.etPassword.text.toString()
        val confirmPassword = binding.etConfirmPassword.text.toString()

        // Ambil data gender
        val selectedGenderId = binding.rgGender.checkedRadioButtonId
        val gender = if (selectedGenderId != -1) {
            findViewById<RadioButton>(selectedGenderId).text.toString()
        } else {
            "" // Kosong jika tidak ada yang dipilih
        }

        // --- Validasi ---

        // 1. Validasi field kosong
        if (fullName.isEmpty() || username.isEmpty() || age.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty() || gender.isEmpty()) {
            Toast.makeText(this, "Harap isi semua data", Toast.LENGTH_SHORT).show()
            return // Hentikan fungsi
        }

        // **********************************
        // **** BAGIAN YANG DIUBAH ADA DI SINI ****
        // **********************************

        // 2. Validasi password
        if (password != confirmPassword) {
            // Tampilkan notifikasi Toast dari bawah
            Toast.makeText(this, "Password tidak cocok!", Toast.LENGTH_SHORT).show()
            return // Hentikan fungsi
        }

        // --- Jika Semua Validasi Lolos ---

        // 1. Buat Intent untuk pindah ke ResultActivity
        val intent = Intent(this, ResultActivity::class.java)

        // 2. Masukkan semua data ke Intent
        intent.putExtra("EXTRA_FULL_NAME", fullName)
        intent.putExtra("EXTRA_USERNAME", username)
        intent.putExtra("EXTRA_AGE", age)
        intent.putExtra("EXTRA_EMAIL", email)
        intent.putExtra("EXTRA_GENDER", gender)

        // 3. Mulai Activity baru
        startActivity(intent)
    }
}