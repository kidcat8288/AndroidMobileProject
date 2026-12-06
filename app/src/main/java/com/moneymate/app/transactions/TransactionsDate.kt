package com.moneymate.app.transactions

import android.app.DatePickerDialog
import android.content.Context
import java.util.Calendar

/** The chosen day, keeping the current time of day so same-day entries still sort in order. */
fun combineDayWithTimeOfDay(year: Int, month: Int, day: Int, timeOfDaySource: Long): Long {
    val time = Calendar.getInstance().apply { timeInMillis = timeOfDaySource }
    return Calendar.getInstance().apply {
        set(year, month, day, time.get(Calendar.HOUR_OF_DAY), time.get(Calendar.MINUTE), time.get(Calendar.SECOND))
        set(Calendar.MILLISECOND, time.get(Calendar.MILLISECOND))
    }.timeInMillis
}

/** Shows the same kind of date picker you use in Reports. Future dates are blocked. */
fun showTransactionDatePicker(context: Context, currentMillis: Long, onPicked: (Long) -> Unit) {
    val now = System.currentTimeMillis()
    val current = Calendar.getInstance().apply { timeInMillis = currentMillis }
    DatePickerDialog(
        context,
        { _, year, month, day -> onPicked(combineDayWithTimeOfDay(year, month, day, now)) },
        current.get(Calendar.YEAR),
        current.get(Calendar.MONTH),
        current.get(Calendar.DAY_OF_MONTH)
    ).apply {
        setTitle("Select transaction date")
        datePicker.maxDate = now
        show()
    }
}