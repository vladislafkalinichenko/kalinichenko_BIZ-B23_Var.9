package com.example.kalinichenko_biz_b23_var9

import java.util.Random

class DataProcessor(private val rnd: Random = Random()) {

    fun generateList(size: Int): List<Int> {
        return List(size) { randBetween(-1, 2) }
    }

    fun indicesOfZero(list: List<Int>): IntArray {
        val out = ArrayList<Int>()
        list.forEachIndexed { idx, v ->
            if (v == 0) out.add(idx)
        }
        val res = IntArray(out.size)
        for (i in out.indices) res[i] = out[i]
        return res
    }

    private fun randBetween(min: Int, max: Int): Int {
        val range = max - min + 1
        return rnd.nextInt(range) + min
    }
}