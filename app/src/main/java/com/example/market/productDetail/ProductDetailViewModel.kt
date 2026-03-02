package com.example.market.productDetail

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.market.models.AddToCartRequest
import com.example.market.repository.BaseRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject
@HiltViewModel
class ProductDetailViewModel @Inject constructor(private val baseRepository: BaseRepository): ViewModel(){

    val productDetailResponse get() = baseRepository.productDetailResponseLiveData
    private val _title = MutableLiveData<String>()
    val title : LiveData<String> = _title

    private val _price = MutableLiveData<String>()
    val price : LiveData<String> = _price

    private val _product_id = MutableLiveData<String>()
    val product_id : LiveData<String> = _product_id


    val addToCartResponse get() = baseRepository.AddToCartResponseLiveData

    init {
        // ✅ automatically observe hoga jab ViewModel banega
        observeProfileUpdateResponse()
    }



    fun productDetail(productId: Int){
        viewModelScope.launch {
            baseRepository.productDetail(productId)
        }
    }
    fun addToCart(addToCartRequest: AddToCartRequest){
        viewModelScope.launch {
            baseRepository.addToCart(addToCartRequest)
        }
    }

    fun observeProfileUpdateResponse() {
        productDetailResponse.observeForever { response ->
            response?.data?.let { data ->
                _title.postValue(data.title)
                _price.postValue(data.price.toString())
                _product_id.postValue(data.product_id.toString())
            }
        }
    }
}