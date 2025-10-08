// Em data/FirestoreRepository.kt
package com.example.authtest.data

import android.util.Log
import androidx.lifecycle.get
import com.google.firebase.firestore.firestore
import com.google.firebase.Firebase
import kotlinx.coroutines.tasks.await

class FirestoreRepository {

    // Obtém uma instância do Firestore
    private val db = Firebase.firestore

    /**
     * Adiciona um novo estudante à coleção "students".
     * Esta é uma suspend function, então deve ser chamada de uma Coroutine.
     */
    suspend fun addStudent(student: Student) {
        try {
            // Adiciona o objeto Student a uma nova coleção "students".
            // O Firestore irá gerar um ID de documento automaticamente.
            db.collection("students").add(student).await()
            Log.d("FirestoreRepository", "Estudante '${student.name}' adicionado com sucesso!")
        } catch (e: Exception) {
            Log.e("FirestoreRepository", "Erro ao adicionar estudante", e)
        }
    }

    /**
     * Lista todos os estudantes da coleção "students" e os exibe no console.
     * Esta também é uma suspend function.
     */
    suspend fun listAllStudents() {
        try {
            // Obtém todos os documentos da coleção "students"
            val result = db.collection("students").get().await()

            if (result.isEmpty) {
                Log.d("FirestoreRepository", "Nenhum estudante encontrado.")
                return
            }

            Log.d("FirestoreRepository", "--- Lista de Estudantes ---")
            for (document in result) {
                // Converte o documento de volta para um objeto Student
                val student = document.toObject(Student::class.java)
                Log.d("FirestoreRepository", "Nome: ${student.name}, Idade: ${student.age}")
            }
        } catch (e: Exception) {
            Log.e("FirestoreRepository", "Erro ao listar estudantes", e)
        }
    }
}
    