package com.example.job3rakibhasan.viewModels

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.job3rakibhasan.Model.AppUsers
import com.example.job3rakibhasan.repo.UserRepository


class FriendListViewModel(private val repo: UserRepository) : ViewModel() {

    val usersList = MutableLiveData<List<AppUsers>>()

    fun fetchUsers() {
        repo.getAllUsers { list ->
            usersList.value = list
        }
    }

    fun logout() {
        repo.logout()
    }
}