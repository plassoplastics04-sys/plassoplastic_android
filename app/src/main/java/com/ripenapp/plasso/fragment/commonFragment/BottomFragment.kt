package com.ripenapp.plasso.fragment.commonFragment

import android.app.Activity
import android.app.DatePickerDialog
import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.AdapterView.OnItemSelectedListener
import android.widget.ArrayAdapter
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.Fragment
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.ripenapp.plasso.R
import com.ripenapp.plasso.databinding.FragmentBottomSheetBinding
import com.ripenapp.plasso.modelClass.scrapType.ScrapTypeData
import com.ripenapp.plasso.modelClass.scrapType.ScrapTypeWrapper
import com.ripenapp.plasso.retrofit.APIUtility
import com.ripenapp.plasso.utils.FilterDate
import java.util.*
import kotlin.collections.ArrayList


class BottomFragment(fragment: Fragment) : BottomSheetDialogFragment() {


    private lateinit var binding: FragmentBottomSheetBinding
    private var scrapList = ArrayList<ScrapTypeData>()
    private var filterList = ArrayList<String>()
    private var listId = ArrayList<String>()
    private val listener: ClickInterface = fragment as ClickInterface
    private var filterAdapter: ArrayAdapter<*>? = null
    private var fromDate = ""
    private var toDate = ""


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding =
            DataBindingUtil.inflate(inflater, R.layout.fragment_bottom_sheet, container, false)
        scrapApi()
        binding.click = ClickListeners()
        return binding.root;
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setStyle(BottomSheetDialogFragment.STYLE_NORMAL, R.style.CustomBottomSheetDialogTheme);

    }

    private fun scrapApi() {
        APIUtility().scrapType(
            context,
            true,
            object : APIUtility.APIResponseListener<ScrapTypeWrapper> {
                override fun onReceiveResponse(response: ScrapTypeWrapper?) {
                    if (response != null && response.status == 200) {
                        scrapList.clear()
                        if (response.data.size > 0) {
                            scrapList.addAll(response.data)
                            setFilterAdapter()

                        }
                    }
                }

                override fun onStatusFailed(response: ScrapTypeWrapper?) {
                    TODO("Not yet implemented")
                }

                override fun onFailure() {
                    TODO("Not yet implemented")
                }
            })
    }

    private fun setFilterAdapter() {
        filterList.clear()
        filterList.add(getString(R.string.type_of_scrap))
        for (i in scrapList.indices) {
            filterList.add(scrapList[i].scrap_type_name)
        }
        filterAdapter = ArrayAdapter<Any?>(
            requireActivity(),
            R.layout.support_simple_spinner_dropdown_item,
            filterList as List<Any?>
        )
        binding.idFilterSpinner.adapter = filterAdapter
        binding.idFilterSpinner.onItemSelectedListener = object : OnItemSelectedListener {
            override fun onItemSelected(p0: AdapterView<*>?, view: View?, position: Int, id: Long) {
                if (position == 0) {
                    listId.clear()
                } else {
                    listId.clear()
                    listId.add(scrapList[position - 1].id.toString())
                }
            }

            override fun onNothingSelected(p0: AdapterView<*>?) {
                TODO("Not yet implemented")
            }

        }
    }

    inner class ClickListeners {
        fun clickIt(view: View) {
            when (view.id) {
                R.id.toDateLayout -> {
                    //  showCalendar()
                    FilterDate.selectToDate(requireContext()) {
                        toDate = it
                        binding.toDate.text = toDate
                    }

                }
                R.id.fromDateLayout -> {
                    FilterDate.selectFromDate(requireContext()) {
                        fromDate = it
                        binding.fromDate.text = fromDate
                        binding.toDate.text = "to date"
                    }
                }
                R.id.applyButton -> {

                    listener.onClick(listId, fromDate, toDate)
                    dismiss()
                }
            }
        }

        private fun showCalendar() {
            val mCalendar = Calendar.getInstance()

            // Creating a simple calendar dialog.
            // It was 9 Aug 2021 when this program was developed.
            val mDialog = DatePickerDialog(
                requireContext(),
                { _, mYear, mMonth, mDay ->
                    mCalendar[Calendar.YEAR] = mYear
                    mCalendar[Calendar.MONTH] = mMonth
                    mCalendar[Calendar.DAY_OF_MONTH] = mDay
                },
                mCalendar[Calendar.YEAR],
                mCalendar[Calendar.MONTH],
                mCalendar[Calendar.DAY_OF_MONTH]
            )

            // Changing mCalendar date from current to
            // some random MIN day 15/08/2021 15 Aug 2021
            // If we want the same current day to be the MIN day,
            // then mCalendar is already set to today
            // and the below code will be unnecessary
            val minDay = 1
            val minMonth = 4
            val minYear = 2022
            mCalendar.set(minYear, minMonth - 1, minDay)
            mDialog.datePicker.minDate = mCalendar.timeInMillis

            // Changing mCalendar date from current to
            // some random MAX day 20/08/2021 20 Aug 2021
            val maxDay = 11
            val maxMonth = 4
            val maxYear = 2022
            mCalendar.set(maxYear, maxMonth - 1, maxDay)
            mDialog.datePicker.maxDate = mCalendar.timeInMillis
            mDialog.show()
        }
    }

    interface ClickInterface {
        fun onClick(array: ArrayList<String>, fromDate: String, toDate: String)
    }

}