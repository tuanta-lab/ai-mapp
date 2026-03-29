package com.tienthong.app.data.repository

import com.tienthong.app.data.model.User
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    val currentUser: Flow<User?>
}
