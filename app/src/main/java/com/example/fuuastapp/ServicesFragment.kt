package com.example.fuuastapp

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment

class ServicesFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_services, container, false)

        view.findViewById<View>(R.id.btnResults).setOnClickListener {
            openUrl("https://www.fuuastisb.edu.pk/Results.aspx")
        }
        view.findViewById<View>(R.id.btnStatusReport).setOnClickListener {
            openUrl("https://www.fuuastisb.edu.pk/StatusReports.aspx")
        }
        view.findViewById<View>(R.id.btnDegreeClearance).setOnClickListener {
            openUrl("https://www.fuuastisb.edu.pk/DegreeClearance.aspx")
        }
        view.findViewById<View>(R.id.btnFeeStructure).setOnClickListener {
            openUrl("https://www.fuuastisb.edu.pk/FeeDetails.aspx")
        }
        view.findViewById<View>(R.id.btnDigitalLibrary).setOnClickListener {
            openUrl("http://www.digitallibrary.edu.pk/fuuast.html")
        }
        view.findViewById<View>(R.id.btnCourseReg).setOnClickListener {
            openUrl("http://111.68.99.168/Login101.aspx")
        }
        view.findViewById<View>(R.id.btnForms).setOnClickListener {
            openUrl("https://www.fuuastisb.edu.pk/Forms.aspx")
        }
        view.findViewById<View>(R.id.btnScholarship).setOnClickListener {
            openUrl("https://www.fuuastisb.edu.pk/Scholarship.aspx")
        }
        view.findViewById<View>(R.id.btnJobs).setOnClickListener {
            openUrl("https://www.fuuastisb.edu.pk/Jobs.aspx")
        }
        view.findViewById<View>(R.id.btnLaptop).setOnClickListener {
            openUrl("https://www.fuuastisb.edu.pk/LaptopScheme.aspx")
        }

        return view
    }

    private fun openUrl(url: String) {
        startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
    }
}