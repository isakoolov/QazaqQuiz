package kz.abzal.quiz

import android.app.Activity
import android.os.Bundle
import android.widget.Button

class AboutActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_about)
        findViewById<Button>(R.id.btnBack).setOnClickListener { finish() }
    }
}
