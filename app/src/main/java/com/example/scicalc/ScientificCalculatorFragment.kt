package com.example.scicalc

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.fragment.app.Fragment
import kotlin.math.*

/**
 * Scientific Calculator: trigonometric, hyperbolic, and other common
 * scientific functions. Angles are entered/interpreted in degrees for
 * trig functions and converted to radians internally.
 */
class ScientificCalculatorFragment : Fragment() {

    private val TAG = "LifecycleDemo-Scientific"
    private lateinit var etInput: EditText
    private lateinit var tvSciResult: TextView

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? {
        Log.d(TAG, "onCreateView() called")
        return inflater.inflate(R.layout.fragment_scientific, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        Log.d(TAG, "onViewCreated() called")

        etInput = view.findViewById(R.id.etInput)
        tvSciResult = view.findViewById(R.id.tvSciResult)

        view.findViewById<Button>(R.id.btnSin).setOnClickListener { compute("sin") { x -> sin(Math.toRadians(x)) } }
        view.findViewById<Button>(R.id.btnCos).setOnClickListener { compute("cos") { x -> cos(Math.toRadians(x)) } }
        view.findViewById<Button>(R.id.btnTan).setOnClickListener { compute("tan") { x -> tan(Math.toRadians(x)) } }

        view.findViewById<Button>(R.id.btnSinh).setOnClickListener { compute("sinh") { x -> sinh(x) } }
        view.findViewById<Button>(R.id.btnCosh).setOnClickListener { compute("cosh") { x -> cosh(x) } }
        view.findViewById<Button>(R.id.btnTanh).setOnClickListener { compute("tanh") { x -> tanh(x) } }

        view.findViewById<Button>(R.id.btnSqrt).setOnClickListener { compute("√") { x -> if (x < 0) Double.NaN else sqrt(x) } }
        view.findViewById<Button>(R.id.btnSquare).setOnClickListener { compute("²") { x -> x * x } }
        view.findViewById<Button>(R.id.btnLog).setOnClickListener { compute("log") { x -> if (x <= 0) Double.NaN else log10(x) } }
        view.findViewById<Button>(R.id.btnLn).setOnClickListener { compute("ln") { x -> if (x <= 0) Double.NaN else ln(x) } }
        view.findViewById<Button>(R.id.btnInverse).setOnClickListener { compute("1/x") { x -> if (x == 0.0) Double.NaN else 1.0 / x } }
        view.findViewById<Button>(R.id.btnFactorial).setOnClickListener { computeFactorial() }
    }

    private fun compute(label: String, fn: (Double) -> Double) {
        val x = etInput.text.toString().toDoubleOrNull()
        if (x == null) {
            tvSciResult.text = "Result: enter a valid number"
            return
        }
        val result = fn(x)
        tvSciResult.text = if (result.isNaN()) "Result: undefined"
        else "$label($x) = ${formatResult(result)}"
    }

    private fun computeFactorial() {
        val x = etInput.text.toString().toDoubleOrNull()
        if (x == null || x < 0 || x != floor(x) || x > 170) {
            tvSciResult.text = "Result: enter a non-negative integer ≤ 170"
            return
        }
        var result = 1.0
        for (i in 2..x.toInt()) result *= i
        tvSciResult.text = "${x.toInt()}! = ${formatResult(result)}"
    }

    private fun formatResult(d: Double): String {
        return if (d == d.toLong().toDouble() && abs(d) < 1e15) d.toLong().toString()
        else String.format("%.6f", d)
    }

    override fun onStart() { super.onStart(); Log.d(TAG, "onStart() called") }
    override fun onResume() { super.onResume(); Log.d(TAG, "onResume() called") }
    override fun onPause() { super.onPause(); Log.d(TAG, "onPause() called") }
    override fun onStop() { super.onStop(); Log.d(TAG, "onStop() called") }
    override fun onDestroyView() { super.onDestroyView(); Log.d(TAG, "onDestroyView() called") }
}
