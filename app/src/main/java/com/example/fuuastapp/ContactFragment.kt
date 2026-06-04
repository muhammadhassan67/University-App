package com.example.fuuastapp

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import androidx.fragment.app.Fragment

class ContactFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_contact, container, false)

        // --- DIRECT LINE ROWS ---
        val directRows = mapOf(
            R.id.rowPersonalSecretary to "051-9252856",
            R.id.rowVCOffice         to "051-9252870",
            R.id.rowCampusIncharge   to "051-9252865",
            R.id.rowRegistrar        to "051-9252854",
            R.id.rowAddlRegistrar    to "051-9252866",
            R.id.rowDeputyRegistrar  to "051-9252869",
            R.id.rowDirectorAccounts to "051-9252848",
            R.id.rowExchange         to "051-9252860"
        )

        for ((id, number) in directRows) {
            view.findViewById<LinearLayout>(id)?.setOnClickListener {
                dialNumber(number)
            }
        }

        // --- INTERNAL EXTENSION ROWS ---
        // Exchange number + extension dialed together via ,, pause trick
        val baseNumber = "0519252860"
        val extRows = mapOf(
            R.id.extVCOffice              to "101",
            R.id.extCampusIncharge        to "102",
            R.id.extPersonalSecretary     to "103",
            R.id.extPnD                   to "104",
            R.id.extAsstCampusIncharge    to "105",
            R.id.extAddlRegistrar         to "106",
            R.id.extDirectorAdmissions    to "108",
            R.id.extAuditOfficer          to "109",
            R.id.extExamDept1             to "110",
            R.id.extAccountsOffice        to "111",
            R.id.extDeputyController      to "112",
            R.id.extDirectorAccountsExt   to "113",
            R.id.extAdmissionOffice       to "114",
            R.id.extExamDept2             to "115",
            R.id.extHROffice              to "118",
            R.id.extAdmissionsIncharge    to "119",
            R.id.extRegistrar             to "120",
            R.id.extAdminGeneral          to "122",
            R.id.extGRMC                  to "123",
            R.id.extChAleemRaza           to "124",
            R.id.extSecurity              to "126",
            R.id.extTransportSection      to "127",
            R.id.extMISCell               to "128",
            R.id.extLibrary               to "129",
            R.id.extITSection             to "130",
            R.id.extQureshi               to "131",
            R.id.extEnrollment            to "132",
            R.id.extFeeSection            to "133",
            R.id.extCameraRoom            to "134",
            R.id.extStudentsFacilitation  to "136",
            R.id.extGuestHouse            to "138",
            R.id.extDispensary            to "240",
            R.id.extStoreSection          to "241"
        )

        for ((id, ext) in extRows) {
            view.findViewById<LinearLayout>(id)?.setOnClickListener {
                dialNumber("$baseNumber,,$ext")
            }
        }

        // --- QUICK ACTION BUTTONS ---
        view.findViewById<LinearLayout>(R.id.btnCallPhone)?.setOnClickListener {
            dialNumber("051-9252860")
        }

        view.findViewById<LinearLayout>(R.id.btnOpenWebsite)?.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.fuuastisb.edu.pk"))
            startActivity(intent)
        }

        return view
    }

    private fun dialNumber(number: String) {
        val cleanNumber = number.replace("-", "")
        val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$cleanNumber"))
        startActivity(intent)
    }
}