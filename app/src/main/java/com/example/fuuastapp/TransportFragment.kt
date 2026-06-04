package com.example.fuuastapp

import android.app.DownloadManager
import android.content.Context
import android.net.Uri
import android.os.Bundle
import android.os.Environment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import androidx.fragment.app.Fragment

class TransportFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_transport, container, false)

        view.findViewById<Button>(R.id.btnDownloadPdf).setOnClickListener {
            downloadBusRoutesPdf()
        }

        return view
    }

    private fun downloadBusRoutesPdf() {
        try {
            val pdfUrl = "https://www.fuuastisb.edu.pk/Forms/BusesRoutes_Fall2025.pdf"
            val fileName = "FUUAST_BusRoutes.pdf"

            val request = DownloadManager.Request(Uri.parse(pdfUrl))
                .setTitle("Bus Routes — FUUAST Islamabad")
                .setDescription("Downloading bus routes schedule...")
                .setNotificationVisibility(
                    DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED
                )
                .setDestinationInExternalPublicDir(
                    Environment.DIRECTORY_DOWNLOADS, fileName
                )
                .setAllowedOverMetered(true)
                .setAllowedOverRoaming(true)

            val dm = requireContext()
                .getSystemService(Context.DOWNLOAD_SERVICE) as DownloadManager
            dm.enqueue(request)

            Toast.makeText(
                requireContext(),
                "✅ Downloading Bus Routes PDF...",
                Toast.LENGTH_LONG
            ).show()

        } catch (e: Exception) {
            Toast.makeText(
                requireContext(),
                "❌ Download failed. Check internet connection.",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}