fun main() {

    val tracker = ExpenseTracker()
    var option: String
    val input = ExpenseInput()
    // "option" variable is a mutable variable because it is declared as "var"
    //   its value can be changed anytime
    //
    // "tracker" and "input" objects are declared as "val" which means that
    //   they are immutable. An immutable variable can't receive another reference,
    //   but can have their inside value changed.

    // the principal part of the program is this do ... while loop.
    //   It is a repeat ... until kind of loop. It executes at least once.
    //   In this case, the loop will continue until the user chooses 0.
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

        // "when" keyword is demonstrated here.
        //   In this case it is used as "switch" in Java, but much simpler and cleaner
        //   "when" can be used in other ways
        when (option) {
            "1" -> {
                // input object's readExpense method is called
                //   it returns an Expense class object
                //   which is assigned to expense immutable variable
                val expense = input.readExpense()
                // The expense variable is than used to create a new item in the list
                //   The tracker object holds the expenses list
                //   The expenses attribute is private and, for this reason, we use
                //     tracker methods to perform operations with expenses.
                //   In this case, addExpense method adds the event to the collection.
                tracker.addExpense(expense)
                println("Expense added successfully.")
            }
            "2" -> tracker.listExpenses()  // the method in ExpenseTracker is executed
            "3" -> {
                println("Remove expense:")
                // The operation that shows a list of expenses is in the ExpenseTracker object
                //   listExpensesWithIndex performs this operation.
                tracker.listExpensesWithIndex()

                // a conditional is used here to avoid the input operation
                //   if the list of expenses is empty
                //   To check whether the list is empty hasExpenses method from ExpenseTracker
                //     is called. It preserves the "events" property which is private to that object.
                if (tracker.hasExpenses()) {
                    // index variable here is declared as "val" which means it is immutable
                    val index = input.readExpenseIndex(tracker.expenseCount())
                    // readExpenseIndex is a method from ExpenseInput class. In this project,
                    //   input operations are designed to be in that class.
                    // readExpenseIndex uses tracker.expenseCount as its argument, which is a
                    //   method from ExpenseTracker object.

                    // After the user has selected a valid number (index) from the items list
                    //   the deletion is executed.
                    //   All CRUD operations with expenses are done inside ExpenseTracker by design.
                    tracker.removeExpense(index)
                    println("Expense removed successfully.")
                }
            }
            "4" -> println("Total: ${"%.2f".format(tracker.calculateTotal())}")
                    // string template example, with format
                    // the argument is an expression which is a call to a ExpenseTracker method.
            "5" -> tracker.showCategorySummary() // the method in ExpenseTracker is executed
            "0" -> println("Thank you. Goodbye!")

            // here is and example of "else" inside "when"
            else -> println("Invalid Option")
        }
    } while (option != "0")
    // This is the conditional for the do ... while loop.
    //   The loop stops when option is equal to 0.

}