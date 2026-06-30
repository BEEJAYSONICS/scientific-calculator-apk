package com.example.scicalc

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.GridLayout
import android.widget.RadioGroup
import android.widget.TextView
import androidx.fragment.app.Fragment

/**
 * Matrix operations for square matrices from 2x2 up to 4x4:
 * addition, subtraction, multiplication, determinant, transpose.
 * Input grids are generated dynamically based on the chosen size.
 */
class MatrixFragment : Fragment() {

    private val TAG = "LifecycleDemo-Matrix"

    private lateinit var rgSize: RadioGroup
    private lateinit var gridA: GridLayout
    private lateinit var gridB: GridLayout
    private lateinit var tvMatrixResult: TextView

    private var size = 2
    private lateinit var cellsA: Array<Array<EditText>>
    private lateinit var cellsB: Array<Array<EditText>>

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? {
        Log.d(TAG, "onCreateView() called")
        return inflater.inflate(R.layout.fragment_matrix, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        Log.d(TAG, "onViewCreated() called")

        rgSize = view.findViewById(R.id.rgSize)
        gridA = view.findViewById(R.id.gridA)
        gridB = view.findViewById(R.id.gridB)
        tvMatrixResult = view.findViewById(R.id.tvMatrixResult)

        buildGrids(2)

        rgSize.setOnCheckedChangeListener { _, checkedId ->
            val newSize = when (checkedId) {
                R.id.rb2 -> 2
                R.id.rb3 -> 3
                R.id.rb4 -> 4
                else -> 2
            }
            buildGrids(newSize)
        }

        view.findViewById<Button>(R.id.btnAdd).setOnClickListener { doAddSub(true) }
        view.findViewById<Button>(R.id.btnSub).setOnClickListener { doAddSub(false) }
        view.findViewById<Button>(R.id.btnMul).setOnClickListener { doMultiply() }
        view.findViewById<Button>(R.id.btnDetA).setOnClickListener { doDeterminant() }
        view.findViewById<Button>(R.id.btnTransA).setOnClickListener { doTranspose() }
    }

    private fun buildGrids(n: Int) {
        size = n
        gridA.columnCount = n
        gridB.columnCount = n
        gridA.removeAllViews()
        gridB.removeAllViews()

        cellsA = Array(n) { Array(n) { makeCell() } }
        cellsB = Array(n) { Array(n) { makeCell() } }

        for (i in 0 until n) for (j in 0 until n) gridA.addView(cellsA[i][j])
        for (i in 0 until n) for (j in 0 until n) gridB.addView(cellsB[i][j])

        tvMatrixResult.text = "Result will appear here"
    }

    private fun makeCell(): EditText {
        val et = EditText(requireContext())
        et.setHint("0")
        // Apply style programmatically since style XML attr needs a constructor variant
        et.layoutParams = GridLayout.LayoutParams().apply {
            width = (60 * resources.displayMetrics.density).toInt()
            height = (50 * resources.displayMetrics.density).toInt()
            setMargins(4, 4, 4, 4)
        }
        et.setBackgroundColor(resources.getColor(R.color.display_bg, null))
        et.setTextColor(resources.getColor(R.color.white, null))
        et.gravity = android.view.Gravity.CENTER
        et.inputType = android.text.InputType.TYPE_CLASS_NUMBER or
                android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL or
                android.text.InputType.TYPE_NUMBER_FLAG_SIGNED
        return et
    }

    private fun readMatrix(cells: Array<Array<EditText>>): Array<DoubleArray> {
        return Array(size) { i ->
            DoubleArray(size) { j ->
                cells[i][j].text.toString().toDoubleOrNull() ?: 0.0
            }
        }
    }

    private fun doAddSub(isAdd: Boolean) {
        val a = readMatrix(cellsA)
        val b = readMatrix(cellsB)
        val result = Array(size) { i -> DoubleArray(size) { j -> if (isAdd) a[i][j] + b[i][j] else a[i][j] - b[i][j] } }
        tvMatrixResult.text = formatMatrix(result)
    }

    private fun doMultiply() {
        val a = readMatrix(cellsA)
        val b = readMatrix(cellsB)
        val result = Array(size) { i ->
            DoubleArray(size) { j ->
                var sum = 0.0
                for (k in 0 until size) sum += a[i][k] * b[k][j]
                sum
            }
        }
        tvMatrixResult.text = formatMatrix(result)
    }

    private fun doDeterminant() {
        val a = readMatrix(cellsA)
        val det = determinant(a, size)
        tvMatrixResult.text = "det(A) = ${trim(det)}"
    }

    private fun doTranspose() {
        val a = readMatrix(cellsA)
        val result = Array(size) { i -> DoubleArray(size) { j -> a[j][i] } }
        tvMatrixResult.text = formatMatrix(result)
    }

    /** Recursive cofactor-expansion determinant, fine for n up to 4. */
    private fun determinant(m: Array<DoubleArray>, n: Int): Double {
        if (n == 1) return m[0][0]
        if (n == 2) return m[0][0] * m[1][1] - m[0][1] * m[1][0]
        var det = 0.0
        for (col in 0 until n) {
            val minor = Array(n - 1) { DoubleArray(n - 1) }
            for (i in 1 until n) {
                var minorCol = 0
                for (j in 0 until n) {
                    if (j == col) continue
                    minor[i - 1][minorCol] = m[i][j]
                    minorCol++
                }
            }
            val sign = if (col % 2 == 0) 1 else -1
            det += sign * m[0][col] * determinant(minor, n - 1)
        }
        return det
    }

    private fun formatMatrix(m: Array<DoubleArray>): String {
        val sb = StringBuilder()
        for (row in m) {
            sb.append(row.joinToString("  ") { trim(it) })
            sb.append("\n")
        }
        return sb.toString().trim()
    }

    private fun trim(d: Double): String {
        return if (d == d.toLong().toDouble()) d.toLong().toString() else String.format("%.3f", d)
    }

    override fun onStart() { super.onStart(); Log.d(TAG, "onStart() called") }
    override fun onResume() { super.onResume(); Log.d(TAG, "onResume() called") }
    override fun onPause() { super.onPause(); Log.d(TAG, "onPause() called") }
    override fun onStop() { super.onStop(); Log.d(TAG, "onStop() called") }
    override fun onDestroyView() { super.onDestroyView(); Log.d(TAG, "onDestroyView() called") }
}
