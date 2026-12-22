
package com.rpc0502.orionai

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    private val cyan = Color.rgb(0, 235, 255)
    private val green = Color.rgb(0, 255, 130)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = Color.BLACK
        window.navigationBarColor = Color.BLACK

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(24, 30, 24, 30)
            setBackgroundColor(Color.rgb(3, 7, 15))
        }

        val title = TextView(this).apply {
            text = "ORION AI"
            textSize = 32f
            setTextColor(cyan)
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "PERSONAL INTELLIGENCE SYSTEM"
            textSize = 11f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }

        val core = TextView(this).apply {
            text = "\n\n✦\n\n   ◉   \n\n✦\n\n"
            textSize = 35f
            setTextColor(cyan)
            gravity = Gravity.CENTER
            background = panel()
        }

        val status = TextView(this).apply {
            text = "● SYSTEM READY"
            textSize = 15f
            setTextColor(green)
            gravity = Gravity.CENTER
        }

        val voice = Button(this).apply {
            text = "ACTIVAR ORION"
            setTextColor(Color.BLACK)
            setBackgroundColor(cyan)
            setOnClickListener {
                status.text = "● VOICE MODULE PENDING"
                status.setTextColor(cyan)
            }
        }

        val memory = TextView(this).apply {
            text = "\nMEMORY CORE\nMemoria local: PREPARADA"
            textSize = 15f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            background = panel()
        }

        val system = TextView(this).apply {
            text = "\nANDROID SYSTEM\nDispositivo: REDMI A5\nMotor local: ORION CORE"
            textSize = 14f
            setTextColor(cyan)
            gravity = Gravity.CENTER
        }

        root.addView(title)
        root.addView(subtitle)
        root.addView(core, LinearLayout.LayoutParams(
            -1, 270
        ).apply { setMargins(0, 35, 0, 20) })

        root.addView(status)
        root.addView(voice, LinearLayout.LayoutParams(
            -1, 60
        ).apply { setMargins(0, 25, 0, 25) })

        root.addView(memory, LinearLayout.LayoutParams(
            -1, 110
        ))

        root.addView(system)

        setContentView(root)
    }

    private fun panel(): GradientDrawable {
        return GradientDrawable().apply {
            setColor(Color.rgb(8, 18, 30))
            setStroke(2, cyan)
            cornerRadius = 22f
        }
    }
}

