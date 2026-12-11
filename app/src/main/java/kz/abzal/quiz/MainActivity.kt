package kz.abzal.quiz

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private lateinit var tvBest: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        tvBest = findViewById(R.id.tvBest)

        findViewById<Button>(R.id.btnStart).setOnClickListener {
            startActivity(Intent(this, QuizActivity::class.java))
        }
        findViewById<Button>(R.id.btnAbout).setOnClickListener {
            startActivity(Intent(this, AboutActivity::class.java))
        }
        findViewById<Button>(R.id.btnReset).setOnClickListener {
            Storage.reset(this)
            updateBest()
            Toast.makeText(this, "Рекорд өшірілді", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onResume() {
        super.onResume()
        updateBest()
    }

    private fun updateBest() {
        tvBest.text = "🏆 Рекорд: ${Storage.best(this)} / ${QuizActivity.QUESTIONS_PER_GAME}" +
                "\nОйналған ойындар: ${Storage.games(this)}"
    }
}
