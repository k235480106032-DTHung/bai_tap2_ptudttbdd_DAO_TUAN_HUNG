package com.hungdt.polydice

import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.content.Intent
import android.content.res.ColorStateList
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.view.animation.AccelerateDecelerateInterpolator
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.button.MaterialButton
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    private lateinit var polyDiceView: PolyDiceView
    private lateinit var tvSpecialMessage: TextView
    private lateinit var btnRoll: MaterialButton
    private lateinit var tvHistory: TextView
    private lateinit var btnClearHistory: MaterialButton

    private lateinit var diceButtons: Map<DiceType, MaterialButton>
    private lateinit var colorDotViews: List<View>

    private val paletteColors by lazy {
        listOf(
            ContextCompat.getColor(this, R.color.dice_red),
            ContextCompat.getColor(this, R.color.dice_blue),
            ContextCompat.getColor(this, R.color.dice_green),
            ContextCompat.getColor(this, R.color.dice_orange),
            ContextCompat.getColor(this, R.color.dice_purple),
            ContextCompat.getColor(this, R.color.dice_dark_gray)
        )
    }

    private val diceColorMap: MutableMap<DiceType, Int> = mutableMapOf()

    private var selectedDiceType: DiceType = DiceType.D6
    private var currentValue: Int = 6
    private var specialMessageMode: Int = MSG_NONE

    private val rollHistory = mutableListOf<String>()
    private var isRolling = false

    private val handler = Handler(Looper.getMainLooper())
    private var activeAnimatorSet: AnimatorSet? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initToolbar()
        initViews()
        initDefaultColors()
        restoreState(savedInstanceState)
        setupListeners()

        updateDiceButtonsUI()
        updateColorDotsUI()
        refreshDiceView()
        updateSpecialMessageUI()
        updateHistoryUI()
    }

    private fun initToolbar() {
        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
    }

    private fun initViews() {
        polyDiceView = findViewById(R.id.polyDiceView)
        tvSpecialMessage = findViewById(R.id.tvSpecialMessage)
        btnRoll = findViewById(R.id.btnRoll)
        tvHistory = findViewById(R.id.tvHistory)
        btnClearHistory = findViewById(R.id.btnClearHistory)

        diceButtons = mapOf(
            DiceType.D4 to findViewById(R.id.btnD4),
            DiceType.D6 to findViewById(R.id.btnD6),
            DiceType.D8 to findViewById(R.id.btnD8),
            DiceType.D10 to findViewById(R.id.btnD10),
            DiceType.D12 to findViewById(R.id.btnD12),
            DiceType.D20 to findViewById(R.id.btnD20)
        )

        colorDotViews = listOf(
            findViewById(R.id.colorDotRed),
            findViewById(R.id.colorDotBlue),
            findViewById(R.id.colorDotGreen),
            findViewById(R.id.colorDotOrange),
            findViewById(R.id.colorDotPurple),
            findViewById(R.id.colorDotDarkGray)
        )
    }

    private fun initDefaultColors() {
        diceColorMap[DiceType.D4] = paletteColors[0]
        diceColorMap[DiceType.D6] = paletteColors[1]
        diceColorMap[DiceType.D8] = paletteColors[2]
        diceColorMap[DiceType.D10] = paletteColors[3]
        diceColorMap[DiceType.D12] = paletteColors[4]
        diceColorMap[DiceType.D20] = paletteColors[5]
    }

    private fun restoreState(savedInstanceState: Bundle?) {
        if (savedInstanceState == null) return

        val savedDiceName = savedInstanceState.getString(KEY_SELECTED_DICE)
        if (savedDiceName != null) {
            selectedDiceType = DiceType.valueOf(savedDiceName)
        }
        currentValue = savedInstanceState.getInt(KEY_CURRENT_VALUE, selectedDiceType.sides)
        specialMessageMode = savedInstanceState.getInt(KEY_SPECIAL_MSG_MODE, MSG_NONE)

        val savedColors = savedInstanceState.getIntArray(KEY_DICE_COLORS)
        if (savedColors != null && savedColors.size == DiceType.entries.size) {
            DiceType.entries.forEachIndexed { index, type ->
                diceColorMap[type] = savedColors[index]
            }
        }

        val savedHistory = savedInstanceState.getStringArrayList(KEY_HISTORY)
        if (savedHistory != null) {
            rollHistory.clear()
            rollHistory.addAll(savedHistory)
        }
    }

    private fun setupListeners() {
        diceButtons.forEach { (type, button) ->
            button.setOnClickListener {
                if (isRolling || selectedDiceType == type) return@setOnClickListener
                selectedDiceType = type
                currentValue = type.sides
                specialMessageMode = MSG_NONE

                updateDiceButtonsUI()
                updateColorDotsUI()
                refreshDiceView()
                updateSpecialMessageUI()
            }
        }

        colorDotViews.forEachIndexed { index, dotView ->
            dotView.setOnClickListener {
                val chosenColor = paletteColors[index]
                diceColorMap[selectedDiceType] = chosenColor
                updateColorDotsUI()
                refreshDiceView()
            }
        }

        btnRoll.setOnClickListener {
            rollCurrentDice()
        }

        polyDiceView.setOnClickListener {
            rollCurrentDice()
        }

        btnClearHistory.setOnClickListener {
            rollHistory.clear()
            updateHistoryUI()
        }
    }

    private fun rollCurrentDice() {
        if (isRolling) return

        isRolling = true
        btnRoll.isEnabled = false
        specialMessageMode = MSG_NONE
        updateSpecialMessageUI()

        val dice = selectedDiceType
        val finalResult = Random.nextInt(1, dice.sides + 1)

        val rotateAnim = ObjectAnimator.ofFloat(
            polyDiceView, View.ROTATION, 0f, -18f, 18f, -12f, 12f, 0f
        )
        val scaleXAnim = ObjectAnimator.ofFloat(
            polyDiceView, View.SCALE_X, 1f, 1.14f, 0.92f, 1.06f, 1f
        )
        val scaleYAnim = ObjectAnimator.ofFloat(
            polyDiceView, View.SCALE_Y, 1f, 1.14f, 0.92f, 1.06f, 1f
        )

        activeAnimatorSet = AnimatorSet().apply {
            playTogether(rotateAnim, scaleXAnim, scaleYAnim)
            duration = ROLL_DURATION_MS
            interpolator = AccelerateDecelerateInterpolator()
            start()
        }

        val tickInterval = 55L
        val tickCount = (ROLL_DURATION_MS / tickInterval).toInt()

        for (i in 0 until tickCount) {
            handler.postDelayed({
                val tempValue = Random.nextInt(1, dice.sides + 1)
                polyDiceView.setDiceValue(tempValue)
            }, i * tickInterval)
        }

        handler.postDelayed({
            currentValue = finalResult
            polyDiceView.setDiceValue(finalResult)

            specialMessageMode = when (finalResult) {
                dice.sides -> MSG_MAX
                1 -> MSG_MIN
                else -> MSG_NONE
            }
            updateSpecialMessageUI()

            addHistoryEntry(dice, finalResult)

            isRolling = false
            btnRoll.isEnabled = true
        }, ROLL_DURATION_MS)
    }

    private fun addHistoryEntry(dice: DiceType, result: Int) {
        val entry = "${dice.label}: $result"
        rollHistory.add(0, entry)
        if (rollHistory.size > MAX_HISTORY_SIZE) {
            rollHistory.removeAt(rollHistory.lastIndex)
        }
        updateHistoryUI()
    }

    private fun refreshDiceView() {
        val color = diceColorMap[selectedDiceType] ?: paletteColors[1]
        polyDiceView.updateDice(selectedDiceType, color, currentValue)
    }

    private fun updateDiceButtonsUI() {
        val selectedBg = ContextCompat.getColor(this, R.color.md_theme_primary)
        val selectedText = ContextCompat.getColor(this, R.color.md_theme_onPrimary)
        val unselectedBg = ContextCompat.getColor(this, R.color.md_theme_surfaceVariant)
        val unselectedText = ContextCompat.getColor(this, R.color.md_theme_onSurfaceVariant)
        val strokeColor = ContextCompat.getColor(this, R.color.md_theme_outline)

        diceButtons.forEach { (type, button) ->
            val isSelected = type == selectedDiceType
            if (isSelected) {
                button.backgroundTintList = ColorStateList.valueOf(selectedBg)
                button.setTextColor(selectedText)
                button.strokeWidth = 0
            } else {
                button.backgroundTintList = ColorStateList.valueOf(unselectedBg)
                button.setTextColor(unselectedText)
                button.strokeColor = ColorStateList.valueOf(strokeColor)
                button.strokeWidth = resources.getDimensionPixelSize(R.dimen.dice_btn_stroke)
            }
        }
    }

    private fun updateColorDotsUI() {
        val activeColor = diceColorMap[selectedDiceType] ?: paletteColors[1]
        val ringColor = ContextCompat.getColor(this, R.color.color_dot_selected_ring)
        val strokeWidthPx = resources.getDimensionPixelSize(R.dimen.color_dot_stroke)

        colorDotViews.forEachIndexed { index, dotView ->
            val dotColor = paletteColors[index]
            val isSelected = dotColor == activeColor

            val drawable = GradientDrawable().apply {
                shape = GradientDrawable.OVAL
                setColor(dotColor)
                if (isSelected) {
                    setStroke(strokeWidthPx, ringColor)
                } else {
                    setStroke(strokeWidthPx / 2, Color.argb(40, 0, 0, 0))
                }
            }
            dotView.background = drawable
            dotView.scaleX = if (isSelected) 1.18f else 1.0f
            dotView.scaleY = if (isSelected) 1.18f else 1.0f
        }
    }

    private fun updateSpecialMessageUI() {
        when (specialMessageMode) {
            MSG_MAX -> {
                tvSpecialMessage.text = getString(R.string.msg_roll_max)
                tvSpecialMessage.setTextColor(ContextCompat.getColor(this, R.color.result_max_green))
                tvSpecialMessage.visibility = View.VISIBLE
            }
            MSG_MIN -> {
                tvSpecialMessage.text = getString(R.string.msg_roll_min)
                tvSpecialMessage.setTextColor(ContextCompat.getColor(this, R.color.result_min_red))
                tvSpecialMessage.visibility = View.VISIBLE
            }
            else -> {
                tvSpecialMessage.visibility = View.INVISIBLE
            }
        }
    }

    private fun updateHistoryUI() {
        if (rollHistory.isEmpty()) {
            tvHistory.text = getString(R.string.history_empty)
            btnClearHistory.isEnabled = false
            btnClearHistory.alpha = 0.5f
        } else {
            tvHistory.text = rollHistory.joinToString("   •   ")
            btnClearHistory.isEnabled = true
            btnClearHistory.alpha = 1.0f
        }
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_about -> {
                startActivity(Intent(this, AboutActivity::class.java))
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString(KEY_SELECTED_DICE, selectedDiceType.name)
        outState.putInt(KEY_CURRENT_VALUE, currentValue)
        outState.putInt(KEY_SPECIAL_MSG_MODE, specialMessageMode)

        val colorArray = IntArray(DiceType.entries.size) { index ->
            val type = DiceType.entries[index]
            diceColorMap[type] ?: paletteColors[1]
        }
        outState.putIntArray(KEY_DICE_COLORS, colorArray)
        outState.putStringArrayList(KEY_HISTORY, ArrayList(rollHistory))
    }

    override fun onDestroy() {
        super.onDestroy()
        handler.removeCallbacksAndMessages(null)
        activeAnimatorSet?.cancel()
    }

    companion object {
        private const val ROLL_DURATION_MS = 360L
        private const val MAX_HISTORY_SIZE = 5

        private const val MSG_NONE = 0
        private const val MSG_MIN = 1
        private const val MSG_MAX = 2

        private const val KEY_SELECTED_DICE = "key_selected_dice"
        private const val KEY_CURRENT_VALUE = "key_current_value"
        private const val KEY_SPECIAL_MSG_MODE = "key_special_msg_mode"
        private const val KEY_DICE_COLORS = "key_dice_colors"
        private const val KEY_HISTORY = "key_history"
    }
}
