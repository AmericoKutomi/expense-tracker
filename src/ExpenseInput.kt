class ExpenseInput {

    // Method to input and validate Description, Amount and Category
    fun readExpense(): Expense {
        var description: String

        do {
            print("Description: ")
            description = readln()

            if (description.isBlank()) {
                println("Description cannot be empty.")
            }

        } while (description.isBlank())

        var amount: Double?

        do {
            print("Amount: ")
            amount = readln().toDoubleOrNull()

            if (amount == null || amount <= 0) {
                println("Please enter a valid amount greater than zero.")
            }

        } while (amount == null || amount <= 0)

        var category: String

        do {
            print("Category: ")
            category = readln()

            if (category.isBlank()) {
                println("Category cannot be empty.")
            }

        } while (category.isBlank())

        // amount is "null safety" because it is checked before
        return Expense(description, amount, category)
    }

    // Method to enter a valid item number
    fun readExpenseIndex(numberOfExpenses: Int): Int {
        var index: Int
        var input: Int?

        do {
            print("Enter the expense number to remove: ")
            input = readln().toIntOrNull()

            index = if (input == null || input !in 1..numberOfExpenses) {
                println("Please enter a valid expense number.")
                0
            } else {
                input - 1
            }
        } while (input == null || input !in 1..numberOfExpenses)

        return index
    }

}