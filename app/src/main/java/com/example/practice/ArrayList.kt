package com.example.practice

fun main(){
    var age = arrayListOf<Int>(5,10,15)
    print(age)

    var name = ArrayList<String>()
    name.add("Bhawana")
    name.add("Bhatta")
    name.add("Hiii")
    print(name[1])
    name.removeAt(1)
    print(name)

    val mixed = arrayListOf<Any>(1,2,"hi","hello")
    print(mixed)
}