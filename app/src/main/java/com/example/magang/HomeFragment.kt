package com.example.magang

import DashboardAdapter
import DashboardMenu
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class HomeFragment : Fragment(R.layout.fragment_home) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recyclerView = view.findViewById<RecyclerView>(R.id.rvMenuDashboard)

        // 1. Siapkan Data (Bisa tambah sebanyak apapun di sini)
        val menuData = listOf(
            DashboardMenu(
                "Checklist",
                "Form untuk checklist pekerjaan preventive maintenance ISP",
                R.drawable.ceklis, // Pastikan icon sudah ada di drawable

            ),
            DashboardMenu(
                "Grounding",
                "Form untuk pendataan grounding",
                R.drawable.grounding,
            ),
            DashboardMenu(
                "KWH Meter",
                "Form untuk pendataan KWH meter",
                R.drawable.kwh, // Pastikan icon sudah ada di drawable

            ),
            DashboardMenu(
                "Genset",
                "Form untuk pendataan genset",
                R.drawable.genset, // Pastikan icon sudah ada di drawable

            ),
            DashboardMenu(
                "ACPDB",
                "Form untuk pendataan ACPDB",
                R.drawable.acpdb, // Pastikan icon sudah ada di drawable

            ),
            DashboardMenu(
                "DCPDB",
                "Form untuk pendataan DCPDB",
                R.drawable.dcpdb, // Pastikan icon sudah ada di drawable

            ),
            DashboardMenu(
                "Rectifier",
                "Form untuk pendataan rectifier",
                R.drawable.rectifier, // Pastikan icon sudah ada di drawable

            ),
            DashboardMenu(
                "Inverter",
                "Form untuk pendataan inverter",
                R.drawable.inverter, // Pastikan icon sudah ada di drawable

            ),
            DashboardMenu(
                "Batere",
                "Form untuk pendataan batere",
                R.drawable.batere, // Pastikan icon sudah ada di drawable

            ),
            DashboardMenu(
                "Uji Batere",
                "Form untuk pendataan uji kapasitas batere",
                R.drawable.ujibatere, // Pastikan icon sudah ada di drawable

            ),
            DashboardMenu(
                "Environment",
                "Form untuk pendataan uji eksternal alarm",
                R.drawable.environment, // Pastikan icon sudah ada di drawable

            ),
            DashboardMenu(
                "Ac",
                "Form untuk pendataan Air Conditioner milik ICON+",
                R.drawable.ac, // Pastikan icon sudah ada di drawable

            ),
            DashboardMenu(
                "Data Perangkat",
                "Form untuk pendataan perangkat ICON+",
                R.drawable.dataperangkat, // Pastikan icon sudah ada di drawable

            ),
            DashboardMenu(
                "Dokumentasi POP",
                "Form untuk pendataan dokumentasi pekerjaan",
                R.drawable.dokumentasipop, // Pastikan icon sudah ada di drawable

            ),
            DashboardMenu(
                "Room Layout",
                "Form untuk pendataan room layout",
                R.drawable.roomlayout, // Pastikan icon sudah ada di drawable

            ),
            DashboardMenu(
                "SLD",
                "Form untuk pendataan single line diagram",
                R.drawable.sld, // Pastikan icon sudah ada di drawable

            ),

        )

        // 2. Setup Adapter
        val adapter = DashboardAdapter(menuData) { item ->
            // Aksi saat diklik
            Toast.makeText(context, "Kamu memilih: ${item.title}", Toast.LENGTH_SHORT).show()

            // Nanti di sini logika pindah halaman:
            // if (item.title == "Checklist") startActivity(...)
        }

        // 3. Pasang ke RecyclerView
        recyclerView.layoutManager = LinearLayoutManager(context)
        recyclerView.adapter = adapter
    }
}