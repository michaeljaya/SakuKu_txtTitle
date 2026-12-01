package com.txttitle.sakuku.fragment

import android.content.Context
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.android.volley.DefaultRetryPolicy
import com.android.volley.Request
import com.android.volley.RequestQueue
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.txttitle.sakuku.R
import com.txttitle.sakuku.databinding.FragmentCatatBinding
import org.json.JSONObject
import java.text.NumberFormat
import java.util.Locale

class CatatFragment : Fragment() {

    private lateinit var binding: FragmentCatatBinding
    private var requestQueue: RequestQueue? = null
    private var sedangFormatNominal = false
    private val kantongList = arrayOf("Tunai", "Bank BCA", "GoPay", "OVO", "ShopeePay")

    private val kategoriPengeluaran = arrayOf(
        "Makan & Minum", "Transportasi", "Tagihan",
        "Belanja", "Kesehatan", "Lainnya"
    )
    private val kategoriPemasukan = arrayOf(
        "Gaji", "Bonus", "Lainnya"
    )

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        binding = FragmentCatatBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Terapkan mode awal (Pengeluaran) dan dengarkan perubahan RadioGroup
        aturModeTransaksi(isPemasukan = binding.radioPemasukan.isChecked)
        binding.radioTipe.setOnCheckedChangeListener { _, checkedId ->
            aturModeTransaksi(isPemasukan = (checkedId == R.id.radioPemasukan))
        }

        // Setup Pilihan Sumber Kantong & pilih kantong default dari SharedPreferences
        val kantongAdapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, kantongList)
        kantongAdapter.setDropDownViewResource(R.layout.item_spinner_dropdown)
        binding.spinnerKantong.adapter = kantongAdapter
        terapkanKantongDefault()

        // Format pemisah ribuan titik saat mengetik nominal
        binding.edtNominal.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}

            override fun afterTextChanged(s: Editable?) {
                if (sedangFormatNominal) return
                sedangFormatNominal = true

                val teksAsli = s?.toString() ?: ""
                val kursor = binding.edtNominal.selectionStart.coerceAtLeast(0)
                val jumlahDigitSebelumKursor = teksAsli.take(kursor).count { it.isDigit() }
                // Batasi maksimal 12 digit (999.999.999.999, 15 karakter) agar aman dari overflow Long
                val digitSaja = teksAsli.filter { it.isDigit() }.take(12)

                if (digitSaja.isEmpty()) {
                    binding.edtNominal.setText("")
                } else {
                    val nilai = digitSaja.toLongOrNull()
                    if (nilai != null) {
                        val formatter = NumberFormat.getNumberInstance(Locale.forLanguageTag("id-ID"))
                        formatter.maximumFractionDigits = 0
                        val hasil = formatter.format(nilai)

                        if (hasil != teksAsli) {
                            binding.edtNominal.setText(hasil)
                            // Cari posisi kursor yang sesuai dengan jumlah digit sebelum kursor
                            var posisiBaru = 0
                            var hitunganDigit = 0
                            while (posisiBaru < hasil.length && hitunganDigit < jumlahDigitSebelumKursor) {
                                if (hasil[posisiBaru].isDigit()) hitunganDigit++
                                posisiBaru++
                            }
                            val panjangTeks = binding.edtNominal.text?.length ?: 0
                            binding.edtNominal.setSelection(posisiBaru.coerceAtMost(panjangTeks))
                        }
                    }
                }

                sedangFormatNominal = false
            }
        })

        // Handle tombol Simpan Transaksi
        binding.btnSimpan.setOnClickListener {
            val judul = binding.edtJudul.text.toString().trim()
            val nominalStr = binding.edtNominal.text.toString().replace(".", "").trim()
            val nominal = nominalStr.toDoubleOrNull()

            if (judul.isEmpty()) {
                Toast.makeText(context, "Judul transaksi wajib diisi!", Toast.LENGTH_SHORT).show()
            } else if (nominal == null || nominal <= 0) {
                Toast.makeText(context, "Masukkan nominal yang valid!", Toast.LENGTH_SHORT).show()
            } else {
                val tipe = if (binding.radioPemasukan.isChecked) "PEMASUKAN" else "PENGELUARAN"
                val kategori = binding.spinnerKategori.selectedItem?.toString() ?: "Lainnya"
                val kantong = binding.spinnerKantong.selectedItem?.toString() ?: "Tunai"
                val catatan = binding.edtCatatan.text.toString().trim()
                val isPrioritas = if (tipe == "PENGELUARAN" && binding.checkPrioritas.isChecked) "1" else "0"

                simpanTransaksi(judul, nominalStr, tipe, kategori, kantong, catatan, isPrioritas)
            }
        }
    }

    // Sesuaikan isi spinner kategori, hint judul, dan tampilan checkbox prioritas
    private fun aturModeTransaksi(isPemasukan: Boolean) {
        val daftarKategori = if (isPemasukan) kategoriPemasukan else kategoriPengeluaran
        val katAdapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, daftarKategori)
        katAdapter.setDropDownViewResource(R.layout.item_spinner_dropdown)
        binding.spinnerKategori.adapter = katAdapter

        if (isPemasukan) {
            binding.inputLayoutJudul.hint = "Judul Catatan (Contoh: Gaji Bulanan)"
            binding.checkPrioritas.isChecked = false
            binding.checkPrioritas.visibility = View.GONE
        } else {
            binding.inputLayoutJudul.hint = "Judul Catatan (Contoh: Belanja Harian)"
            binding.checkPrioritas.visibility = View.VISIBLE
        }
    }

    override fun onResume() {
        super.onResume()
        // Terapkan kantong default saat form masih kosong agar draft yang sedang diisi tidak berubah
        if (binding.edtJudul.text.isNullOrEmpty() && binding.edtNominal.text.isNullOrEmpty()) {
            terapkanKantongDefault()
        }
    }

    override fun onDestroyView() {
        requestQueue?.cancelAll("CATAT")
        super.onDestroyView()
    }

    // Baca kantong default dari Preferensi Profil fallback ke indeks 0
    private fun terapkanKantongDefault() {
        val ctx = context ?: return
        val savedKantong = ctx.getSharedPreferences("SakuKuPreferences", Context.MODE_PRIVATE)
            .getString("default_kantong", "Tunai") ?: "Tunai"
        val idx = kantongList.indexOf(savedKantong).coerceAtLeast(0)
        binding.spinnerKantong.setSelection(idx)
    }

    private fun getQueue(): RequestQueue? {
        val appCtx = context?.applicationContext ?: return null
        if (requestQueue == null) {
            requestQueue = Volley.newRequestQueue(appCtx)
        }
        return requestQueue
    }

    // Kirim data transaksi baru ke tambah_transaksi.php via Volley POST
    private fun simpanTransaksi(
        judul: String,
        nominal: String,
        tipe: String,
        kategori: String,
        kantong: String,
        catatan: String,
        isPrioritas: String
    ) {
        val q = getQueue() ?: return
        binding.btnSimpan.isEnabled = false
        val url = "http://10.0.2.2/sakuku/tambah_transaksi.php"
        val sr = object : StringRequest(
            Request.Method.POST,
            url,
            { response ->
                if (isAdded && view != null) {
                    binding.btnSimpan.isEnabled = true
                    try {
                        val obj = JSONObject(response)
                        if (obj.getString("result") == "SUCCESS") {
                            Toast.makeText(context, "Transaksi berhasil dicatat!", Toast.LENGTH_SHORT).show()
                            resetForm()
                            activity?.findViewById<BottomNavigationView>(R.id.bottomNav)?.selectedItemId = R.id.itemRiwayat
                        } else {
                            Toast.makeText(context, obj.optString("message", "Gagal menyimpan data!"), Toast.LENGTH_SHORT).show()
                        }
                    } catch (e: Exception) {
                        Toast.makeText(context, "Respons server tidak valid!", Toast.LENGTH_SHORT).show()
                    }
                }
            },
            {
                it.printStackTrace()
                if (isAdded && view != null) {
                    binding.btnSimpan.isEnabled = true
                    Toast.makeText(context, "Gagal terhubung ke server!", Toast.LENGTH_SHORT).show()
                }
            }
        ) {
            override fun getParams() = hashMapOf(
                "judul" to judul,
                "nominal" to nominal,
                "tipe" to tipe,
                "kategori" to kategori,
                "kantong" to kantong,
                "catatan" to catatan,
                "is_prioritas" to isPrioritas
            )
        }
        sr.setShouldCache(false)
        sr.retryPolicy = DefaultRetryPolicy(3000, 0, DefaultRetryPolicy.DEFAULT_BACKOFF_MULT)
        sr.tag = "CATAT"
        q.add(sr)
    }

    private fun resetForm() {
        val sebelumnyaPemasukan = binding.radioPemasukan.isChecked
        binding.radioPengeluaran.isChecked = true
        binding.edtJudul.setText("")
        binding.edtNominal.setText("")
        binding.edtCatatan.setText("")
        // Reset centang, aturModeTransaksi(false) hanya mengatur visibilitas
        binding.checkPrioritas.isChecked = false
        // Jika sebelumnya Pemasukan, listener radioTipe sudah memanggil aturModeTransaksi(false)
        if (!sebelumnyaPemasukan) {
            aturModeTransaksi(isPemasukan = false)
        }
        terapkanKantongDefault()
    }
}
