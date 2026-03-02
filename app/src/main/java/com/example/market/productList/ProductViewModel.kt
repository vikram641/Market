package com.example.market.productList

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.market.models.AddToCartRequest
import com.example.market.repository.BaseRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject
@HiltViewModel
class ProductViewModel @Inject constructor(private val baseRepository: BaseRepository):ViewModel(){

    val productListResponse get() = baseRepository.productListResponseLiveData



    fun productList(catId: Int){
        viewModelScope.launch {
            baseRepository.productList(catId)
        }
    }


}