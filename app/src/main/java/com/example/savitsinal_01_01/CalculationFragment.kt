package com.example.savitsinal_01_01

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.core.text.set
import androidx.fragment.app.FragmentTransaction

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [CalculationFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class CalculationFragment : Fragment() {
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null

    private lateinit var txtNumber: EditText
    private lateinit var txtFrom: Spinner
    private lateinit var txtTo: Spinner
    private lateinit var txtResult: TextView
    private lateinit var buttonCalculate: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_calculation, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        buttonCalculate = view.findViewById(R.id.btnCalculate)

        buttonCalculate.setOnClickListener {
            Calculate(view)
        }
    }

    fun Calculate(view: View)
    {
        txtNumber = view.findViewById(R.id.InputNum)
        txtFrom = view.findViewById(R.id.spinnerUnitFrom)
        txtTo = view.findViewById(R.id.spinnerUnitTo)
        txtResult = view.findViewById(R.id.Result)

        if (txtNumber.text.toString() != "" ||
            txtFrom.selectedItem != null ||
            txtTo.selectedItem != null ||
            txtNumber.toString().toInt() >= 0)
        {
            var num : Double = txtNumber.text.toString().toDouble()
            var result : Double = num

            if (txtFrom.selectedItemId < txtTo.selectedItemId)
            {
                var count : Long = txtTo.selectedItemId - txtFrom.selectedItemId
                var i : Long = 0

                while (i < count)
                {
                    result = result / 1024.0
                    i++
                }
            }
            else if (txtFrom.selectedItemId == txtTo.selectedItemId)
            {
                result = num
            }
            else
            {
                var count : Long = txtFrom.selectedItemId - txtTo.selectedItemId
                var i : Long = 0

                while (i < count)
                {
                    result = result * 1024.0
                    i++
                }
            }

            var resultString = result.toString()
            var charArray = resultString.toCharArray()
            txtResult.setText(charArray, 0, resultString.length)

            val bundle = Bundle().apply {
                putString("spinner1", txtFrom.selectedItem.toString())
                putString("spinner2", txtTo.selectedItem.toString())
                putString("result", resultString)
            }

            val fragmentTransaction: FragmentTransaction = parentFragmentManager.beginTransaction()

            val resultFragment = ResultFragment()

            resultFragment.arguments = bundle

            fragmentTransaction.replace(R.id.fragment_container_view, resultFragment)
            fragmentTransaction.addToBackStack(null)
            fragmentTransaction.commit()
        }
    }

    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment CalculationFragment.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            CalculationFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}