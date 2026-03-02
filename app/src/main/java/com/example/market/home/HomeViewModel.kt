package com.example.market.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.market.repository.BaseRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(private val baseRepository: BaseRepository): ViewModel(){



    val productCatResponse get() = baseRepository.productCatResponseLiveData
    val productListResponse get() = baseRepository.productListResponseLiveData

    val homeBannerResponse get() = baseRepository.homeBannerResponseLiveData
    fun productCat(){
        viewModelScope.launch {
            baseRepository.productCat()
        }

    }

    fun homeBanner(){
        viewModelScope.launch {
            baseRepository.homeBanner()
        }
    }



}