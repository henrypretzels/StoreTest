package com.example.authtest.data

data class Student(
    val name: String = "", // O Firestore requer um valor padrão para a desserialização
    val age: Int = 0
)
    