package com.kotlincompose.newsapp.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.kotlincompose.newsapp.domain.model.User

@Dao
interface UserDao {

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun addNewUser(user: User)

    @Query("SELECT * FROM users WHERE uEmail = :email AND uPassword = :password")
    suspend fun validateUser(email: String, password: String): User?

    @Query("SELECT * FROM users WHERE uEmail = :email")
    suspend fun getUserByEmail(email: String): User?

    @Update
    suspend fun updateUser(user: User): Int

    @Query("DELETE FROM users WHERE uEmail = :email")
    suspend fun deleteUserByEmail(email: String)
}