package com.kotlincompose.newsapp.domain.model

import android.os.Parcelable
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import kotlinx.parcelize.Parcelize

@Entity(
    tableName = "users",
    indices = [Index(value = ["uEmail"], unique = true)]
)
@Parcelize
data class User(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val uName: String,
    val uEmail: String,
    val uMobNum: String,
    val uPassword: String,
) : Parcelable
