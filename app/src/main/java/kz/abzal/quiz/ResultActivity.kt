package kz.abzal.quiz

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

class ResultActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val score = intent.getIntExtra("score", 0)
        val total = intent.getIntExtra("total", QuizActivity.QUESTIONS_PER_GAME)
        val record = intent.getBooleanExtra("record", false)
        val percent = score * 100 / total

        findViewById<TextView>(R.id.tvResult).text = "$score / $total"
        findViewById<TextView>(R.id.tvEmoji).text = when {
            percent >= 90 -> "🏆"
            percent >= 60 -> "👏"
            else -> "📚"
        }
        findViewById<TextView>(R.id.tvComment).text = when {
            percent >= 90 -> "Керемет! Сен нағыз білгірсің!"
            percent >= 60 -> "Жақсы нәтиже! Тағы аздап дайындал."
            else -> "Ештеңе етпейді, қайта көріп көр!"
        } + if (record) "\n🎉 Жаңа рекорд!" else ""
        findViewById<TextView>(R.id.tvBestResult).text = "Ең жақсы нәтиже: ${Storage.best(this)} / $total"

        findViewById<Button>(R.id.btnAgain).setOnClickListener {
            startActivity(Intent(this, QuizActivity::class.java))
            finish()
        }
        findViewById<Button>(R.id.btnHome).setOnClickListener { finish() }
    }
}
