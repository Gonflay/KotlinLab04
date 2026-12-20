package kg.iuca.lab04

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import android.widget.AdapterView
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private val taskNames = listOf(
        "Task 1 — первый, последний, размер",
        "Task 2 — список покупок",
        "Task 3 — звёздочки (repeat)",
        "Task 4 — обратный отсчёт (while)",
        "Task 5 — сумма двумя способами",
        "Task 6 — диапазоны (ranges)",
        "Task 7 — подросток или нет",
        "Task 8 — меню (do-while)",
        "Task 9 — сумма чисел (split)",
        "Challenge — имена через запятую"
    )

    private val hints = listOf(
        "Ввод не нужен",
        "Введите товар, например: eggs",
        "Введите n, например: 5",
        "Введите n, например: 5",
        "Ввод не нужен",
        "Ввод не нужен",
        "Введите возраст, например: 15",
        "Выборы через пробел, например: 1 3 1 2",
        "Числа через пробел, например: 3 5 10",
        "Имена через запятую, например: Ivan, Anna, Petr"
    )

    private lateinit var spinner: Spinner
    private lateinit var input: EditText
    private lateinit var output: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        supportActionBar?.title = "Lab 04 — Демидов Иван"

        val root = findViewById<View>(R.id.root)
        ViewCompat.setOnApplyWindowInsetsListener(root) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(bars.left, 0, bars.right, bars.bottom)
            insets
        }

        spinner = findViewById(R.id.taskSpinner)
        input = findViewById(R.id.inputField)
        output = findViewById(R.id.outputText)
        val runButton = findViewById<Button>(R.id.runButton)

        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, taskNames)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter

        spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                input.hint = hints[position]
                input.setText("")
                input.isEnabled = hints[position] != "Ввод не нужен"
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        runButton.setOnClickListener {
            val text = input.text.toString()
            output.text = when (spinner.selectedItemPosition) {
                0 -> task1()
                1 -> task2(text)
                2 -> task3(text)
                3 -> task4(text)
                4 -> task5()
                5 -> task6()
                6 -> task7(text)
                7 -> task8(text)
                8 -> task9(text)
                else -> challenge(text)
            }
        }
    }

    // Task 1: первый, последний элемент и размер списка
    private fun task1(): String {
        val nums = listOf(4, 8, 15, 16, 23)
        return "nums = $nums\n" +
                "first = ${nums[0]}\n" +
                "last = ${nums[nums.size - 1]}\n" +
                "size = ${nums.size}"
    }

    // Task 2: изменяемый список
    private fun task2(text: String): String {
        val newItem = text.trim()
        if (newItem.isEmpty()) return "Введите товар"
        val items = mutableListOf("milk", "bread")
        items.add(newItem)
        items[0] = "oat milk"
        return "$items\nsize = ${items.size}"
    }

    // Task 3: repeat
    private fun task3(text: String): String {
        val n = text.trim().toIntOrNull() ?: return "Введите целое число"
        val sb = StringBuilder()
        repeat(n) { sb.append("*") }
        return sb.toString()
    }

    // Task 4: while
    private fun task4(text: String): String {
        var n = text.trim().toIntOrNull() ?: return "Введите целое число"
        val sb = StringBuilder()
        while (n > 0) {
            sb.appendLine(n)
            n--
        }
        sb.append("Go!")
        return sb.toString()
    }

    // Task 5: сумма двумя видами цикла for
    private fun task5(): String {
        val xs = listOf(2, 1, 7, 4)

        var sumA = 0
        for (x in xs) {
            sumA += x
        }

        var sumB = 0
        for (i in 0 until xs.size) {
            sumB += xs[i]
        }

        return "xs = $xs\nSum A = $sumA\nSum B = $sumB"
    }

    // Task 6: диапазоны
    private fun task6(): String {
        val sb = StringBuilder()

        for (i in 1..5) sb.append("$i ")
        sb.appendLine()

        for (i in 5 downTo 1) sb.append("$i ")
        sb.appendLine()

        for (i in 0 until 3) sb.append("$i ")
        sb.appendLine()

        for (i in 1..9 step 2) sb.append("$i ")

        return sb.toString()
    }

    // Task 7: возраст в диапазоне 13..19
    private fun task7(text: String): String {
        val age = text.trim().toIntOrNull() ?: return "Введите целое число"
        return if (age in 13..19) "Teen" else "Not a teen"
    }

    // Task 8: меню с do-while (выборы вводятся через пробел)
    private fun task8(text: String): String {
        val choices = text.trim().split(" ").filter { it.isNotEmpty() }
        if (choices.isEmpty()) return "Введите выборы через пробел, например: 1 3 1 2"

        val sb = StringBuilder()
        var index = 0
        var choice = ""

        do {
            sb.appendLine("1) Hello  2) Quit")
            if (index >= choices.size) {
                sb.append("(ввод закончился)")
                break
            }
            choice = choices[index]
            index++
            sb.appendLine("> $choice")

            when (choice) {
                "1" -> sb.appendLine("Hello!")
                "2" -> sb.append("Bye!")
                else -> sb.appendLine("Unknown")
            }
        } while (choice != "2")

        return sb.toString()
    }

    // Task 9: split и сумма
    private fun task9(text: String): String {
        val parts = text.trim().split(" ")
        var sum = 0
        for (p in parts) {
            if (p.isNotEmpty()) {
                val number = p.toIntOrNull() ?: return "\"$p\" — не число"
                sum += number
            }
        }
        return "Sum = $sum"
    }

    // Challenge: имена через запятую с индексами
    private fun challenge(text: String): String {
        if (text.isBlank()) return "Введите имена через запятую"
        val names = text.split(",")
        val sb = StringBuilder()
        for (i in names.indices) {
            sb.appendLine("$i: ${names[i].trim()}")
        }
        return sb.toString().trimEnd()
    }
}