package com.example

import io.micronaut.core.annotation.Introspected
import io.micronaut.runtime.Micronaut.run

//  Workaround:
//
//  interface P {
//      val foo: String
//  }
//
//  interface A : P
//  interface B : P

interface A {
    val foo: String
}

interface B {
    val foo: String
}

@Introspected
class C(
    override val foo: String
) : A, B

fun main(args: Array<String>) {
    run(*args)
}
