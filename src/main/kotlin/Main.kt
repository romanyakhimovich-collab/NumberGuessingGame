fun main() {
    while (true) {
        var lives = 5
        print(
            "Hello! What level do you want to choose? (1, 2 or 3): "
        )
        val level = readlnOrNull()?.toInt()
        if (level !in 1..3) {
            println(
                "Invalid level. Try again."
            )
            continue
        }
        val range = when(level) {
            1 -> 1..10
            2 -> 1..25
            else -> 1..50
        }
        val number = range.random()
        while (lives > 0) {
            print(
                "Guess a number between $range: "
            )
            val guess = readlnOrNull()?.toInt() ?: continue
            if (guess == number) {
                println(
                    "You win!"
                )
                break
            } else {
                lives -= 1
                println(
                    "You lose! $lives lives left."
                )
            }
        }
        if (lives == 0) {
            println(
                "Game over! The correct number was $number."
            )
        }
        print(
            "Play again? (y/n): "
        )
        val answer = readlnOrNull()?.lowercase()
        if (answer == null) {
            println("You didn't answer.")
            continue
        }
        if (answer != "y") {
            println("Thanks for playing!")
            break
        }
    }
}

