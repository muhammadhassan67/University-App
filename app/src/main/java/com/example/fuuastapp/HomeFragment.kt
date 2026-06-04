package com.example.fuuastapp

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AnimationUtils
import androidx.cardview.widget.CardView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class HomeFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_home, container, false)

        // VC Card
        view.findViewById<CardView>(R.id.cardVC)?.setOnClickListener {
            animateClick(it) {
                startActivity(Intent(requireContext(), VCActivity::class.java))
            }
        }

        // Departments
        view.findViewById<CardView>(R.id.cardDepartments)?.setOnClickListener {
            animateClick(it) {
                findNavController().navigate(R.id.departmentFragment)
            }
        }

        // Results
        view.findViewById<CardView>(R.id.cardResults)?.setOnClickListener {
            animateClick(it) {
                openUrl("https://www.fuuastisb.edu.pk/result")
            }
        }

        // Admission
        view.findViewById<CardView>(R.id.cardAdmission)?.setOnClickListener {
            animateClick(it) {
                openUrl("https://www.fuuastisb.edu.pk/admission")
            }
        }

        // Fee Info
        view.findViewById<CardView>(R.id.cardFee)?.setOnClickListener {
            animateClick(it) {
                startActivity(Intent(requireContext(), FeeActivity::class.java))
            }
        }

        // Transport
        view.findViewById<CardView>(R.id.cardTransport)?.setOnClickListener {
            animateClick(it) {
                openUrl("https://www.fuuastisb.edu.pk")
            }
        }

        // Notice Board
        view.findViewById<CardView>(R.id.cardNotice)?.setOnClickListener {
            animateClick(it) {
                openUrl("https://www.fuuastisb.edu.pk/notices")
            }
        }

        // Forms
        view.findViewById<CardView>(R.id.cardForms)?.setOnClickListener {
            animateClick(it) {
                openUrl("https://www.fuuastisb.edu.pk/forms")
            }
        }

        // Eligibility
        view.findViewById<CardView>(R.id.cardEligibility)?.setOnClickListener {
            animateClick(it) {
                startActivity(Intent(requireContext(), EligibilityActivity::class.java))
            }
        }

        // Course Outline
        view.findViewById<CardView>(R.id.cardCourseOutline)?.setOnClickListener {
            animateClick(it) {
                startActivity(Intent(requireContext(), CourseOutlineActivity::class.java))
            }
        }

        return view
    }

    private fun animateClick(view: View, action: () -> Unit) {
        val scaleOut = AnimationUtils.loadAnimation(requireContext(), R.anim.scale_out)
        val scaleIn = AnimationUtils.loadAnimation(requireContext(), R.anim.scale_in)
        scaleOut.setAnimationListener(object : android.view.animation.Animation.AnimationListener {
            override fun onAnimationStart(a: android.view.animation.Animation?) {}
            override fun onAnimationRepeat(a: android.view.animation.Animation?) {}
            override fun onAnimationEnd(a: android.view.animation.Animation?) {
                view.startAnimation(scaleIn)
                action()
            }
        })
        view.startAnimation(scaleOut)
    }

    private fun openUrl(url: String) {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
        startActivity(intent)
    }
}