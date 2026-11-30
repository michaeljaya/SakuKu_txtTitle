package com.txttitle.sakuku.fragment

import android.content.Context
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.KeyEvent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.InputMethodManager
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.txttitle.sakuku.R
import com.txttitle.sakuku.databinding.FragmentAkunBinding
import java.text.NumberFormat
import java.util.Locale

class AkunFragment : Fragment() {

    private lateinit var binding: FragmentAkunBinding
    private var sedangFormatBatas = false

    private val PREF_NAME = "SakuKuPreferences"
    private val KEY_USER_NAME = "user_display_name"
    private val KEY_DEFAULT_KANTONG = "default_kantong"
    private val KEY_BATAS_PENGELUARAN = "batas_pengeluaran"
    private val kantongList = arrayOf("Tunai", "Bank BCA", "GoPay", "OVO", "ShopeePay")

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        binding = FragmentAkunBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val shared = requireContext().getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val savedName = shared.getString(KEY_USER_NAME, "") ?: ""
        tampilkanNama(savedName)

        // Tukar TextView nama dengan EditText langsung di baris yang sama saat pensil diklik
        binding.btnEditNama.setOnClickListener {
            val currentName = shared.getString(KEY_USER_NAME, "") ?: ""
            binding.edtUserName.setText(currentName)
            aturModeEditNama(aktif = true)
            binding.edtUserName.post {
                if (!isAdded) return@post
                binding.edtUserName.requestFocus()
                binding.edtUserName.setSelection(binding.edtUserName.text?.length ?: 0)
                val imm = context?.getSystemService(Context.INPUT_METHOD_SERVICE) as? InputMethodManager
                imm?.showSoftInput(binding.edtUserName, 0)
            }
        }

        binding.btnBatalEdit.setOnClickListener {
            aturModeEditNama(aktif = false)
        }

        binding.btnSimpanProfil.setOnClickListener {
            simpanNamaInline(shared)
        }

        // tekan Enter dari keyboard untuk langsung menyimpan nama
        binding.edtUserName.setOnKeyListener { _, keyCode, event ->
            if (keyCode == KeyEvent.KEYCODE_ENTER && event.action == KeyEvent.ACTION_UP) {
                simpanNamaInline(shared)
                true
            } else {
                false
            }
        }

        setupPreferensiPencatatan(shared)
    }

    private fun aturModeEditNama(aktif: Boolean) {
        if (aktif) {
            binding.txtDisplayName.visibility = View.GONE
            binding.txtRoleSubtitle.visibility = View.GONE
            binding.cardBtnEditNama.visibility = View.GONE
            binding.edtUserName.visibility = View.VISIBLE
            binding.layoutAksiEditNama.visibility = View.VISIBLE
        } else {
            tutupFokusDanKeyboard(binding.edtUserName)
            binding.edtUserName.visibility = View.GONE
            binding.layoutAksiEditNama.visibility = View.GONE
            binding.txtDisplayName.visibility = View.VISIBLE
            binding.txtRoleSubtitle.visibility = View.VISIBLE
            binding.cardBtnEditNama.visibility = View.VISIBLE
        }
    }

    private fun tutupFokusDanKeyboard(targetView: View) {
        targetView.clearFocus()
        binding.layoutKontenAkun.requestFocus()
        val imm = context?.getSystemService(Context.INPUT_METHOD_SERVICE) as? InputMethodManager
        imm?.hideSoftInputFromWindow(targetView.windowToken, 0)
    }

    private fun simpanNamaInline(shared: android.content.SharedPreferences) {
        val inputName = binding.edtUserName.text.toString().trim()
        if (inputName.isEmpty()) {
            Toast.makeText(context, "Silakan masukkan nama Anda!", Toast.LENGTH_SHORT).show()
            return
        }
        shared.edit().putString(KEY_USER_NAME, inputName).apply()
        tampilkanNama(inputName)
        aturModeEditNama(aktif = false)
        Toast.makeText(context, "Nama profil berhasil disimpan!", Toast.LENGTH_SHORT).show()
    }

    private fun tampilkanNama(name: String) {
        binding.txtDisplayName.text = if (name.isEmpty()) "Nama Belum Diatur" else name
    }

    private fun setupPreferensiPencatatan(shared: android.content.SharedPreferences) {
        val kantongAdapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, kantongList)
        kantongAdapter.setDropDownViewResource(R.layout.item_spinner_dropdown)
        binding.spinnerDefaultKantong.adapter = kantongAdapter

        val savedKantong = shared.getString(KEY_DEFAULT_KANTONG, "Tunai") ?: "Tunai"
        val idxKantong = kantongList.indexOf(savedKantong).coerceAtLeast(0)
        binding.spinnerDefaultKantong.setSelection(idxKantong)

        val savedBatas = shared.getLong(KEY_BATAS_PENGELUARAN, 0L)
        if (savedBatas > 0L) {
            binding.edtBatasPengeluaran.setText(formatRibuan(savedBatas))
        }

        binding.edtBatasPengeluaran.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}

            override fun afterTextChanged(s: Editable?) {
                if (sedangFormatBatas) return
                sedangFormatBatas = true
                val digitSaja = s?.toString()?.filter { it.isDigit() } ?: ""
                if (digitSaja.isEmpty()) {
                    binding.edtBatasPengeluaran.setText("")
                } else {
                    val nilai = digitSaja.toLongOrNull()
                    if (nilai != null) {
                        val hasil = formatRibuan(nilai)
                        if (hasil != s.toString()) {
                            binding.edtBatasPengeluaran.setText(hasil)
                            binding.edtBatasPengeluaran.setSelection(hasil.length)
                        }
                    }
                }
                sedangFormatBatas = false
            }
        })

        binding.btnSimpanPreferensi.setOnClickListener {
            val kantongDipilih = binding.spinnerDefaultKantong.selectedItem?.toString() ?: "Tunai"
            val batasStr = binding.edtBatasPengeluaran.text.toString().replace(".", "").trim()
            val batasNominal = batasStr.toLongOrNull() ?: 0L

            shared.edit()
                .putString(KEY_DEFAULT_KANTONG, kantongDipilih)
                .putLong(KEY_BATAS_PENGELUARAN, batasNominal)
                .apply()

            tutupFokusDanKeyboard(binding.edtBatasPengeluaran)
            val infoBatas = if (batasNominal > 0L) "Batas Rp ${formatRibuan(batasNominal)}" else "Acuan total pemasukan"
            Toast.makeText(context, "Preferensi disimpan ($kantongDipilih, $infoBatas)", Toast.LENGTH_SHORT).show()
        }
    }

    private fun formatRibuan(nilai: Long): String {
        val formatter = NumberFormat.getNumberInstance(Locale.forLanguageTag("id-ID"))
        formatter.maximumFractionDigits = 0
        return formatter.format(nilai)
    }
}
