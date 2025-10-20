package ru.otus.homework.homework

fun main() {
    check(3 == varArgSum(1, 2))
    check(6 == varArgSum(1, 2, 3))
    check(10 == varArgSum(1, 2, 3, 4))
}

fun varArgSum(a1: Int, a2: Int, vararg a3: Int): Int {
    var sum = a1 + a2
    for (arg in a3) {
        sum += arg
    }
    return sum
}