package com.igorkan.modules.persistent_stack_d56

sealed class PStack<out T> {
    object Empty : PStack<Nothing>()
    data class Cons<T>(val head: T, val tail: PStack<T>, val size: Int) : PStack<T>()

    fun push(v: @UnsafeVariance T): PStack<T> = Cons(v, this, len() + 1)
    fun pop(): Pair<T, PStack<T>> = when (this) {
        is Empty -> throw NoSuchElementException("empty persistent stack")
        is Cons -> head to tail
    }
    fun len(): Int = when (this) {
        is Empty -> 0
        is Cons -> size
    }
}
