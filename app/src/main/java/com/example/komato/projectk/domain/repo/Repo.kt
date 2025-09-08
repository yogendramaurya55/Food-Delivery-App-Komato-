package com.example.komato.projectk.domain.repo

import com.example.komato.projectk.common.ResultState
import com.example.komato.projectk.data.models.UserData
import kotlinx.coroutines.flow.Flow

interface Repo {

    fun loginWithEmailAndPassword(userData: UserData): Flow<ResultState<String>>
    fun registerWithEmailAndPassword(userData: UserData): Flow<ResultState<String>>
}