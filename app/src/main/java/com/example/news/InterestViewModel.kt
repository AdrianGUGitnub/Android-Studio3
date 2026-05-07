package com.example.news

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.news.data.DataStoreManager
import com.example.news.data.InterestBo
import com.example.news.data.NewsProvider
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class InterestViewModel(private val dataStoreManager: DataStoreManager) : ViewModel() {
    val interestsState: StateFlow<List<InterestBo>> = dataStoreManager.unselectedInterestsIds
        .map { unselectedIds: Set<Int> ->
            val allInterests: List<InterestBo> = NewsProvider.getInterests()
            allInterests.map { interest ->
                interest.copy(isSelected = !unselectedIds.contains(interest.id))
            }
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
    fun toggleInterest(interest: InterestBo) {
        viewModelScope.launch {
            val newState = !interest.isSelected
            dataStoreManager.saveInterestPreference(interest.id, newState)
        }
    }
}