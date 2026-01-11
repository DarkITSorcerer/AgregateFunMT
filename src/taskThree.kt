/** 3.	Создать data класс Player, который характеризует игрока с именем, количеством заработанных
 * очков и выигранных денег. Создать список таких игроков с произвольными данными в конструкторе.
 * Посчитать и вывести в консоль общее количество очков и выигранных денег.
 * */
fun main() {
    val players = listOf(
        Player("Сергей", 172, 1232),
        Player("Светлана", 156, 999),
        Player("Елена", 194, 1584),
        Player("Николай", 111, 2000)
    )
    val sumOfPoints = players.map { it.points }.sum()
    val sumOfProfit = players.map { it.profit }.sum()
    println("Сумма очков: $sumOfPoints")
    println("Сумма Заработаных денег: $sumOfProfit")
}

data class Player(val name: String, val points: Int, val profit: Int)