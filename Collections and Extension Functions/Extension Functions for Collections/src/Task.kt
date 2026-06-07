fun List<Int>.sumOdd(): Int {
    var sum = 0
    for (item in this) {
        if (item % 2 != 0) { // Перевірка на непарність
            sum += item
        }
    }
    return sum
}