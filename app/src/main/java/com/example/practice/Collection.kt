package com.example.practice

fun main(){
    // List

    val numbers = listOf<String>("one","two","three")
    println(numbers)
    println(numbers.size)
    println(numbers.get(0))
    println(numbers.indexOf("three"))

//    numbers[1] = "hi" - error
//
//     1. Mutable List - mutableListOf()
//     2. Immutable List - listOf()


    // Set

    val sets = setOf<Int>(1,2,3,4)
    val sets2 = mutableSetOf<Int>(1,2,3,4)
    println(sets == sets2)

    //Map


//    1. Immutable
//    2. Mutable
//
    val countries = mapOf(
        "Nepal" to "Kathmandu",
        "China" to "Beijing",
        "India" to "Delhi",
    )

    print(countries.keys)
    print(countries.values)

    val countires2 = mutableMapOf("1" to "one")
    print(countires2)
}