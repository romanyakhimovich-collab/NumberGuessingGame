import javax.swing.JOptionPane
import kotlin.system.exitProcess

fun main() {
    while (true) {
        var lives = 5
        val levelInput = JOptionPane.showInputDialog(
            null,
            "Choose level:\n1 — Easy (1–10)\n2 — Medium (1–50)\n3 — Hard (1–100)"
        ) ?: exitProcess(0)
        val level = levelInput.toIntOrNull()
        if (level !in 1..3) {
            JOptionPane.showMessageDialog(null, "Invalid level!")
            continue
        }
        val range = when (level) {
            1 -> 1..10
            2 -> 1..50
            else -> 1..100
        }
        val number = range.random()
        var won = false
        while (lives > 0) {
            val guessInput = JOptionPane.showInputDialog(
                null,
                """
                Guess the number!
                Range: ${range.first} – ${range.last}
                Lives left: $lives
                """.trimIndent()
            ) ?: break
            val guess = guessInput.toIntOrNull()
            if (guess == null) {
                JOptionPane.showMessageDialog(null, "Please enter a number!")
                continue
            }
            if (guess == number) {
                JOptionPane.showMessageDialog(
                    null,
                    "You win!\nThe number was $number"
                )
                won = true
                break
            } else {
                lives--
                JOptionPane.showMessageDialog(null, "Wrong!")
            }
        }
        if (!won && lives == 0) {
            JOptionPane.showMessageDialog(
                null,
                "You lost!\nThe number was $number"
            )
        }
        val restart = JOptionPane.showConfirmDialog(
            null,
            "Play again?",
            "Restart",
            JOptionPane.YES_NO_OPTION
        )
        if (restart != JOptionPane.YES_OPTION) {
            JOptionPane.showMessageDialog(null, "Thanks for playing!")
            break
        }
    }
}

