package ug.ac.ndejje.welcome

import androidx.annotation.DrawableRes

data class Student(
    val id: Int,
    val name: String,
    val regNumber: String,
    val course: String,
    @DrawableRes val profileImage: Int,
    val isFemale: Boolean
)
