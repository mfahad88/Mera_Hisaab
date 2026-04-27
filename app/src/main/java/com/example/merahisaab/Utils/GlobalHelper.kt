package com.example.merahisaab.Utils

import android.app.DatePickerDialog
import android.content.Context
import android.icu.text.SimpleDateFormat
import android.icu.util.Calendar
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import java.util.Locale

object GlobalHelper {

    fun showDatePicker(
        context: Context,
        minDate: Long? = null,
        maxDate: Long? = null,
        format: String = "dd/MM/yyyy",
        onDateSelected: (String) -> Unit
    ) {
        val calendar = Calendar.getInstance()

        val dialog = DatePickerDialog(
            context,
            { _, year, month, day ->

                val selectedCalendar = Calendar.getInstance().apply {
                    set(year, month, day)
                }

                val formattedDate = SimpleDateFormat(
                    format,
                    Locale.getDefault()
                ).format(selectedCalendar.time)

                onDateSelected(formattedDate)

            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        )

        minDate?.let { dialog.datePicker.minDate = it }
        maxDate?.let { dialog.datePicker.maxDate = it }

        dialog.show()
    }

    fun replace(
        activity: AppCompatActivity,
        containerId: Int,
        fragment: Fragment,
        addToBackStack: Boolean = true,
        tag: String? = null
    ) {
        val transaction = activity.supportFragmentManager
            .beginTransaction()
            .replace(containerId, fragment, tag)

        if (addToBackStack) {
            transaction.addToBackStack(tag ?: fragment::class.java.simpleName)
        }

        transaction.commit()
    }

    fun showAlert(
        context: Context,
        title: String,
        message: String,
        positiveText: String = "OK",
        negativeText: String? = null,
        onPositiveClick: (() -> Unit)? = null,
        onNegativeClick: (() -> Unit)? = null,
        cancelable: Boolean = true
    ) {
        val builder = AlertDialog.Builder(context)
            .setTitle(title)
            .setMessage(message)
            .setCancelable(cancelable)
            .setPositiveButton(positiveText) { dialog, _ ->
                dialog.dismiss()
                onPositiveClick?.invoke()
            }

        negativeText?.let {
            builder.setNegativeButton(it) { dialog, _ ->
                dialog.dismiss()
                onNegativeClick?.invoke()
            }
        }

        builder.show()
    }
}