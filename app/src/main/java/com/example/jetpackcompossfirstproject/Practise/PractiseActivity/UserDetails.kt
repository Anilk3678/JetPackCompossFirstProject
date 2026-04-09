package com.example.jetpackcompossfirstproject.Practise.PractiseActivity

import android.os.Parcelable
import androidx.annotation.DrawableRes
import kotlinx.parcelize.Parcelize

@Parcelize
data class UserDetails(
    val name : String,
    val email :String,
    val phone : String,
    val address : String,
    @DrawableRes val image : Int
): Parcelable
