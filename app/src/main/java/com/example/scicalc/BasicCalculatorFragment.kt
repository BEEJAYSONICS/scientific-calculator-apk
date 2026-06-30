package com.example.scicalc

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment

/**
 * Basic Calculator: addition, subtraction, multiplication, division.
 * Uses a running "expression" string built up from button presses,
 * evaluated left-to-right (standard simple-calculator behaviour, not
 * full operator precedence — matches what a basic 4-function calculator does).
 */
class BasicCalculatorFragment : Fragment() {

    private val TAG = "LifecycleDemo-Basic"

    private lateinit var tvResult: TextView
    private lateinit var tvExpression: TextView

    private var currentInput = StringBuilder()
    private var firstOperand: Double? = null
    private var pendingOp: Char? = null
    private var resultShown = false

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? {
        Log.d(TAG, "onCreateView() called")
        return inflater.inflate(R.layout.fragment_basic, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        Log.d(TAG, "onViewCreated() called")

        tvResult = view.findViewById(R.id.tvResult)
        tvExpression = view.findViewById(R.id.tvExpression)

        view.findViewById<Button>(R.id.btn0).setOnClickListener { onDigit("0") }
        view.findViewById<Button>(R.id.btn1).setOnClickListener { onDigit("1") }
        view.findViewById<Button>(R.id.btn2).setOnClickListener { onDigit("2") }
        view.findViewById<Button>(R.id.btn3).setOnClickListener { onDigit("3") }
        view.findViewById<Button>(R.id.btn4).setOnClickListener { onDigit("4") }
        view.findViewById<Button>(R.id.btn5).setOnClickListener { onDigit("5") }
        view.findViewById<Button>(R.id.btn6).setOnClickListener { onDigit("6") }
        view.findViewById<Button>(R.id.btn7).setOnClickListener { onDigit("7") }
        view.findViewById<Button>(R.id.btn8).setOnClickListener { onDigit("8") }
        view.findViewById<Button>(R.id.btn9).setOnClickListener { onDigit("9") }
        view.findViewById<Button>(R.id.btnDot).setOnClickListener { onDot() }

        view.findViewById<Button>(R.id.btnPlus).setOnClickListener { onOperator('+') }
        view.findViewById<Button>(R.id.btnMinus).setOnClickListener { onOperator('-') }
        view.findViewById<Button>(R.id.btnMultiply).setOnClickListener { onOperator('×') }
        view.findViewById<Button>(R.id.btnDivide).setOnClickListener { onOperator('÷') }

        view.findViewById<Button>(R.id.btnEquals).setOnClickListener { onEquals() }
        view.findViewById<Button>(R.id.btnClear).setOnClickListener { onClear() }
        view.findViewById<Button>(R.id.btnBackspace).setOnClickListener { onBackspace() }
        view.findViewById<Button>(R.id.btnSign).setOnClickListener { onToggleSign() }
        view.findViewById<Button>(R.id.btnPercent).setOnClickListener { onPercent() }
    }

    private fun onDigit(d: String) {
        if (resultShown) { currentInput.clear(); resultShown = false }
        currentInput.append(d)
        tvResult.text = currentInput.toString()
    }

    private fun onDot() {
        if (resultShown) { currentInput.clear(); resultShown = false }
        if (!currentInput.contains(".")) {
            if (currentInput.isEmpty()) currentInput.append("0")
            currentInput.append(".")
            tvResult.text = currentInput.toString()
        }
    }

    private fun onOperator(op: Char) {
        if (currentInput.isEmpty() && firstOperand == null) return
        if (currentInput.isNotEmpty()) {
            val value = currentInput.toString().toDouble()
            firstOperand = if (firstOperand == null) value else applyOp(firstOperand!!, value, pendingOp!!)
            currentInput.clear()
        }
        pendingOp = op
        tvExpression.text = "${formatNum(firstOperand!!)} $op"
        resultShown = false
    }

    private fun onEquals() {
        if (firstOperand == null || pendingOp == null || currentInput.isEmpty()) return
        val second = currentInput.toString().toDouble()
        val result = applyOp(firstOperand!!, second, pendingOp!!)
        tvExpression.text = "${formatNum(firstOperand!!)} $pendingOp ${formatNum(second)} ="
        tvResult.text = formatNum(result)
        currentInput = StringBuilder(formatNum(result))
        firstOperand = null
        pendingOp = null
        resultShown = true
    }

    private fun applyOp(a: Double, b: Double, op: Char): Double {
        return when (op) {
            '+' -> a + b
            '-' -> a - b
            '×' -> a * b
            '÷' -> if (b == 0.0) Double.NaN else a / b
            else -> b
        }
    }

    private fun onClear() {
        currentInput.clear()
        firstOperand = null
        pendingOp = null
        resultShown = false
        tvResult.text = "0"
        tvExpression.text = ""
    }

    private fun onBackspace() {
        if (currentInput.isNotEmpty()) {
            currentInput.deleteCharAt(currentInput.length - 1)
            tvResult.text = if (currentInput.isEmpty()) "0" else currentInput.toString()
        }
    }

    private fun onToggleSign() {
        if (currentInput.isNotEmpty()) {
            val value = currentInput.toString().toDoubleOrNull() ?: return
            currentInput = StringBuilder(formatNum(-value))
            tvResult.text = currentInput.toString()
        }
    }

    private fun onPercent() {
        if (currentInput.isNotEmpty()) {
            val value = currentInput.toString().toDoubleOrNull() ?: return
            currentInput = StringBuilder(formatNum(value / 100.0))
            tvResult.text = currentInput.toString()
        }
    }

    private fun formatNum(d: Double): String {
        if (d.isNaN()) return "Error"
        return if (d == d.toLong().toDouble()) d.toLong().toString() else d.toString()
    }

    override fun onStart() { super.onStart(); Log.d(TAG, "onStart() called") }
    override fun onResume() { super.onResume(); Log.d(TAG, "onResume() called") }
    override fun onPause() { super.onPause(); Log.d(TAG, "onPause() called") }
    override fun onStop() { super.onStop(); Log.d(TAG, "onStop() called") }
    override fun onDestroyView() { super.onDestroyView(); Log.d(TAG, "onDestroyView() called") }
}
