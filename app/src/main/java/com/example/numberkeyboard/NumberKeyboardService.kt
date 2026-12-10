package com.example.numberkeyboard

import android.inputmethodservice.InputMethodService
import android.view.View
import android.view.inputmethod.EditorInfo
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class NumberKeyboardService : InputMethodService() {

    companion object {
        var instance: NumberKeyboardService? = null
            private set
    }

    private var counter = 100000
    private var keyboardView: LinearLayout? = null
    private var counterDisplay: TextView? = null

    override fun onCreate() {
        super.onCreate()
        instance = this
    }

    override fun onCreateInputView(): View {
        val view = layoutInflater.inflate(R.layout.keyboard_view, null) as LinearLayout
        keyboardView = view
        counterDisplay = view.findViewById(R.id.counterDisplay)

        view.findViewById<Button>(R.id.btnInsertNext).setOnClickListener {
            performTypeAndAdvance()
        }

        val digitIds = listOf(
            R.id.btn1, R.id.btn2, R.id.btn3,
            R.id.btn4, R.id.btn5, R.id.btn6,
            R.id.btn7, R.id.btn8, R.id.btn9,
            R.id.btn0
        )

        for (id in digitIds) {
            val button = view.findViewById<Button>(id)
            button.setOnClickListener {
                currentInputConnection?.commitText(button.text, 1)
            }
        }

        view.findViewById<Button>(R.id.btnBackspace).setOnClickListener {
            currentInputConnection?.deleteSurroundingText(1, 0)
        }

        view.findViewById<Button>(R.id.btnSwitch).setOnClickListener {
            switchToNextInputMethod(false)
        }

        updateCounterDisplay()
        return view
    }

    override fun onStartInput(attribute: EditorInfo?, restarting: Boolean) {
        super.onStartInput(attribute, restarting)
        updateCounterDisplay()
    }

    override fun onDestroy() {
        if (instance === this) instance = null
        keyboardView = null
        super.onDestroy()
    }

    fun performTypeAndAdvance(): Boolean {
        val connection = currentInputConnection ?: return false
        connection.commitText(counter.toString(), 1)
        counter++
        updateCounterDisplay()
        return true
    }

    private fun updateCounterDisplay() {
        counterDisplay?.text = counter.toString()
    }
}
