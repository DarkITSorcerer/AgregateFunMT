/** 4.	Дан список фруктов. Необходимо сгруппировать элементы этого списка
 * по первому символу с таким расчетом, чтобы в группу входили только фрукты
 * с четной длиной строки каждого элемента. Т.е. входной список такой:
 * val fruits = listOf("Яблоко", "Абрикос", "Банан", "Виноград", "Вишня", "Кокос", "яблоко").
 * Выходной результат: {я=[Яблоко, яблоко], а=[], б=[], в=[Виноград], к=[]}
 * */
fun main() {
    val fruits = listOf("Яблоко", "Абрикос", "Банан", "Виноград", "Вишня", "Кокос", "яблоко")
    val resultList = fruits.groupBy {
        it.first().lowercase()
    }
    println(resultList.filterMapListsOfElements())
}

fun Map<String, List<String>>.filterMapListsOfElements(): Map<String, List<String>> {
    var resultMap = this.toMutableMap()
    var countOfErrors = 0
    for (i in resultMap.keys) {
        countOfErrors = 0
        var newList = resultMap[i]?.toMutableList()
        for (j in resultMap[i]!!) {
            if (j.length % 2 != 0) {
                newList?.remove(j)
                ++countOfErrors
            }
        }
        if (countOfErrors != 0) {
            resultMap[i] = newList as List<String>
        }
    }
    return resultMap
}
