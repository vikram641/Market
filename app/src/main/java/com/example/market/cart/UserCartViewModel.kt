package com.example.market.cart

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.market.models.RemoveCartItemRequest
import com.example.market.repository.BaseRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UserCartViewModel @Inject constructor(private val baseRepository: BaseRepository):ViewModel() {


    val getUserCartResponse get() = baseRepository.UserCartResponseLiveData
    val removeCartItemResponse get() = baseRepository.RemoveCartItemResponseLiveData


    fun getUserCart(userId: String){
        viewModelScope.launch {
            baseRepository.getUserCart(userId)
        }
    }

    fun removeCartItem(removeCartItemRequest: RemoveCartItemRequest){
        viewModelScope.launch {
            baseRepository.removeCartItem(removeCartItemRequest)
        }

    }


}