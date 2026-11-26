data class Expense(
    val description: String,
    val amount: Double,
    val category: String
)

/*
Here is an example of data class. Data class is a specialized class in Kotlin
which purpose is to hold data. The compiler automatically generates functions
that allows several useful operations such as printing an instance, compare
instances, copy instances, etc.
 */