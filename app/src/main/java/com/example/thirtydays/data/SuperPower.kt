package com.example.thirtydays.data

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class SuperPower(
    @StringRes val nameResId: Int,
    @StringRes val descResId: Int,
    @DrawableRes val imgResId: Int
)