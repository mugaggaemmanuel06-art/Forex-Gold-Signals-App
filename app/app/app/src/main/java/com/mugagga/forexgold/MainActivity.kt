
package com.mugagga.forexgold

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    private val black = Color.rgb(5, 5, 5)
    private val gold = Color.rgb(212, 175, 55)
    private val white = Color.WHITE
    private val grey = Color.rgb(160, 160, 160)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val screen = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 35, 24, 24)
            setBackgroundColor(black)
        }

        fun addText(
            message: String,
            size: Float,
            color: Int
        ) {
            val item = TextView(this).apply {
                text = message
                textSize = size
                setTextColor(color)
                setPadding(0, 12, 0, 12)
            }
            screen.addView(item)
        }

        addText("FOREX GOLD SIGNALS", 24f, gold)
        addText("Your trading dashboard", 15f, grey)

        addText("MARKET WATCH", 18f, white)

        addText("EURUSD", 20f, gold)
        addText("Forex market | Signals coming soon", 14f, grey)

        addText("GBPUSD", 20f, gold)
        addText("Forex market | Signals coming soon", 14f, grey)

        addText("XAUUSD - GOLD", 20f, gold)
        addText("Gold market | Signals coming soon", 14f, grey)

        addText("TRADING SIGNALS", 18f, white)
        addText("No active signals yet.", 15f, grey)

        addText("Risk management comes first.", 13f, gold)

        setContentView(screen)
    }
}
