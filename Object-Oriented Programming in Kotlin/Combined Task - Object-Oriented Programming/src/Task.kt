class Worker(val name: String, val hourlyRate: Int) {

    init {
        if (hourlyRate <= 0) {
            throw IllegalArgumentException("Ставка повинна бути більшою за нуль")
        }
        // Або більш ідіоматичний варіант: require(hourlyRate > 0)
    }

    var hoursWorked: Int = 0
        set(value) {
            if (value >= 0) {
                field = value
            }
        }

    val salary: Int
        get() = hourlyRate * hoursWorked
}