package kz.abzal.quiz

import android.app.Activity
import android.content.Intent
import android.content.res.ColorStateList
import android.os.Bundle
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView

class QuizActivity : Activity() {
    companion object { const val QUESTIONS_PER_GAME = 10 }

    private val questions = QuestionBank.all.shuffled().take(QUESTIONS_PER_GAME)
    private var index = 0
    private var score = 0
    private var answered = false

    private lateinit var tvQuestion: TextView
    private lateinit var tvProgress: TextView
    private lateinit var tvScore: TextView
    private lateinit var tvFeedback: TextView
    private lateinit var progressBar: ProgressBar
    private lateinit var btnNext: Button
    private lateinit var options: List<Button>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)

        tvQuestion = findViewById(R.id.tvQuestion)
        tvProgress = findViewById(R.id.tvProgress)
        tvScore = findViewById(R.id.tvScore)
        tvFeedback = findViewById(R.id.tvFeedback)
        progressBar = findViewById(R.id.progressBar)
        btnNext = findViewById(R.id.btnNext)
        options = listOf(R.id.opt0, R.id.opt1, R.id.opt2, R.id.opt3).map { findViewById(it) }
        progressBar.max = questions.size

        options.forEachIndexed { i, b -> b.setOnClickListener { onAnswer(i) } }
        btnNext.setOnClickListener { next() }
        show()
    }

    private fun show() {
        val q = questions[index]
        answered = false
        tvProgress.text = "Сұрақ ${index + 1} / ${questions.size}"
        tvScore.text = "Ұпай: $score"
        progressBar.progress = index
        tvQuestion.text = q.text
        tvFeedback.text = ""
        btnNext.isEnabled = false
        btnNext.alpha = 0.5f
        btnNext.text = if (index == questions.size - 1) "Нәтижені көру ➜" else "Келесі сұрақ ➜"
        options.forEachIndexed { i, b ->
            b.text = q.options[i]
            b.isEnabled = true
            b.backgroundTintList = null
            b.setTextColor(getColor(R.color.text))
        }
    }

    private fun onAnswer(chosen: Int) {
        if (answered) return
        answered = true
        val q = questions[index]
        val ok = chosen == q.correct
        if (ok) score++

        options[q.correct].backgroundTintList = ColorStateList.valueOf(getColor(R.color.correct))
        options[q.correct].setTextColor(getColor(R.color.white))
        if (!ok) {
            options[chosen].backgroundTintList = ColorStateList.valueOf(getColor(R.color.wrong))
            options[chosen].setTextColor(getColor(R.color.white))
        }
        options.forEach { it.isEnabled = false }

        tvFeedback.setTextColor(getColor(if (ok) R.color.correct else R.color.wrong))
        tvFeedback.text = if (ok) "✔ Дұрыс! Жарайсың!" else "✘ Қате. Дұрыс жауап: ${q.options[q.correct]}"
        tvScore.text = "Ұпай: $score"
        progressBar.progress = index + 1
        btnNext.isEnabled = true
        btnNext.alpha = 1f
    }

    private fun next() {
        if (index < questions.size - 1) {
            index++
            show()
        } else {
            val isRecord = Storage.saveResult(this, score)
            startActivity(Intent(this, ResultActivity::class.java).apply {
                putExtra("score", score)
                putExtra("total", questions.size)
                putExtra("record", isRecord)
            })
            finish()
        }
    }
}
