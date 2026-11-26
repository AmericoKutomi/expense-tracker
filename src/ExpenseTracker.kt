class ExpenseTracker {
    // This class is responsible to hold the list of expenses which is used by Main

    // mutableListOf declares a Kotlin collection
    //   each element of the collection is of class Expense
    //   expenses is a private property which is not accessible directly from outside
    private val expenses = mutableListOf<Expense>()
    // "val" indicates that "expenses" is immutable
    //   the items of expenses collection aren't immutable, they can be updated
    //   however the expenses can't be reassigned to another reference.

    // Add a new expense to the list of expenses
    fun addExpense(expense: Expense) {
        // expenses is encapsulated and addExpense use it
        //   add is a collection method to create a new item in the list
        expenses.add(expense)
    }

    // Remove one expense from the list by its index
    fun removeExpense(index: Int) {
        // removeAt method deletes the item that is in the index position
        expenses.removeAt(index)
    }

    // List all expenses in the collection
    fun listExpenses() {
        // if the list is empty, an information will be shown, and the function returns
        if (expenses.isEmpty()) {
            println("No expenses recorded.")
            return
        }

        // Read all expenses and list each element
        for (expense in expenses) {  // example of "for" loop to iterate through a collection
            // example of string template
            println("${expense.description} - ${expense.amount} - ${expense.category}")
        }
        // print an extra line after the list
        println()
    }

    // Calculate the sum of the amount of all expenses
    fun calculateTotal(): Double {
        // sumOf is a collection method which will return the sum of a value
        return expenses.sumOf { it.amount }
        // "it" represents each "expense" in "expenses"
        //   this is Kotlin characteristic of simplify things
        //   it simplifies even a lambda function
    }

    // Show a category per line with its total amount of expenses
    fun showCategorySummary() {
        // if the list is empty, an information will be shown
        if (expenses.isEmpty()) {
            println("No expenses recorded to be grouped.")
            return
        }

        // Create a list of expenses grouped by category
        val grouped = expenses.groupBy { it.category }
        // groupBy method will return a collection class to grouped variable
        //   the compiler will consider "it" each element of expenses
        //   a lambda function was simplified by using it and the property
        //   each element of grouped will be composed by the category and a list
        //     of expenses of that category

        // Take each category and its expenses by destructuring
        grouped.forEach { (category, categoryExpenses) ->
            // here is another example of a for loop
            //   forEach is a collection method.
            //   in this example, I am using the destructuring of grouped

            // Calculate a total from the expenses of category
            val total = categoryExpenses.sumOf { it.amount }
            // "it" represents each "category" in "categoryExpenses"
            //   this is Kotlin characteristic of simplify things
            //   it simplifies even a lambda function

            println("$category: ${"%.2f".format(total)}")
            // here is an example of string template $ and "%.2f".format()
        }
    }

    // The purpose is to list Expenses with an index to perform Remove operation
    //   The update operation is not implemented, but it would reuse this method.
    //   This method shows a list of expenses.
    fun listExpensesWithIndex() {
        // here is an example of guard clause where it avoids the operation
        //   when there is no elements to be selected
        if (expenses.isEmpty()) {
            println("No expenses recorded.")
            return   // to avoid execution from continuing
        }

        // forEachIndexed is a Kotlin collection method used
        //   to perform the given action on each element,
        //   providing sequential index with the element
        expenses.forEachIndexed { index, expense ->
            // index + 1 is used because the list is zero based
            //   but the user will see 1 instead of 0 for the first element and so on
            println("${index + 1}. ${expense.description} - ${expense.amount} - ${expense.category}")
            // string template example
        }
    }

    // Return a boolean whether Expenses has elements
    fun hasExpenses(): Boolean {
        // The encapsulation is demonstrated here
        //   the operation could be done directly considering its simplicity
        //   however the list would be unprotected from outside actions
        return expenses.isNotEmpty()
        // isNotEmpty is a Kotlin collection method
    }

    // Return the number of elements in Expenses
    fun expenseCount(): Int {
        // here I am using size instead of using count()
        //   the size method is better than count in performance.
        //   and it is used for this reason
        return expenses.size
    }
}