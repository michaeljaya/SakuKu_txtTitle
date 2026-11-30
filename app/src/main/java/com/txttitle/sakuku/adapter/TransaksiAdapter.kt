package com.txttitle.sakuku.adapter

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.txttitle.sakuku.DetailTransaksiActivity
import com.txttitle.sakuku.R
import com.txttitle.sakuku.data.TransaksiData
import com.txttitle.sakuku.databinding.CardTransaksiBinding
import java.text.NumberFormat
import java.util.Locale

class TransaksiAdapter(val listTransaksi: ArrayList<TransaksiData>) :
    RecyclerView.Adapter<TransaksiAdapter.TransaksiViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TransaksiViewHolder {
        val binding = CardTransaksiBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return TransaksiViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TransaksiViewHolder, position: Int) {
        val item = listTransaksi[position]
        val formatter = NumberFormat.getNumberInstance(Locale.forLanguageTag("id-ID"))
        formatter.maximumFractionDigits = 0
        val nominalFormat = formatter.format(item.nominal)

        with(holder.binding) {
            txtJudul.text = item.judul
            txtSubDetail.text = "${item.kategori} · ${item.kantong} · ${item.tanggal}"

            // Pilih ikon sesuai kategori transaksi
            val iconRes = when (item.kategori) {
                "Makan & Minum" -> R.drawable.baseline_restaurant_24
                "Transportasi" -> R.drawable.baseline_directions_car_24
                "Tagihan" -> R.drawable.baseline_receipt_long_24
                "Belanja" -> R.drawable.baseline_shopping_bag_24
                "Kesehatan" -> R.drawable.baseline_medical_services_24
                "Gaji" -> R.drawable.baseline_payments_24
                "Bonus" -> R.drawable.baseline_card_giftcard_24
                else -> R.drawable.baseline_category_24
            }
            imgKategori.setImageResource(iconRes)

            if (item.tipe == "PEMASUKAN") {
                txtNominal.text = "+Rp $nominalFormat"
                txtNominal.setTextColor(root.context.getColor(R.color.income_green))
            } else {
                txtNominal.text = "-Rp $nominalFormat"
                txtNominal.setTextColor(root.context.getColor(R.color.expense_rose))
            }

            // Klik card untuk membuka halaman detail transaksi
            root.setOnClickListener {
                val intent = Intent(it.context, DetailTransaksiActivity::class.java)
                intent.putExtra("DATA_TRANSAKSI", item)
                it.context.startActivity(intent)
            }
        }
    }

    override fun getItemCount() = listTransaksi.size

    class TransaksiViewHolder(val binding: CardTransaksiBinding) :
        RecyclerView.ViewHolder(binding.root)
}