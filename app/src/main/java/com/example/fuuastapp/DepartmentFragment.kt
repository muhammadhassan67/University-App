package com.example.fuuastapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class DepartmentFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_department, container, false)

        val departments = mapOf(
            R.id.deptSoftwareEngineering to 0,
            R.id.deptAI                  to 1,
            R.id.deptCS                  to 2,
            R.id.deptEE                  to 3,
            R.id.deptBA                  to 4,
            R.id.deptEconomics           to 5,
            R.id.deptCommerce            to 6,
            R.id.deptEnglish             to 7,
            R.id.deptIR                  to 8,
            R.id.deptMassCom             to 9,
            R.id.deptIslamicStudies      to 10,
            R.id.deptUrdu                to 11,
            R.id.deptPharmacy            to 12,
            R.id.deptMaths               to 13,
            R.id.deptPhysics             to 14,
            R.id.deptStatistics          to 15
        )

        for ((viewId, deptId) in departments) {
            view.findViewById<LinearLayout>(viewId)?.setOnClickListener {
                val bundle = Bundle()
                bundle.putInt("departmentId", deptId)
                findNavController().navigate(
                    R.id.departmentDetailFragment,
                    bundle
                )
            }
        }

        return view
    }
}