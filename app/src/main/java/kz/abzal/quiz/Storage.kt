package kz.abzal.quiz

import android.content.Context

/** Ең жақсы нәтижені SharedPreferences-те сақтау */
object Storage {
    private const val PREFS = "quiz_prefs"
    private const val KEY_BEST = "best_score"
    private const val KEY_GAMES = "games_played"

    fun best(ctx: Context) = ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getInt(KEY_BEST, 0)
    fun games(ctx: Context) = ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getInt(KEY_GAMES, 0)

    /** true қайтарса — жаңа рекорд */
    fun saveResult(ctx: Context, score: Int): Boolean {
        val p = ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val isRecord = score > p.getInt(KEY_BEST, 0)
        p.edit().apply {
            putInt(KEY_GAMES, p.getInt(KEY_GAMES, 0) + 1)
            if (isRecord) putInt(KEY_BEST, score)
        }.apply()
        return isRecord
    }

    fun reset(ctx: Context) =
        ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().clear().apply()
}
