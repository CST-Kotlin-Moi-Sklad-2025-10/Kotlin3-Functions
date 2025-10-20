package ru.otus.homework

import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test
import ru.otus.homework.homework.concatStrings
import ru.otus.homework.homework.varArgSum

class FunctionsTest {
    @Test
    fun calculationTest() {
        Assertions.assertEquals(
            "1 + 2 = 3 Огурцов",
            calculate(1, 2)
        )
    }

    @Test
    fun varArgSumTest() {
        Assertions.assertEquals(3,varArgSum(1, 2))
        Assertions.assertEquals(6,varArgSum(1, 2, 3))
        Assertions.assertEquals(10,varArgSum(1, 2, 3, 4))
    }

    @Test
    fun concatStringsTest() {
        Assertions.assertEquals("str1 str2 str3", concatStrings("str1", "str2", "str3"))
        Assertions.assertEquals("str1,str2,str3",concatStrings("str1", "str2", "str3", delimiter = ','))
    }
}