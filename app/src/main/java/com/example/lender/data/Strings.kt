package com.example.lender.data

object AppStrings {
    private val en = mapOf(
        "app_name" to "Lender",
        "register" to "Register",
        "name" to "Full Name",
        "reg_number" to "Registration Number",
        "mobile" to "Mobile Number",
        "department" to "Department",
        "email" to "Email Address",
        "academic_year" to "Academic Year",
        "otp_title" to "Verify OTP",
        "otp_desc" to "Enter the 4-digit code sent to your mobile",
        "verify" to "Verify",
        "invalid_otp" to "Invalid OTP. Please enter 4 digits.",
        "wrong_otp" to "Wrong OTP. Try again.",
        "welcome" to "Welcome",
        "home_title" to "From which place you are going to borrow",
        "borrow_btn" to "Borrow",
        "available" to "Available",
        "my_borrowings" to "My Borrowings",
        "settings" to "Settings",
        "profile" to "User Profile",
        "language" to "Language",
        "civil" to "Civil Engineering Department",
        "mech" to "Mechanical Engineering Department",
        "comp" to "Computer Engineering Department",
        "elec" to "Electrical and Electronic Engineering Department",
        "library" to "Library Access",
        "year_1" to "1st Year",
        "year_2" to "2nd Year",
        "year_3" to "3rd Year",
        "year_final" to "Final Year",
        "dept_none" to "No Department (1st Year)"
    )

    private val si = mapOf(
        "app_name" to "Lender",
        "register" to "ලියාපදිංචි වන්න",
        "name" to "සම්පූර්ණ නම",
        "reg_number" to "ලියාපදිංචි අංකය",
        "mobile" to "ජංගම දුරකථන අංකය",
        "department" to "දෙපාර්තමේන්තුව",
        "email" to "විද්‍යුත් තැපෑල",
        "academic_year" to "අධ්‍යයන වර්ෂය",
        "otp_title" to "OTP තහවුරු කරන්න",
        "verify" to "තහවුරු කරන්න",
        "welcome" to "ආයුබෝවන්",
        "home_title" to "ඔබ භාණ්ඩ ලබාගැනීමට බලාපොරොත්තු වන ස්ථානය තෝරන්න",
        "available" to "තිබේ",
        "my_borrowings" to "මගේ ලබාගැනීම්",
        "settings" to "සැකසුම්",
        "language" to "භාෂාව"
        // Add more as needed
    )

    private val ta = mapOf(
        "app_name" to "Lender",
        "register" to "பதிவு செய்க",
        "name" to "முழு பெயர்",
        "reg_number" to "பதிவு எண்",
        "mobile" to "கைபேசி எண்",
        "department" to "துறை",
        "email" to "மின்னஞ்சல் முகவரி",
        "academic_year" to "கல்வி ஆண்டு",
        "otp_title" to "OTP சரிபார்க்கவும்",
        "verify" to "சரிபார்க்கவும்",
        "welcome" to "வரவேற்கிறோம்",
        "home_title" to "நீங்கள் எங்கிருந்து கடன் வாங்கப் போகிறீர்கள்",
        "available" to "கிடைக்கக்கூடியது",
        "my_borrowings" to "எனது கடன்கள்",
        "settings" to "அமைப்புகள்",
        "language" to "மொழி"
        // Add more as needed
    )

    fun get(key: String, lang: AppLanguage): String {
        val map = when (lang) {
            AppLanguage.ENGLISH -> en
            AppLanguage.SINHALA -> si
            AppLanguage.TAMIL -> ta
        }
        return map[key] ?: en[key] ?: key
    }
}
