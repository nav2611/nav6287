package com.example.numberkeyboard

import android.content.Context
import android.content.SharedPreferences
import android.inputmethodservice.InputMethodService
import android.os.Handler
import android.os.Looper
import android.view.KeyEvent
import android.view.View
import android.view.inputmethod.EditorInfo
import android.view.inputmethod.InputConnection
import android.view.inputmethod.InputMethodManager
import android.widget.Button
import android.widget.TextView

class NumberKeyboardService : InputMethodService() {

    companion object {
        private const val PREFS_NAME = "number_keyboard_prefs"
        private const val KEY_COUNTER = "current_counter"
        private const val KEY_SPEED_INDEX = "speed_index"
        private const val START_VALUE = 100000
        private const val END_VALUE = 999999
        private val SPEED_LEVELS_MS = longArrayOf(2000L, 1000L, 500L, 250L, 100L)
        private val SPEED_LABELS = arrayOf("0.5x", "1x", "2x", "4x", "10x")

        // Lets the floating overlay button reach this running keyboard instance
        var instance: NumberKeyboardService? = null
    }

    private lateinit var prefs: SharedPreferences
    private var current: Int = START_VALUE
    private var lastTypedLength: Int = 0
    private var speedIndex: Int = 1
    private var autoRunning = false

    private lateinit var counterDisplay: TextView
    private lateinit var speedButton: Button
    private lateinit var autoButton: Button

    private val handler = Handler(Looper.getMainLooper())
    private val autoRunnable = object : Runnable {
        override fun run() {
            performTypeAndAdvance()
            if (autoRunning) {
                handler.postDelayed(this, SPEED_LEVELS_MS[speedIndex])
            }
        }
    }

    override fun onCreate() {
        super.onCreate()
        instance = this
        prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE)
        current = prefs.getInt(KEY_COUNTER, START_VALUE)
        speedIndex = prefs.getInt(KEY_SPEED_INDEX, 1)
    }

    override fun onDestroy() {
        super.onDestroy()
        stopAuto()
        if (instance === this) instance = null
    }

    override fun onCreateInputView(): View {
        val view = layoutInflater.inflate(R.layout.keyboard_view, null)
        counterDisplay = view.findViewById(R.id.counterDisplay)
        speedButton = view.findViewById(R.id.btnSpeed)
        autoButton = view.findViewById(R.id.btnAuto)
        updateDisplay()
        updateSpeedLabel()
        updateAutoLabel()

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
            val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
            imm.showInputMethodPicker()
        }

        // One manual tap: erase the previous number, type the next one, press Enter
        view.findViewById<Button>(R.id.btnType).setOnClickListener {
            performTypeAndAdvance()
        }

        speedButton.setOnClickListener {
            speedIndex = (speedIndex + 1) % SPEED_LEVELS_MS.size
            prefs.edit().putInt(KEY_SPEED_INDEX, speedIndex).apply()
            updateSpeedLabel()
            if (autoRunning) {
                handler.removeCallbacks(autoRunnable)
                handler.postDelayed(autoRunnable, SPEED_LEVELS_MS[speedIndex])
            }
        }

        autoButton.setOnClickListener {
            if (autoRunning) stopAuto() else startAuto()
        }

        return view
    }

    override fun onStartInput(attribute: EditorInfo?, restarting: Boolean) {
        super.onStartInput(attribute, restarting)
        // New field: forget what we previously typed so we don't erase someone else's text
        lastTypedLength = 0
    }

    override fun onStartInputView(info: EditorInfo?, restarting: Boolean) {
        super.onStartInputView(info, restarting)
        updateDisplay()
        updateSpeedLabel()
        updateAutoLabel()
    }

    override fun onFinishInputView(finishingInput: Boolean) {
        super.onFinishInputView(finishingInput)
        stopAuto()
    }

    private fun startAuto() {
        autoRunning = true
        updateAutoLabel()
        handler.post(autoRunnable)
    }

    private fun stopAuto() {
        autoRunning = false
        handler.removeCallbacks(autoRunnable)
        if (::autoButton.isInitialized) updateAutoLabel()
    }

    /** Called by the keyboard's own "Type" button, and by the floating overlay button.
     *  Returns false if there's no text field currently connected. */
    fun performTypeAndAdvance(): Boolean {
        val ic = currentInputConnection ?: return false
        typeAndAdvance(ic)
        return true
    }

    private fun typeAndAdvance(ic: InputConnection) {
        // Erase the previously typed number (+1 for a possible newline some apps add on Enter)
        if (lastTypedLength > 0) {
            ic.deleteSurroundingText(lastTypedLength + 1, 0)
        }

        val text = current.toString()
        ic.commitText(text, 1)
        lastTypedLength = text.length

        // Press Enter — sends/submits in chat & form fields; adds a newline in plain multiline fields
        ic.sendKeyEvent(KeyEvent(KeyEvent.ACTION_DOWN, KeyEvent.KEYCODE_ENTER))
        ic.sendKeyEvent(KeyEvent(KeyEvent.ACTION_UP, KeyEvent.KEYCODE_ENTER))

        current = if (current >= END_VALUE) START_VALUE else current + 1
        prefs.edit().putInt(KEY_COUNTER, current).apply()
        updateDisplay()
    }

    private fun updateDisplay() {
        if (::counterDisplay.isInitialized) counterDisplay.text = current.toString()
    }

    private fun updateSpeedLabel() {
        if (::speedButton.isInitialized) speedButton.text = "Speed: ${SPEED_LABELS[speedIndex]}"
    }

    private fun updateAutoLabel() {
        if (::autoButton.isInitialized) autoButton.text = if (autoRunning) "Auto ⏸" else "Auto ▶"
    }
}
