package gabby.paba.mynavigation

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import android.widget.Toast
import uts.c14230085.mynavigation.R

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [BahanFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class BahanFragment : Fragment() {
    // TODO: Rename and change types of parameters

    private lateinit var etNama: EditText
    private lateinit var etKategori: EditText
    private lateinit var btnTambah: Button
    private lateinit var lvBahan: ListView

    // daftar bahan disimpan dalam pasangan (nama, kategori)
    private val dataBahan = mutableListOf<Pair<String, String>>()
    private lateinit var adapter: ArrayAdapter<String>
    private var param1: String? = null
    private var param2: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_bahan, container, false)

        etNama = view.findViewById(R.id.etNamaBahan)
        etKategori = view.findViewById(R.id.etKategoriBahan)
        btnTambah = view.findViewById(R.id.btnTambahBahan)
        lvBahan = view.findViewById(R.id.lvBahan)

        // adapter untuk menampilkan daftar bahan
        adapter = ArrayAdapter(requireContext(), android.R.layout.simple_list_item_1, mutableListOf())
        lvBahan.adapter = adapter

        btnTambah.setOnClickListener {
            val nama = etNama.text.toString().trim()
            val kategori = etKategori.text.toString().trim()

            if (nama.isNotEmpty() && kategori.isNotEmpty()) {
                dataBahan.add(Pair(nama, kategori))
                adapter.add("$nama - $kategori")
                etNama.text.clear()
                etKategori.text.clear()
            } else {
                Toast.makeText(requireContext(), "Isi Nama dan Kategori dulu!", Toast.LENGTH_SHORT).show()
            }
        }

        return view
    }

    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment BahanFragment.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            BahanFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}