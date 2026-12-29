package com.hryaki.skinchanger

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.view.View
import android.widget.*

class MainActivity : Activity() {
    data class Skin(val weapon: String, val name: String, val collection: String, val rarity: String, val image: Int, val description: String)
    private val skins by lazy { listOf(
        Skin("M9 Bayonet", "Dragon Glass", "Origin", "ARCANE", R.drawable.m9_dragon_glass,
            "Светло-голубой кристаллический клинок с тёмной рукоятью и бирюзовыми металлическими деталями."),
        Skin("AKR", "Treasure Hunter", "Origin", "ARCANE", R.drawable.akr_treasure_hunter,
            "Коричнево-золотистое оформление с орнаментами и бирюзовыми акцентами.")
    ) }
    private lateinit var cards: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(20, 28, 20, 24)
            setBackgroundColor(Color.rgb(13, 14, 22))
        }
        page.addView(TextView(this).apply {
            text = "ХРЯКИ  /  SKIN CHANGER"
            textSize = 23f; setTextColor(Color.WHITE); typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
        })
        page.addView(TextView(this).apply {
            text = "STANDOFF 2  •  ORIGIN COLLECTION"
            textSize = 11f; setTextColor(Color.rgb(185,145,255))
            gravity = Gravity.CENTER; setPadding(0,8,0,22)
        })
        cards = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        page.addView(cards)
        page.addView(TextView(this).apply {
            text = "Это отдельный визуальный каталог. Выбор скина меняет только карточку в приложении и не влияет на игровой клиент или реальный инвентарь."
            textSize = 12f; setTextColor(Color.LTGRAY); setPadding(0,22,0,0)
        })
        setContentView(ScrollView(this).apply { addView(page) })
        renderCards()
    }

    private fun renderCards() {
        cards.removeAllViews()
        skins.forEach { skin ->
            val card = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(12,12,12,14)
                setBackgroundColor(Color.rgb(31,28,45))
            }
            card.addView(ImageView(this).apply {
                setImageResource(skin.image)
                scaleType = ImageView.ScaleType.FIT_CENTER
                adjustViewBounds = true
                contentDescription = "${skin.weapon} ${skin.name}"
            }, LinearLayout.LayoutParams(-1, 190))
            card.addView(TextView(this).apply {
                text = "${skin.weapon}  •  ${skin.name}"
                textSize = 19f; typeface = Typeface.DEFAULT_BOLD
                setTextColor(Color.WHITE); setPadding(4,12,4,4)
            })
            card.addView(TextView(this).apply {
                text = "${skin.rarity}  |  ${skin.collection} COLLECTION"
                textSize = 11f; setTextColor(Color.rgb(190,150,255)); setPadding(4,2,4,8)
            })
            card.addView(TextView(this).apply {
                text = skin.description
                textSize = 13f; setTextColor(Color.LTGRAY); setPadding(4,0,4,10)
            })
            val button = Button(this).apply {
                text = "Выбранный скин"
                isAllCaps = false
                setTextColor(Color.WHITE)
                setBackgroundColor(Color.rgb(112,63,190))
            }
            card.addView(button)
            val lp = LinearLayout.LayoutParams(-1,-2)
            lp.bottomMargin = 18
            cards.addView(card,lp)
        }
    }
}
