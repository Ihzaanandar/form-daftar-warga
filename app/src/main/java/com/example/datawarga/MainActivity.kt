package com.example.datawarga

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.datawarga.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var db: DatabaseHelper
    private lateinit var adapter: WargaAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        db = DatabaseHelper(this)

        // Spinner status pernikahan
        val statusList = listOf("Menikah", "Belum Menikah", "Cerai")
        val spinnerAdapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            statusList
        )
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerStatus.adapter = spinnerAdapter

        // Tampilkan data awal
        loadData()

        // Tombol simpan
        binding.btnSimpan.setOnClickListener { saveData() }

        // Tombol reset
        binding.btnReset.setOnClickListener {
            db.deleteAllData()
            loadData()
            Toast.makeText(this, "Semua data berhasil dihapus!", Toast.LENGTH_SHORT).show()
        }

        // Inset handling
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun saveData() {
        val nama = binding.etNama.text.toString().trim()
        val nik = binding.etNik.text.toString().trim()
        val kabupaten = binding.etKabupaten.text.toString().trim()
        val kecamatan = binding.etKecamatan.text.toString().trim()
        val desa = binding.etDesa.text.toString().trim()
        val rt = binding.etRT.text.toString().trim()
        val rw = binding.etRW.text.toString().trim()
        val status = binding.spinnerStatus.selectedItem.toString()

        val gender = when (binding.rgGender.checkedRadioButtonId) {
            R.id.rbLaki -> "Laki-Laki"
            R.id.rbPerempuan -> "Perempuan"
            else -> ""
        }

        // Validasi input
        if (nama.isEmpty() || nik.isEmpty() || kabupaten.isEmpty() || kecamatan.isEmpty() ||
            desa.isEmpty() || rt.isEmpty() || rw.isEmpty() || gender.isEmpty()
        ) {
            Toast.makeText(this, "Semua data harus diisi!", Toast.LENGTH_SHORT).show()
            return
        }

        if (nik.length != 16) {
            Toast.makeText(this, "NIK harus 16 digit!", Toast.LENGTH_SHORT).show()
            return
        }

        val warga = Warga(
            nama = nama,
            nik = nik,
            kabupaten = kabupaten,
            kecamatan = kecamatan,
            desa = desa,
            rt = rt,
            rw = rw,
            gender = gender,
            status = status
        )

        val success = db.insertWarga(warga)

        if (success) {
            Toast.makeText(this, "Data berhasil disimpan!", Toast.LENGTH_SHORT).show()
            clearForm()
            loadData()
        } else {
            Toast.makeText(this, "Gagal menyimpan data!", Toast.LENGTH_SHORT).show()
        }
    }

    private fun loadData() {
        val dataList = db.getAllWarga()
        adapter = WargaAdapter(dataList)
        binding.rvWarga.layoutManager = LinearLayoutManager(this)
        binding.rvWarga.adapter = adapter
    }

    private fun clearForm() {
        binding.etNama.text?.clear()
        binding.etNik.text?.clear()
        binding.etKabupaten.text?.clear()
        binding.etKecamatan.text?.clear()
        binding.etDesa.text?.clear()
        binding.etRT.text?.clear()
        binding.etRW.text?.clear()
        binding.rgGender.clearCheck()
        binding.spinnerStatus.setSelection(0)
    }
}
