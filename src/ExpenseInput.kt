class ExpenseInput {

    // Method to input and validate Description, Amount and Category
    //  The return value is an Expense
    fun readExpense(): Expense {

        var description: String  // the variable description is an example of mutable variable

        // this is an example of a loop of kind repeat ... until
        do {
            print("Description: ")
            description = readln()

            if (description.isBlank()) {     // isBlank works with null and spaces
                println("Description cannot be empty.")
            }

        } while (description.isBlank())

        var amount: Double?   // the use of ? indicates that amount can receive a null value

        do {
            print("Amount: ")
            amount = readln().toDoubleOrNull()
            // toDoubleOrNull parse a string as a Double number or returns null
            //   if the string is null or is not a valid representation of a number

            if (amount == null || amount <= 0) {
                println("Please enter a valid amount greater than zero.")
            }

        } while (amount == null || amount <= 0)
        // here is an example of null safety: the compiler knows that the
        //   following code will assume amount with a value different from null

        var category: String

        do {
            print("Category: ")
            category = readln()

            if (category.isBlank()) {
                println("Category cannot be empty.")
            }

        } while (category.isBlank())

        // amount is "null safety" because it is checked before
        //  if it was not checked, I should use other Kotlin operators like !! or ?:
        //  in the expression
        return Expense(description, amount, category)
    }

    // Method to enter a valid Expenses list item number
    //  The user will see a list of Expenses to choose one of them by its number.
    //  The user should enter a valid number
    //  The item number starts with 1 in the printed list of items
    //  However, in the Expenses list, the first element has an index zero.
    //  So the return value is the number chosen by the user minus one.
    fun readExpenseIndex(numberOfExpenses: Int): Int {
        var index: Int    // both index and input are mutable variables
        var input: Int?   // input will receive an integer value, but it can be a null value

        // an example of a repeat ... until loop
        //   where the loop is executed at least once
        do {
            print("Enter the expense number to remove: ")
            input = readln().toIntOrNull()
            // toIntOrNull parse a string as an integer number or returns null
            //   if the string is null or is not a valid representation of a number


            // here is an example when "if" is used as an expression
            //  "index" variable will receive 0 or the index number according to condition
            //  see that operations can be done when the condition is true
            //  or it is false (else). The last line will be the return value.
            index = if (input == null || input !in 1..numberOfExpenses) {
                // in Kotlin, the "in" operator includes both limits
                // if the number is null or out of the range, it is invalid
                println("Please enter a valid expense number.")
                0
            } else {
                // if the input number is valid, the result will be the number minus one
                input - 1
            }

        } while (input == null || input !in 1..numberOfExpenses)
        // the loop will repeat if the input number is not valid

        // the method will return the index number which is zero based
        return index

        // one improvement for the future will allow the user to give up doing the
        //  operation. readExpenseIndex can be used or reused for a Delete or an Update
        //  action. If the user wants to cancel the operation, this version doesn't allow.
    }

}