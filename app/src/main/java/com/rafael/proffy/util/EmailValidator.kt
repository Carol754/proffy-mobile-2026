package com.rafael.proffy.util

import android.util.Patterns

object EmailValidator {

    fun isValid(email: String): Boolean {
        return email.isNotEmpty() && Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }
}