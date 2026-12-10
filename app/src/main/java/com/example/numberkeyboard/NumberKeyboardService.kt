package com.example.numberkeyboard

import android.content.Context
import android.content.SharedPreferences
import android.inputmethodservice.InputMethodService
import android.view.View
import android.view.inputmethod.EditorInfo
import android.view.inputmethod.InputMethodManager
import android.widget.Button
import android.widget.TextView

class NumberKeyboardService : InputMethodService() {

    companion object {
        private const val PREFS_NAME = "number_keyboard_prefs"
        private const val KEY_COUNTER = "current_counter"
        private const val START_VALUE = 100000
        private const val END_VALUE = 999999
    }

    private lateinit var prefs: SharedPreferences
    private var current: Int = START_VALUE
    private lateinit var counterDisplay: TextView

    override fun onCreate() {
        super.onCreate()
        prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE)
        current = prefs.getInt(KEY_COUNTER, START_VALUE)
    }

    override fun onCreateInputView(): View {
        val view = layoutInflater.inflate(R.layout.keyboard_view, null)
        counterDisplay = view.findViewById(R.id.counterDisplay)
        updateDisplay()

        // Digit keys just type themselves
        val digitIds = mapOf(
            R.id.btn0 to "0", R.id.btn1 to "1", R.id.btn2 to "2",
            R.id.btn3 to "3", R.id.btn4 to "4", R.id.btn5 to "5",
            R.id.btn6 to "6", R.id.btn7 to "7", R.id.btn8 to "8",
            R.id.btn9 to "9"
        )
        digitIds.forEach { (id, digit) ->
            view.findViewById<Button>(id).setOnClickListener {
                currentInputConnection?.commitText(digit, 1)
            }
        }

        view.findViewById<Button>(R.id.btnBackspace).setOnClickListener {
            currentInputConnection?.deleteSurroundingText(1, 0)
        }

        view.findViewById<Button>(R.id.btnSwitch).setOnClickListener {
            // Lets the user switch to another installed keyboard
            val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
            imm.showInputMethodPicker()
        }

        // The key feature: types the current counter value, then advances it
        view.findViewById<Button>(R.id.btnInsertNext).setOnClickListener {
            currentInputConnection?.commitText(current.toString(), 1)
            advanceCounter()
        }

        return view
    }

    private fun advanceCounter() {
        current = if (current >= END_VALUE) START_VALUE else current + 1
        prefs.edit().putInt(KEY_COUNTER, current).apply()
        updateDisplay()
    }

    private fun updateDisplay() {
        if (::counterDisplay.isInitialized) {
            counterDisplay.text = current.toString()
        }
    }

    override fun onStartInputView(info: EditorInfo?, restarting: Boolean) {
        super.onStartInputView(info, restarting)
        updateDisplay()
    }
}
