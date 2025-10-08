package com.example.authtest

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.authtest.data.AppDatabase
import com.example.authtest.data.User
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import com.example.authtest.data.FirestoreRepository
import com.example.authtest.data.Student

class HomepageActivity : AppCompatActivity() {
    private lateinit var auth: FirebaseAuth
    private lateinit var firestoreRepository: FirestoreRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_homepage)

        auth = FirebaseAuth.getInstance()
        firestoreRepository = FirestoreRepository()
        val btnLogout = findViewById<Button>(R.id.btnLogout)

        btnLogout.setOnClickListener {
            auth.signOut()
            Toast.makeText(this, "Logout realizado com sucesso!", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }

        // Database operations
        val db = AppDatabase.getDatabase(this)
        val userDao = db.userDao()

        lifecycleScope.launch(Dispatchers.IO) {
            // Insert a user
            val user = User(name = "Henrique", email = "henrique@example.com")
            userDao.insert(user)
            Log.d("HomepageActivity", "User inserted: $user")

            // Read all users
            val users = userDao.getAll()
            Log.d("HomepageActivity", "All users: $users")
            val newStudent = Student(name = "Ana Silva", age = 22)
            firestoreRepository.addStudent(newStudent)
        }

    }
}
