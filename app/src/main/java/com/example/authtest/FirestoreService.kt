package com.example.authtest

import android.util.Log
import com.google.firebase.firestore.firestore
import com.google.firebase.Firebase

class FirestoreService {

    private val db = Firebase.firestore
    private val TAG = "FirestoreService"

    fun addStudent(name: String, age: Int) {
        // Create a new student with a name and age
        val student = hashMapOf(
            "name" to name,
            "age" to age
        )

        // Add a new document with a generated ID to the "students" collection
        db.collection("students")
            .add(student)
            .addOnSuccessListener { documentReference ->
                Log.d(TAG, "DocumentSnapshot added with ID: ${documentReference.id}")
            }
            .addOnFailureListener { e ->
                Log.w(TAG, "Error adding document", e)
            }
    }

    fun listStudents() {
        db.collection("students")
            .get()
            .addOnSuccessListener { result ->
                Log.d(TAG, "--- Listing Students ---")
                for (document in result) {
                    val name = document.getString("name") ?: "N/A"
                    val age = document.getLong("age") ?: 0
                    Log.d(TAG, "Student: ${document.id} => Name: $name, Age: $age")
                }
                Log.d(TAG, "--- End of List ---")
            }
            .addOnFailureListener { exception ->
                Log.w(TAG, "Error getting documents.", exception)
            }
    }
}
