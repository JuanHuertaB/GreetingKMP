package com.juanca.greeting

import kotlin.random.Random

fun sayHello(to: String): String {
    val firstWord = if (Random.nextBoolean()) "Hi" else "Hello"

    return "$firstWord, Guest what this is! > ${to}!. Your lucky number is [$num]"
}
