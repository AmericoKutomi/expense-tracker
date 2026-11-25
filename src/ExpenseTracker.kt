class ExpenseTracker {

    private val expenses = mutableListOf<Expense>()

    fun addExpense(expense: Expense) {
        // Add a new expense to the list of expenses
        expenses.add(expense)
    }

    fun removeExpense(index: Int) {
        // Remove one expense from the list by its index
        expenses.removeAt(index)
    }

    fun listExpenses() {
        // if the list is empty, an information will be shown
        if (expenses.isEmpty()) {
            println("No expenses recorded.")
            return
        }

        // Read all expenses and list each element
        for (expense in expenses) {
            println("${expense.description} - ${expense.amount} - ${expense.category}")
        }
        // print an extra line after the list
        println()
    }

    fun calculateTotal(): Double {
        // Calculate the sum of the amount of all expenses
        return expenses.sumOf { it.amount }
    }

    fun showCategorySummary() {
        // if the list is empty, an information will be shown
        if (expenses.isEmpty()) {
            println("No expenses recorded to be grouped.")
            return
        }

        // Create a list of expenses grouped by category
        val grouped = expenses.groupBy { it.category }

        // Take each category and its expenses by destructuring
        grouped.forEach { (category, categoryExpenses) ->
            // Calculate a total from the expenses of category
            val total = categoryExpenses.sumOf { it.amount }
            println("$category: ${"%.2f".format(total)}")
        }
    }

    // The purpose is to list Expenses with an index to perform Remove operation
    fun listExpensesWithIndex() {
        if (expenses.isEmpty()) {
            println("No expenses recorded.")
            return
        }

        // index + 1 is used because the list is zero based
        expenses.forEachIndexed { index, expense ->
            println("${index + 1}. ${expense.description} - ${expense.amount} - ${expense.category}")
        }
    }

    // Return a boolean whether Expenses has elements
    fun hasExpenses(): Boolean {
        return expenses.isNotEmpty()
    }

    // Return the number of elements in Expenses
    fun expenseCount(): Int {
        return expenses.size
    }
}