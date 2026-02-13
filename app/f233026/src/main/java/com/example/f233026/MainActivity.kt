package com.example.f233026

import kotlin.system.exitProcess

/*
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}*/

//fun main() {
//    labTaskTwo()
//}
//
//fun labTaskTwo() {
//    val movies = mutableListOf<String>()
//    while (true) {
//        println("====================")
//        println("Movie Manager Pro")
//        println("1. Add Movie")
//        println("2. Remove Movie")
//        println("3. Update Movie")
//        println("4. Exit")
//        val choice = readLine()?.toIntOrNull()
//        when (choice) {
//            1 -> {
//                print("Enter movie name: ")
//                val newMovie = readLine()
//                if (newMovie.isNullOrBlank())
//                    println("Invalid Name!")
//                else {
//                    movies.add(newMovie)
//                    printMovies(movies)
//                    println("Movie Added!")
//                }
//            }
//
//            2 -> {
//                printMovies(movies)
//                print("Enter Index to delete: ")
//                val movieChoice = readLine()?.toIntOrNull()
//                if (movieChoice == null || movieChoice !in movies.indices) {
//                    println("Invalid Selection!")
//                } else {
//                    movies.removeAt(movieChoice)
//                    printMovies(movies)
//                    println("Movie deleted!")
//                }
//            }
//
//            3 -> {
//                printMovies(movies)
//                print("Enter Index to update: ")
//                val movieChoice = readLine()?.toIntOrNull()
//                if (movieChoice == null) {
//                    println("Invalid Selection!")
//                } else {
//                    print("Enter new name: ")
//                    val newName = readLine()
//                    if (newName.isNullOrBlank()) {
//                        println("Invalid Name!")
//                    } else {
//                        movies[movieChoice] = newName
//                        printMovies(movies)
//                        println("Name updated!")
//                    }
//                }
//            }
//
//            4 -> {
//                exitProcess(0)
//            }
//        }
//    }
//}
//
//fun labTaskOne() {
//    val purchaseInput = readlnOrNull()
//    val purchaseAmount = purchaseInput?.toIntOrNull()
//    if (purchaseAmount == null) {
//        println("Invalid Amount!")
//        return
//    }
//
//    val discountPercentage: Float = if (purchaseAmount > 5000) 5f
//    else if (purchaseAmount in 2001..5000) 3f
//    else 0f
//
//
//    val discountedValue = (discountPercentage / 100) * purchaseAmount
//
//    val finalAmount = purchaseAmount - discountedValue
//    println("Purchase   : $purchaseAmount")
//    println("Discount   : $discountedValue ($discountPercentage%)")
//    println("Total Bill : $finalAmount")
//}
//
//fun printMovies(movies: MutableList<String>) {
//    println("All Movies")
//    for ((index, movie) in movies.withIndex()) {
//        println("$index. $movie")
//    }
//}
//
//
//fun taskOne() {
//    val byteValue: Byte = 78
//    val shortValue: Short = 775
//    val intValue: Int = 82390
//    val longValue: Long = 2355462
//    printValues(byteValue, shortValue, intValue, longValue)
//}
//
//fun taskTwo() {
//    val intValue: Int = 100
//    val longValue: Long = intValue.toLong()
//    val doubleValue: Double = intValue.toDouble()
//    val stringValue: String = intValue.toString()
//    val floatValue: Float = intValue.toFloat()
//    printValues(intValue, longValue, doubleValue, stringValue, floatValue)
//}
//
//fun taskThree() {
//    val name: String? = readLine()
//    val age = readLine()?.toIntOrNull()
//    printValues(name, age)
//}
//
//fun taskFour(marks: Int) {
//    val marks = 75
//    val result = if (marks >= 60)
//        "Pass"
//    else
//        "Fail"
//    println(result)
//    println(result)
//}
//
//fun taskFive() {
//    val day = 3
//    when (day) {
//        1 -> println("Monday")
//        2 -> println("Tuesday")
//        3 -> println("Wednesday")
//        6, 7 -> println("Weekend!")
//        else -> println("Invalid")
//    }
//}
//
//fun taskSix() {
//    val movies = arrayOf("Batman", "Three of us", "The Station Agent")
//    for (movie in movies) {
//        println(movie)
//    }
//}
//
//fun printValues(vararg values: Any?) {
//    for (value in values) {
//        when (value) {
//            is String -> printTypeValue("String", value)
//            is Int -> printTypeValue("Int", value)
//            is Double -> printTypeValue("Double", value)
//            is Long -> printTypeValue("Long", value)
//            else -> printTypeValue("Invalid", value)
//        }
//    }
//}
//
//fun printTypeValue(type: String, value: Any?) {
//    println("$type \t\t\t| $value")
//}
data class Mina(var name:String,var age:Int)
{
}
fun main(){
    var obj=Mina("Minahil",20)
    println(obj)
}


