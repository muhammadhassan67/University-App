package com.example.fuuastapp

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.fragment.app.Fragment

data class FacultyMember(val name: String, val designation: String, val extension: String = "")
data class DepartmentData(
    val name: String,
    val hodName: String,
    val hodDesignation: String,
    val hodExtension: String,
    val adminExtension: String,
    val intro: String,
    val faculty: List<FacultyMember>
)

class DepartmentDetailFragment : Fragment() {

    private val departments = listOf(

        // 0 - Software Engineering
        DepartmentData(
            name = "Software Engineering",
            hodName = "Engr. Dr. Saba Bashir",
            hodDesignation = "Associate Professor / Chairperson",
            hodExtension = "144",
            adminExtension = "171",
            intro = "BS Software Engineering is a 4-year degree program with 8 semesters. The program equips students with skills to work in the fast-moving software industry. Students learn about software development processes, system analysis, design, and how to create innovative software solutions to real-world problems through a blend of theoretical knowledge and practical application.",
            faculty = listOf(
                FacultyMember("Engr. Dr. Saba Bashir", "Associate Professor / Chairperson", "144"),
                FacultyMember("Engr. Dr. Asim Shehzad", "Assistant Professor"),
                FacultyMember("Engr. Dr. Yousaf Hameed", "Assistant Professor"),
                FacultyMember("Engr. Dr. Faisal Baig", "Assistant Professor"),
                FacultyMember("Ms. Rabia Kalsoom", "Lecturer"),
                FacultyMember("Ms. Naghmana Shafi", "Lecturer"),
                FacultyMember("Ms. Faiza Latif", "Lecturer"),
                FacultyMember("Ms. Ayesha Batool", "Lecturer"),
                FacultyMember("Mr. Sameed Faiz Awan", "Lecturer"),
                FacultyMember("Mr. Umer Ahmed Butt", "Lecturer"),
                FacultyMember("Mr. Shehroz Afzal", "Lecturer"),
                FacultyMember("Mr. Muhammad Abrar", "Lecturer", "165")
            )
        ),

        // 1 - Artificial Intelligence
        DepartmentData(
            name = "Artificial Intelligence",
            hodName = "Engr. Dr. Saba Bashir",
            hodDesignation = "Associate Professor / Chairperson",
            hodExtension = "144",
            adminExtension = "171",
            intro = "BS Artificial Intelligence is a 4-year degree program with 8 semesters. The program equips students with skills to work in the fast-moving AI industry. Students learn about AI system development processes, system analysis, design, and how to create innovative AI solutions to real-world problems. Graduates can pursue careers as AI Engineers, ML Engineers, software developers, or IT solution analysts.",
            faculty = listOf(
                FacultyMember("Engr. Dr. Saba Bashir", "Associate Professor / Chairperson", "144"),
                FacultyMember("Mr. Muhammad Abrar", "Lecturer", "165")
            )
        ),

        // 2 - Computer Science
        DepartmentData(
            name = "Computer Science",
            hodName = "Dr. Muhammad Shiraz",
            hodDesignation = "Associate Professor / Head of Department",
            hodExtension = "155",
            adminExtension = "145",
            intro = "Computing is one of the key factors driving progress in the 21st century. Advances in Computing have created new infrastructure for business, commerce, manufacturing, communication, scientific research, education, and social interaction. The department prepares graduates with the skills and expertise to respond to the growing needs of the industry both nationally and internationally.",
            faculty = listOf(
                FacultyMember("Dr. Muhammad Shiraz", "Associate Professor / HOD", "140"),
                FacultyMember("Dr. Abdul Mateen", "Assistant Professor"),
                FacultyMember("Dr. Saeed Ullah", "Assistant Professor"),
                FacultyMember("Dr. Furqan Shahid", "Assistant Professor"),
                FacultyMember("Dr. Naveed Kazim Khan", "Assistant Professor"),
                FacultyMember("Dr. Nauman Qadeer", "Assistant Professor"),
                FacultyMember("Dr. Kashif Rizwan", "Assistant Professor"),
                FacultyMember("Dr. Asim Shehzad", "Assistant Professor"),
                FacultyMember("Dr. Yousaf Hameed", "Assistant Professor"),
                FacultyMember("Dr. Faisal Baig", "Assistant Professor"),
                FacultyMember("Muhammad Yousaf", "Assistant Professor"),
                FacultyMember("Ms. Fakhra Kashif", "Assistant Professor", "143"),
                FacultyMember("Mr. Jamal Akram", "Assistant Professor"),
                FacultyMember("Mr. Naeem Akhtar Malik", "Lecturer"),
                FacultyMember("Khawaja Tahir Mahmood", "Lecturer"),
                FacultyMember("Ms. Fazia Akhtar", "Lecturer"),
                FacultyMember("Mr. Tahir Hussain", "Lecturer"),
                FacultyMember("Mr. Jaffar Khan", "Lecturer"),
                FacultyMember("Mr. Faisal Abdullah", "Lecturer"),
                FacultyMember("Muhammad Adil", "Lecturer"),
                FacultyMember("Muhammad Aqib", "Lecturer"),
                FacultyMember("Ms. Attiya Iram", "Lecturer"),
                FacultyMember("Ms. Irum Shahzadi", "Lecturer"),
                FacultyMember("Engr. Faheem Ahmed", "Lab Engineer"),
                FacultyMember("Engr. Rizwan Munir Gillani", "Lab Engineer"),
                FacultyMember("Engr. Kashif Aziz", "Lab Engineer")
            )
        ),

        // 3 - Electrical Engineering
        DepartmentData(
            name = "Electrical Engineering",
            hodName = "Engr. Dr. Rahat Ullah",
            hodDesignation = "Assistant Professor / Incharge Dean / Head of Department",
            hodExtension = "192",
            adminExtension = "194",
            intro = "The Department of Electrical Engineering, established in 2004, is one of the prestigious departments in the field of Electrical Engineering and Computer Engineering in Pakistan. The department prepares students to handle modern life challenges using Outcome Based Education (OBE) curriculum. Graduates serve in Pakistan and represent the country in various industries and academic institutions abroad.",
            faculty = listOf(
                FacultyMember("Engr. Dr. Rahat Ullah", "Assistant Professor / HOD", "192"),
                FacultyMember("Engr. Dr. Hashim Safdar", "Assistant Professor"),
                FacultyMember("Engr. Dr. Hanif Ullah", "Assistant Professor"),
                FacultyMember("Engr. Dr. Fargham Sandhu", "Assistant Professor"),
                FacultyMember("Engr. Dr. Zubair Khalid", "Assistant Professor", "184"),
                FacultyMember("Engr. Jamal Akram", "Assistant Professor"),
                FacultyMember("Engr. Hamayun Aziz", "Lecturer"),
                FacultyMember("Engr. Shafiq ur Rahman", "Lecturer", "178"),
                FacultyMember("Engr. Saqib Riaz", "Lab Engineer"),
                FacultyMember("Engr. Muhammad Idrees", "Lab Engineer"),
                FacultyMember("Engr. Rizwan Munir Gillani", "Lab Engineer"),
                FacultyMember("Engr. Faheem Ahmed", "Lab Engineer"),
                FacultyMember("Engr. Kashif Aziz", "Lab Engineer")
            )
        ),

        // 4 - Business Administration
        DepartmentData(
            name = "Business Administration",
            hodName = "Dr. Hafiz Muhammad Ishaq",
            hodDesignation = "Assistant Professor / Head of Department",
            hodExtension = "190",
            adminExtension = "190",
            intro = "Department of Business Administration is one of the largest departments of FUUAST with an enrollment of approximately 600 students. The department offers innovative and industry-oriented programs. Programs offered include BSBA (4-year), Associate Degree in Business Administration (ADBA) 2-year, MBA, MS in Business Administration, and PhD in Business Administration.",
            faculty = listOf(
                FacultyMember("Dr. Hafiz Muhammad Ishaq", "Assistant Professor / HOD", "137"),
                FacultyMember("Dr. Nasim Qaiser", "Assistant Professor", "242"),
                FacultyMember("Dr. Mohay Ud Din Khan", "Assistant Professor"),
                FacultyMember("Dr. Mumtaz Ali", "Assistant Professor"),
                FacultyMember("Dr. Imran Anwar Mir", "Assistant Professor"),
                FacultyMember("Dr. Ghazala Shaheen", "Assistant Professor"),
                FacultyMember("Dr. Zuee Javaira", "Assistant Professor", "187"),
                FacultyMember("Dr. Saima Nosheen", "Assistant Professor"),
                FacultyMember("Dr. Mehwish Aziz Khan", "Assistant Professor"),
                FacultyMember("Dr. Huma Bilal", "Assistant Professor"),
                FacultyMember("Dr. Sadaf Nagi", "Lecturer", "189"),
                FacultyMember("Arooj Malik", "Lecturer", "186"),
                FacultyMember("Ayesha Shahid", "Lecturer"),
                FacultyMember("Khizra Ahmed", "Lecturer", "149"),
                FacultyMember("Hidayat Ali Khan", "Lecturer"),
                FacultyMember("Haris Raza", "Lecturer"),
                FacultyMember("Shafqat Hussain", "Lecturer"),
                FacultyMember("Faiz Ahmed", "Lecturer"),
                FacultyMember("Ammara Sheikh", "Lecturer")
            )
        ),

        // 5 - Economics
        DepartmentData(
            name = "Economics",
            hodName = "Dr. Ihtsham Ul Haq Padda",
            hodDesignation = "Associate Professor / Head of Department",
            hodExtension = "206",
            adminExtension = "208",
            intro = "The BS Economics program aims to achieve the highest possible standards of education, teaching, and research in economics. It is a 4-year program spanning 8 semesters requiring 132 credit hours with a minimum CGPA of 2.5/4. Admission is open to Intermediate graduates with at least 45% marks in any discipline. The program is offered in both Spring and Autumn sessions.",
            faculty = listOf(
                FacultyMember("Dr. Adiqa Kausar Kiani", "Associate Professor"),
                FacultyMember("Dr. Ihtsham Ul Haq Padda", "Associate Professor / HOD", "214"),
                FacultyMember("Dr. Muhammad Tariq Mahmood", "Assistant Professor", "215"),
                FacultyMember("Dr. Sadaf Shahab", "Assistant Professor", "215"),
                FacultyMember("Dr. Sadia Safdar", "Assistant Professor", "211"),
                FacultyMember("Dr. Azra Khan", "Assistant Professor", "213"),
                FacultyMember("Dr. Zubaria Andlib", "Assistant Professor", "149"),
                FacultyMember("Dr. Anila Sultana", "Assistant Professor", "210")
            )
        ),

        // 6 - Commerce
        DepartmentData(
            name = "Commerce",
            hodName = "Dr. Malik Adil Pasha",
            hodDesignation = "Assistant Professor / Head of Department",
            hodExtension = "226",
            adminExtension = "227",
            intro = "The Department of Commerce was established in 2012 at the Islamabad Campus. Since its launch, the department has grown rapidly with over 3000 students having passed out with B.Com, BS Commerce, and M.Com degrees. The department offers programs supported by full-time and visiting faculty with PhD and MS degrees. Regular seminars, field trips, and workshops are conducted for students.",
            faculty = listOf(
                FacultyMember("Dr. Malik Adil Pasha", "Assistant Professor / HOD", "226"),
                FacultyMember("Dr. Syeda Faiza Urooj", "Assistant Professor (On Deputation)"),
                FacultyMember("Ms. Sadia Rashid", "Lecturer", "235"),
                FacultyMember("Ch. Muhammad Waseem", "Lecturer", "234"),
                FacultyMember("Malik Muhammad Ishtiaq Amir", "Lecturer", "234"),
                FacultyMember("Muhammad Mehtab Hussain", "Lecturer"),
                FacultyMember("Kashif Amin Butt", "Lecturer", "223"),
                FacultyMember("Shafiq Ul Mulk", "Lecturer"),
                FacultyMember("Ms. Asma Nazeer", "Lecturer"),
                FacultyMember("Muhammad Asif Chaudhary", "Lecturer"),
                FacultyMember("Muhammad Atif", "Lecturer", "221")
            )
        ),

        // 7 - English
        DepartmentData(
            name = "English",
            hodName = "Dr. Atia Anwar Zoon",
            hodDesignation = "Assistant Professor / Head of Department",
            hodExtension = "243",
            adminExtension = "146",
            intro = "The Department of English at FUUAST started the BS English (Language & Literature) Program in 2022. The curriculum strikes a harmonious balance between Literature and Language, proceeding from foundational to advanced courses. The department focuses on co-curricular activities through the English Literary Society (ELS). Within a short span, the department has enrolled 250+ students and is emerging as one of the best departments.",
            faculty = listOf(
                FacultyMember("Dr. Atia Anwar Zoon", "Assistant Professor / HOD", "243"),
                FacultyMember("Mr. Faisal Hameed Butt", "Lecturer"),
                FacultyMember("Ms. Qurat-ul-Ain Iqbal", "Lecturer"),
                FacultyMember("Ms. Sarwat Farid Khan Khalil", "Lecturer"),
                FacultyMember("Ms. Saadia Saba", "Lecturer")
            )
        ),

        // 8 - International Relations
        DepartmentData(
            name = "International Relations",
            hodName = "Dr. Uzma Siraj",
            hodDesignation = "Assistant Professor / Head of Department",
            hodExtension = "239",
            adminExtension = "239",
            intro = "The Department of International Relations, established in 2021, seeks to advance the science of politics and international relations through teaching and research. Courses are designed to develop strong conceptual background, up-to-date information, and critical thinking in students. The department focuses on the most pressing foreign policy problems and international issues, preparing future policy professionals with the necessary hard and soft skills.",
            faculty = listOf(
                FacultyMember("Dr. Uzma Siraj", "Assistant Professor / HOD", "239"),
                FacultyMember("Dr. Najam Us Saqib", "Lecturer"),
                FacultyMember("Taimur Khan", "Lecturer"),
                FacultyMember("Samina Rehmat", "Lecturer")
            )
        ),

        // 9 - Mass Communication
        DepartmentData(
            name = "Mass Communication",
            hodName = "Dr. Muhammad Sher Juni",
            hodDesignation = "Assistant Professor / Head of Department",
            hodExtension = "N/A",
            adminExtension = "N/A",
            intro = "The Department of Mass Communication was established in 2021. It plays a significant role in disseminating and strengthening media education in the country. The department offers a four-year BS program as per HEC directives. Admissions are granted on a merit basis. The department has highly qualified faculty with excellent teaching experience and has been appreciated at various national and international journalism and media studies forums.",
            faculty = listOf(
                FacultyMember("Dr. Muhammad Sher Juni", "Assistant Professor / HOD"),
                FacultyMember("Dr. Sikander Ali", "Assistant Professor")
            )
        ),

        // 10 - Islamic Studies
        DepartmentData(
            name = "Islamic Studies",
            hodName = "Dr. Muhammad Irfan",
            hodDesignation = "Assistant Professor / Head of Department",
            hodExtension = "196",
            adminExtension = "199",
            intro = "The Department of Islamic Studies at FUUAST Islamabad is dedicated to providing quality education in Islamic sciences. The department offers programs that combine classical Islamic knowledge with modern academic approaches. It aims to produce graduates who are well-versed in Islamic teachings and can contribute meaningfully to society. The faculty comprises highly qualified scholars with expertise in various fields of Islamic Studies.",
            faculty = listOf(
                FacultyMember("Dr. Muhammad Irfan", "Assistant Professor / HOD", "196"),
                FacultyMember("Dr. Hafiz Abdul Rashid", "Assistant Professor"),
                FacultyMember("Dr. Habib Ur Rehman", "Assistant Professor"),
                FacultyMember("Dr. Shazia Rasheed Abbasi", "Lecturer", "244"),
                FacultyMember("Dr. Abdul Ghani", "Lecturer"),
                FacultyMember("Dr. Hafiz Muhammad Naveed", "Lecturer (Contractual)")
            )
        ),

        // 11 - Urdu
        DepartmentData(
            name = "Urdu",
            hodName = "Dr. Fehmida Tabassum",
            hodDesignation = "Assistant Professor / Head of Department",
            hodExtension = "200",
            adminExtension = "197",
            intro = "The Department of Urdu at FUUAST Islamabad is committed to promoting Urdu language and literature as a vital part of Pakistan's cultural and intellectual heritage. The department offers programs that cover classical and modern Urdu literature, linguistics, and criticism. It aims to produce graduates with a deep understanding of Urdu as a language of science, culture, and communication, contributing to the preservation and development of the national language.",
            faculty = listOf(
                FacultyMember("Dr. Fehmida Tabassum", "Assistant Professor / HOD", "200"),
                FacultyMember("Dr. Naheed Qamar", "Associate Professor"),
                FacultyMember("Dr. Syed Aun Sajid", "Assistant Professor", "198"),
                FacultyMember("Dr. Zeenat Afshan", "Assistant Professor"),
                FacultyMember("Dr. Sadia Tahir", "Assistant Professor")
            )
        ),

        // 12 - Pharmacy
        DepartmentData(
            name = "Pharmacy",
            hodName = "To Be Announced",
            hodDesignation = "",
            hodExtension = "",
            adminExtension = "",
            intro = "Coming Soon — Department details will be updated shortly.",
            faculty = listOf()
        ),

        // 13 - Mathematics
        DepartmentData(
            name = "Mathematical Sciences",
            hodName = "Dr. Amer Bilal Mann",
            hodDesignation = "Assistant Professor / Head of Department",
            hodExtension = "195",
            adminExtension = "194",
            intro = "The Department of Mathematical Sciences consists of highly qualified researchers and educationists. The faculty offers a variety of modern courses in ADP, BS (Hons), and BS Hons Special degrees. The department is committed to providing an innovative and supportive environment where students develop a thorough understanding of mathematical sciences and are empowered through mastery of core content and its real-world applications.",
            faculty = listOf(
                FacultyMember("Dr. Amer Bilal Mann", "Assistant Professor / HOD", "195"),
                FacultyMember("Dr. Aamir Nadeem", "Assistant Professor (Ex-Pakistan Leave)"),
                FacultyMember("Mr. Nadeem Nasir", "Assistant Professor", "191"),
                FacultyMember("Mr. Jahan Nawaz", "Assistant Professor"),
                FacultyMember("Dr. Abdul Qayyum", "Assistant Professor")
            )
        ),

        // 14 - Physics
        DepartmentData(
            name = "Physics",
            hodName = "Dr. Muhammad Zubair Khan Niazi",
            hodDesignation = "Associate Professor / Head of Department",
            hodExtension = "162",
            adminExtension = "164",
            intro = "The Department of Physics aims to provide a quality academic and research environment. The department offers programs in fundamental areas of Physics including Material Science, Semiconductor Physics, Electrodynamics, Laser Spectroscopy, Nano-Science, Plasma Physics and Electronics. Research groups include Laser Spectroscopy, Material Science, High Energy Physics, Nano Sciences, Plasma Physics, and Semi-Conductor Physics.",
            faculty = listOf(
                FacultyMember("Dr. Muhammad Zubair Khan Niazi", "Associate Professor / HOD", "162"),
                FacultyMember("Dr. Ijaz Ahmed", "Associate Professor"),
                FacultyMember("Dr. Muhammad Imran Shahzad", "Assistant Professor", "163"),
                FacultyMember("Dr. Aurang Zeb", "Assistant Professor", "160"),
                FacultyMember("Dr. Mahtab Ahmad Khan", "Assistant Professor"),
                FacultyMember("Mr. Ahmad Saeed", "Assistant Professor"),
                FacultyMember("Mr. Mustansar Nadeem", "Assistant Professor"),
                FacultyMember("Mrs. Sania Shaheen", "Lecturer", "152"),
                FacultyMember("Mr. Muhammad Saddique", "Lecturer")
            )
        ),

        // 15 - Statistics
        DepartmentData(
            name = "Statistics",
            hodName = "To Be Announced",
            hodDesignation = "",
            hodExtension = "",
            adminExtension = "",
            intro = "Coming Soon — Department details will be updated shortly.",
            faculty = listOf()
        )
    )

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_department_detail, container, false)
        val deptId = arguments?.getInt("departmentId") ?: 0
        val dept = departments[deptId]

        // Title
        view.findViewById<TextView>(R.id.tvDeptTitle).text = "Dept. of ${dept.name}"

        // HOD
        view.findViewById<TextView>(R.id.tvHODName).text = dept.hodName
        view.findViewById<TextView>(R.id.tvHODDesignation).text = dept.hodDesignation
        view.findViewById<TextView>(R.id.tvHODPhone).text =
            if (dept.hodExtension.isNotEmpty()) "Ext: ${dept.hodExtension}" else "N/A"

        // HOD Call button
        view.findViewById<LinearLayout>(R.id.btnCallHOD)?.setOnClickListener {
            if (dept.hodExtension.isNotEmpty()) dialExtension(dept.hodExtension)
        }

        // Admin Office
        view.findViewById<TextView>(R.id.tvAdminPhone).text =
            if (dept.adminExtension.isNotEmpty()) "Ext: ${dept.adminExtension}" else "N/A"
        view.findViewById<LinearLayout>(R.id.btnCallAdmin)?.setOnClickListener {
            if (dept.adminExtension.isNotEmpty()) dialExtension(dept.adminExtension)
        }

        // Intro
        view.findViewById<TextView>(R.id.tvDeptIntro).text = dept.intro

        // Faculty List
        val facultyContainer = view.findViewById<LinearLayout>(R.id.facultyContainer)
        facultyContainer.removeAllViews()

        if (dept.faculty.isEmpty()) {
            val tv = TextView(requireContext())
            tv.text = "Coming Soon"
            tv.textSize = 14f
            tv.setPadding(16, 16, 16, 16)
            facultyContainer.addView(tv)
        } else {
            dept.faculty.forEachIndexed { index, member ->
                val row = LayoutInflater.from(requireContext())
                    .inflate(R.layout.item_faculty, facultyContainer, false)

                row.findViewById<TextView>(R.id.tvFacultyNumber).text = "${index + 1}"
                row.findViewById<TextView>(R.id.tvFacultyName).text = member.name
                row.findViewById<TextView>(R.id.tvFacultyDesignation).text = member.designation

                val extText = row.findViewById<TextView>(R.id.tvFacultyExt)
                if (member.extension.isNotEmpty()) {
                    extText.text = "Ext: ${member.extension}"
                    extText.visibility = View.VISIBLE
                    row.setOnClickListener { dialExtension(member.extension) }
                } else {
                    extText.visibility = View.GONE
                }

                // Divider
                if (index < dept.faculty.size - 1) {
                    val divider = View(requireContext())
                    divider.layoutParams = LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT, 1
                    )
                    divider.setBackgroundColor(
                        resources.getColor(R.color.divider, null)
                    )
                    facultyContainer.addView(row)
                    facultyContainer.addView(divider)
                } else {
                    facultyContainer.addView(row)
                }
            }
        }

        return view
    }

    private fun dialExtension(ext: String) {
        val baseNumber = "0519252860"
        val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$baseNumber,,$ext"))
        startActivity(intent)
    }
}