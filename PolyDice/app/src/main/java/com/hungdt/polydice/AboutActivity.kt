package com.hungdt.polydice

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.button.MaterialButton

class AboutActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_about)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbarAbout)
        toolbar.setNavigationOnClickListener {
            finish()
        }

        val aboutDicePreview = findViewById<PolyDiceView>(R.id.aboutDicePreview)
        aboutDicePreview.updateDice(
            type = DiceType.D20,
            color = ContextCompat.getColor(this, R.color.md_theme_primary),
            value = 20
        )

        val btnBack = findViewById<MaterialButton>(R.id.btnBack)
        btnBack.setOnClickListener {
            finish()
        }
    }
}
