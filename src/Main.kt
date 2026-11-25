fun main() {

    val tracker = ExpenseTracker()
    var option: String
    val input = ExpenseInput()

    do {
        println()
        println("==== Expense Tracker ====")
        println("1. Add expense")
        println("2. List expense")
        println("3. Remove expense")
        println("4. Show total")
        println("5. Category summary")
        println("0. Exit")
        print("Choose an option: ")

        option = readln()

        when (option) {
            "1" -> {
                val expense = input.readExpense()
                tracker.addExpense(expense)
                println("Expense added successfully.")
            }
            "2" -> tracker.listExpenses()
            "3" -> {
                println("Remove expense:")
                tracker.listExpensesWithIndex()

                if (tracker.hasExpenses()) {
                    val index = input.readExpenseIndex(tracker.expenseCount())
                    tracker.removeExpense(index)
                    println("Expense removed successfully.")
                }
            }
            "4" -> println("Total: ${"%.2f".format(tracker.calculateTotal())}")
            "5" -> tracker.showCategorySummary()
            "0" -> println("Thank you. Goodbye!")
            else -> println("Invalid Option")
        }
    } while (option != "0")

}