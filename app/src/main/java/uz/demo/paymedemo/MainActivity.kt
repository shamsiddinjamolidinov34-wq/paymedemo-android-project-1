package uz.demo.paymedemo

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.view.View
import android.widget.*

class MainActivity : Activity() {
    private val blue = Color.rgb(0, 132, 219)
    private val dark = Color.rgb(30, 42, 55)
    private lateinit var root: LinearLayout
    private var balance = 1250000L

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showHome()
    }

    private fun dp(v: Int) = (v * resources.displayMetrics.density).toInt()
    private fun text(s: String, size: Float, color: Int = dark, bold: Boolean = false): TextView =
        TextView(this).apply {
            text = s; textSize = size; setTextColor(color)
            if (bold) setTypeface(null, Typeface.BOLD)
        }
    private fun button(label: String, action: () -> Unit): Button =
        Button(this).apply { text = label; isAllCaps = false; setOnClickListener { action() } }

    private fun setup(title: String) {
        root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.rgb(245, 247, 250))
            setPadding(dp(18), dp(14), dp(18), dp(16))
        }
        val header = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }
        header.addView(text("payme", 27f, blue, true), LinearLayout.LayoutParams(0, -2, 1f))
        header.addView(text("DEMO", 13f, Color.WHITE, true).apply {
            setBackgroundColor(Color.rgb(220, 80, 65)); setPadding(dp(10), dp(5), dp(10), dp(5))
        })
        root.addView(header)
        root.addView(text(title, 21f, dark, true).apply { setPadding(0, dp(18), 0, dp(12)) })
        setContentView(root)
    }

    private fun card(content: View) {
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(16), dp(16), dp(16), dp(16))
            setBackgroundColor(Color.WHITE)
        }
        box.addView(content)
        val lp = LinearLayout.LayoutParams(-1, -2)
        lp.bottomMargin = dp(12)
        root.addView(box, lp)
    }

    private fun showHome() {
        setup("Asosiy")
        val bal = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        bal.addView(text("Umumiy demo balans", 14f, Color.GRAY))
        bal.addView(text(String.format("%,d so'm", balance).replace(',', ' '), 30f, dark, true))
        bal.addView(text("Bu haqiqiy hisob emas", 12f, Color.GRAY))
        card(bal)
        root.addView(text("Xizmatlar", 18f, dark, true).apply { setPadding(0, dp(6), 0, dp(10)) })
        root.addView(button("↗  Pul o'tkazish") { showTransfer() })
        root.addView(button("▣  Kartalar") { showCards() })
        root.addView(button("▤  To'lovlar tarixi") { showHistory() })
        root.addView(button("ℹ  Ilova haqida") { showAbout() })
        root.addView(text("DEMO • Barcha operatsiyalar faqat namoyish uchun", 11f, Color.GRAY)
            .apply { gravity = Gravity.CENTER; setPadding(0, dp(24), 0, 0) })
    }

    private fun showTransfer() {
        setup("Demo pul o'tkazish")
        root.addView(text("Qabul qiluvchi karta raqami", 14f))
        val cardInput = EditText(this).apply { hint = "0000 0000 0000 0000"; inputType = 2 }
        root.addView(cardInput)
        root.addView(text("Summa (so'm)", 14f).apply { setPadding(0, dp(12), 0, 0) })
        val amountInput = EditText(this).apply { hint = "100 000"; inputType = 2 }
        root.addView(amountInput)
        root.addView(text("Demo komissiya: 0 so'm", 14f, Color.rgb(20, 140, 90), true)
            .apply { setPadding(0, dp(12), 0, dp(10)) })
        root.addView(button("Demo o'tkazmani bajarish") {
            val amount = amountInput.text.toString().replace(" ", "").toLongOrNull()
            if (cardInput.text.length < 8 || amount == null || amount <= 0) {
                Toast.makeText(this, "Demo karta va summani kiriting", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "DEMO: haqiqiy pul o'tkazilmadi", Toast.LENGTH_LONG).show()
                showHome()
            }
        })
        root.addView(button("Orqaga") { showHome() })
        root.addView(text("Eslatma: bu sahifa bank yoki Payme tizimiga ulanmagan.", 12f, Color.GRAY))
    }

    private fun showCards() {
        setup("Kartalar")
        val v = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        v.addView(text("UZCARD •••• 1234", 20f, dark, true))
        v.addView(text("Demo karta • haqiqiy karta ulanmagan", 13f, Color.GRAY))
        card(v)
        root.addView(button("Demo karta qo'shish") {
            Toast.makeText(this, "Namoyish uchun karta qo'shildi", Toast.LENGTH_SHORT).show()
        })
        root.addView(button("Orqaga") { showHome() })
    }

    private fun showHistory() {
        setup("Operatsiyalar tarixi")
        card(text("Hozircha demo operatsiyalar yo'q", 16f))
        root.addView(button("Orqaga") { showHome() })
    }

    private fun showAbout() {
        setup("Ilova haqida")
        card(text("PAYME DEMO\n\nBu mustaqil namoyish maketi. Rasmiy Payme ilovasi emas. To'lov, karta va balans ma'lumotlari haqiqiy emas. Ilova hech qanday moliyaviy operatsiyani bajarmaydi.", 16f))
        root.addView(button("Orqaga") { showHome() })
    }
}
