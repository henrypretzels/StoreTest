// In app/src/androidTest/java/br/com/girardon/loginfirebase/DatabaseTest.kt

package com.example.authtest

import android.content.Context
import android.util.Log
import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.authtest.data.AppDatabase
import com.example.authtest.data.User
import com.example.authtest.data.UserDao
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import java.io.IOException

@RunWith(AndroidJUnit4::class) // Specifies the test runner for instrumented tests
class DatabaseTest {

    private lateinit var userDao: UserDao
    private lateinit var db: AppDatabase

    // This rule swaps the background executor used by Architecture Components with a
    // different one that executes each task synchronously.
    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    /**
     * This function is executed before each test. It sets up the in-memory database.
     */
    @Before
    fun createDb() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        // Use inMemoryDatabaseBuilder to create a temporary database that exists only in RAM
        db = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java)
            // Allow main thread queries only for testing purposes
            .allowMainThreadQueries()
            .build()
        userDao = db.userDao()
    }

    /**
     * This function is executed after each test. It closes the database connection.
     */
    @After
    @Throws(IOException::class)
    fun closeDb() {
        db.close()
    }

    /**
     * The actual test function. The @Test annotation marks it as a test.
     * The name should clearly describe what it's testing.
     */
    @Test
    @Throws(Exception::class)
    fun insertUserAndReadAll() = runBlocking {
        // 1. SETUP: Create a user object
        val user = User(name = "Henrique Girardon", email = "henrique@test.com")

        // 2. ACTION: Insert the user into the database
        userDao.insert(user)
        Log.d("DatabaseTest", "User inserted: $user")

        // 3. ASSERTION: Read all users from the database
        val allUsers = userDao.getAll()
        Log.d("DatabaseTest", "Users read from DB: $allUsers")

        // Check that the list is not empty and contains exactly one user
        assertEquals(1, allUsers.size)
        // Check that the retrieved user's name matches the one we inserted
        assertEquals("Henrique Girardon", allUsers[0].name)
    }

    @Test
    fun insertMultipleUsersAndCheckCount() = runBlocking {
        // 1. SETUP: Create multiple users
        val user1 = User(name = "User One", email = "user1@example.com")
        val user2 = User(name = "User Two", email = "user2@example.com")

        // 2. ACTION: Insert them
        userDao.insert(user1)
        userDao.insert(user2)

        // 3. ASSERTION: Read all and check the count
        val allUsers = userDao.getAll()
        assertEquals(2, allUsers.size)
    }
}

