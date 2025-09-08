package com.example.komato.projectk.domain.usecases

import com.example.komato.projectk.common.ResultState
import com.example.komato.projectk.data.models.UserData
import com.example.komato.projectk.domain.repo.Repo
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class LoginUserUseCase @Inject constructor(val repo: Repo) {

    fun loginUser(userData: UserData): Flow<ResultState<String>>{
        return repo.loginWithEmailAndPassword(userData);
    }
}