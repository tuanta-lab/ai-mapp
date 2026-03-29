package com.tienthong.app.data.repository

import com.tienthong.app.data.model.User
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

/** MVP: 1 user khách cố định. Bước tiếp: Firebase Auth. */
class MockAuthRepository : AuthRepository {
    private val guest = User(
        id = "guest_1",
        email = "hocvien@tienthong.app",
        displayName = "Học viên TiềnThông",
        avatarUrl = "https://picsum.photos/seed/guest-tt/256/256",
        bio = "Đang học tiền + tiền tệ với tâm thế hài hước.",
        createdAt = System.currentTimeMillis() - 86_400_000L * 120,
    )

    private val userFlow = MutableStateFlow<User?>(guest)

    override val currentUser: Flow<User?> = userFlow.asStateFlow()
}
