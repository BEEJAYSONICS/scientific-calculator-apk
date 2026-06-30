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
import kotlin.math.pow
import kotlin.math.sqrt

/**
 * Statistical computations on a user-entered data set, plus
 * permutations (nPr) and combinations (nCr).
 */
class StatisticsFragment : Fragment() {

    private val TAG = "LifecycleDemo-Stats"

    private lateinit var etDataSet: EditText
    private lateinit var tvStatsResult: TextView
    private lateinit var etN: EditText
    private lateinit var etR: EditText
    private lateinit var tvCombResult: TextView

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? {
        Log.d(TAG, "onCreateView() called")
        return inflater.inflate(R.layout.fragment_stats, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        Log.d(TAG, "onViewCreated() called")

        etDataSet = view.findViewById(R.id.etDataSet)
        tvStatsResult = view.findViewById(R.id.tvStatsResult)
        etN = view.findViewById(R.id.etN)
        etR = view.findViewById(R.id.etR)
        tvCombResult = view.findViewById(R.id.tvCombResult)

        view.findViewById<Button>(R.id.btnMean).setOnClickListener { showStat("Mean") { it.average() } }
        view.findViewById<Button>(R.id.btnMedian).setOnClickListener { showStat("Median") { median(it) } }
        view.findViewById<Button>(R.id.btnMode).setOnClickListener { showModeStat() }
        view.findViewById<Button>(R.id.btnStdDev).setOnClickListener { showStat("Std Dev") { sqrt(variance(it)) } }
        view.findViewById<Button>(R.id.btnVariance).setOnClickListener { showStat("Variance") { variance(it) } }
        view.findViewById<Button>(R.id.btnRange).setOnClickListener { showStat("Range") { (it.max() - it.min()) } }

        view.findViewById<Button>(R.id.btnPermutation).setOnClickListener { showPermutation() }
        view.findViewById<Button>(R.id.btnCombination).setOnClickListener { showCombination() }
    }

    private fun parseData(): DoubleArray? {
        val raw = etDataSet.text.toString()
        val parts = raw.split(",").map { it.trim() }.filter { it.isNotEmpty() }
        if (parts.isEmpty()) return null
        val nums = parts.mapNotNull { it.toDoubleOrNull() }
        if (nums.size != parts.size) return null
        return nums.toDoubleArray()
    }

    private fun showStat(label: String, fn: (DoubleArray) -> Double) {
        val data = parseData()
        if (data == null) {
            tvStatsResult.text = "Result: enter valid comma-separated numbers"
            return
        }
        tvStatsResult.text = "$label = ${trim(fn(data))}"
    }

    private fun showModeStat() {
        val data = parseData()
        if (data == null) {
            tvStatsResult.text = "Result: enter valid comma-separated numbers"
            return
        }
        val counts = data.groupingBy { it }.eachCount()
        val maxCount = counts.values.maxOrNull() ?: 0
        val modes = counts.filter { it.value == maxCount }.keys
        tvStatsResult.text = if (maxCount <= 1) "Mode = no repeated value"
        else "Mode = ${modes.joinToString(", ") { trim(it) }}"
    }

    private fun median(data: DoubleArray): Double {
        val sorted = data.sorted()
        val mid = sorted.size / 2
        return if (sorted.size % 2 == 0) (sorted[mid - 1] + sorted[mid]) / 2.0 else sorted[mid]
    }

    private fun variance(data: DoubleArray): Double {
        val mean = data.average()
        return data.sumOf { (it - mean).pow(2) } / data.size
    }

    private fun factorial(n: Long): Double {
        var result = 1.0
        for (i in 2..n) result *= i
        return result
    }

    private fun showPermutation() {
        val n = etN.text.toString().toIntOrNull()
        val r = etR.text.toString().toIntOrNull()
        if (n == null || r == null || n < 0 || r < 0 || r > n) {
            tvCombResult.text = "Result: enter valid n ≥ r ≥ 0"
            return
        }
        val result = factorial(n.toLong()) / factorial((n - r).toLong())
        tvCombResult.text = "P($n,$r) = ${trim(result)}"
    }

    private fun showCombination() {
        val n = etN.text.toString().toIntOrNull()
        val r = etR.text.toString().toIntOrNull()
        if (n == null || r == null || n < 0 || r < 0 || r > n) {
            tvCombResult.text = "Result: enter valid n ≥ r ≥ 0"
            return
        }
        val result = factorial(n.toLong()) / (factorial(r.toLong()) * factorial((n - r).toLong()))
        tvCombResult.text = "C($n,$r) = ${trim(result)}"
    }

    private fun trim(d: Double): String {
        return if (d == d.toLong().toDouble()) d.toLong().toString() else String.format("%.4f", d)
    }

    override fun onStart() { super.onStart(); Log.d(TAG, "onStart() called") }
    override fun onResume() { super.onResume(); Log.d(TAG, "onResume() called") }
    override fun onPause() { super.onPause(); Log.d(TAG, "onPause() called") }
    override fun onStop() { super.onStop(); Log.d(TAG, "onStop() called") }
    override fun onDestroyView() { super.onDestroyView(); Log.d(TAG, "onDestroyView() called") }
}
