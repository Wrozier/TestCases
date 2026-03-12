package com.example.testcases.domain

class AddUseCase constructor (private val calRepository: CalRepository) {
    open suspend fun invoke (a: Int, b: Int) = repository.add(a,b)
}