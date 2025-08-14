package com.kotlincompose.newsapp.domain.useCases.app_entry

import com.kotlincompose.newsapp.domain.manager.LocalUserManager

class SaveAppEntry(
    private val localUserManager: LocalUserManager
) {

    suspend operator fun invoke() {
        localUserManager.saveAppEntry()
    }
}