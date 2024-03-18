package com.ripenapp.plasso.utils

import android.app.DatePickerDialog
import android.content.Context
import android.os.Build
import android.util.Log
import android.widget.DatePicker
import androidx.annotation.RequiresApi
import com.ripenapp.plasso.interface_.CommonInterface
import java.util.*

class FilterDate {


    companion object {
        private lateinit var pickerForm: DatePickerDialog
        private lateinit var pickerTo: DatePickerDialog
        private lateinit var fromDateValue: String
        private lateinit var toDataValue: String
        private var fromDay:Int=0
        private var fromMonth:Int=0
        private var fromYear:Int=0


        @RequiresApi(Build.VERSION_CODES.LOLLIPOP)
        @JvmStatic
        fun selectFromDate(context: Context, commonInterface: CommonInterface<String>) {
            val calendar = Calendar.getInstance()
            fromDay = calendar.get(Calendar.DAY_OF_MONTH)
            fromMonth = calendar.get(Calendar.MONTH)
            fromYear = calendar.get(Calendar.YEAR)

            pickerForm = DatePickerDialog(
                context, { datePicker: DatePicker?, years: Int, monthOfYear: Int, dayOfMonth: Int ->

                    val month1 = monthOfYear + 1
                    var formattedMonth = "$month1"
                    var formattedDayOfMonth = "$dayOfMonth"
                    if (month1 < 10) formattedMonth = "0$month1"
                    if (dayOfMonth < 10) formattedDayOfMonth = "0$dayOfMonth"
                    fromDay = dayOfMonth
                    fromMonth = monthOfYear
                    fromYear = years
                    fromDateValue = "$formattedDayOfMonth-$formattedMonth-$years"
                    /*  imageList.remove(getAdapterPosition());
    docList.remove(getAdapterPosition());
    notifyDataSetChanged();*/
  commonInterface.getValue(fromDateValue)
                }, fromYear, fromMonth, fromDay
            )
            pickerForm.datePicker.maxDate = calendar.timeInMillis
            pickerForm.show()
        }

        fun selectToDate(context: Context, commonInterface: CommonInterface<String>) {
            val calendar = Calendar.getInstance()
            val day = calendar[Calendar.DAY_OF_MONTH]
            val month = calendar[Calendar.MONTH]
            val year = calendar[Calendar.YEAR]

            pickerTo = DatePickerDialog(
                context,
                { view, year1, monthOfYear, dayOfMonth ->
                    val month1 = monthOfYear + 1
                    var formattedMonth = "" + month1
                    var formattedDayOfMonth = "" + dayOfMonth
                    if (month1 < 10) {
                        formattedMonth = "0$month1"
                    }
                    if (dayOfMonth < 10) {
                        formattedDayOfMonth = "0$dayOfMonth"
                    }

                    toDataValue = "$formattedDayOfMonth-$formattedMonth-$year1"
                    commonInterface.getValue(toDataValue)
                }, year, month, day
            )
            Log.e("TAG", "selectToDate: $fromDay$fromMonth$fromYear" )
            val minDay = fromDay
            val minMonth = fromMonth
            val minYear = fromYear
            calendar.set(minYear, minMonth , minDay+1)

            pickerTo.datePicker.minDate = calendar.timeInMillis
            val calendarMax = Calendar.getInstance()
            val dayMax = calendarMax[Calendar.DAY_OF_MONTH]
            val monthMax = calendarMax[Calendar.MONTH]
            val yearMax = calendarMax[Calendar.YEAR]
            calendarMax.set(yearMax,monthMax,dayMax)

            pickerTo.datePicker.maxDate = calendarMax.timeInMillis

            // Changing mCalendar date from current to
//            // some random MAX day 20/08/2021 20 Aug 2021
//            val maxDay = 11
//            val maxMonth = 4
//            val maxYear = 2022
//            calendar.set(maxYear, maxMonth - 1, maxDay)


            pickerTo.show()
        }
    }
}