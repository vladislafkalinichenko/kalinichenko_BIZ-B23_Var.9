package com.example.kalinichenko_biz_b23_var9

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.ComponentActivity
class MainActivity : ComponentActivity() {
    private lateinit var sizeInput: EditText
    private lateinit var runButton: Button
    private lateinit var resultView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        sizeInput = findViewById(R.id.editTextSize)
        runButton = findViewById(R.id.buttonRun)
        resultView = findViewById(R.id.textViewResult)

        runButton.setOnClickListener {
            val raw = sizeInput.text.toString().trim()
            val n = try {
                raw.toInt().coerceAtLeast(1)
            } catch (e: Exception) {
                10
            }

            val processor = DataProcessor()
            val numbers = processor.generateList(n)
            val zeroIdx = processor.indicesOfZero(numbers)

            val arrStr = numbers.joinToString(prefix = "[", postfix = "]")
            val out = StringBuilder()
            out.append("Сгенерирован массив: ").append(arrStr).append("\n\n")
            if (zeroIdx.isEmpty()) {
                out.append("Нулевые элементы не найдены")
            } else {
                out.append("Массив индексов нулевых элементов: ")
                out.append(zeroIdx.joinToString(prefix = "[", postfix = "]"))
            }

            resultView.text = out.toString()
        }
    }
}