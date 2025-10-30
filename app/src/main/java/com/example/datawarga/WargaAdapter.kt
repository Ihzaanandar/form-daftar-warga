package com.example.datawarga

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.datawarga.databinding.ItemWargaBinding

class WargaAdapter(private val list: List<Warga>) :
    RecyclerView.Adapter<WargaAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemWargaBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemWargaBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun getItemCount(): Int = list.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val warga = list[position]
        holder.binding.tvNama.text = "${position + 1}. ${warga.nama} (${warga.gender}) - ${warga.status}"
        holder.binding.tvNik.text = "NIK: ${warga.nik}"
        holder.binding.tvAlamat.text = "Alamat: RT ${warga.rt}/RW ${warga.rw}, ${warga.desa}, ${warga.kecamatan}, ${warga.kabupaten}"
    }
}
