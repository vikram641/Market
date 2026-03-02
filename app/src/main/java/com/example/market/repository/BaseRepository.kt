package com.example.market.repository

import android.adservices.adid.AdId
import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.market.Utils.Constants.TAG
import com.example.market.Utils.NetworkResult
import com.example.market.api.API
import com.example.market.models.AddToCartRequest
import com.example.market.models.AddToCartResponse
import com.example.market.models.Data
import com.example.market.models.DataX
import com.example.market.models.DataXX
import com.example.market.models.DataXXX
import com.example.market.models.DataXXXX
import com.example.market.models.DataXXXXX
import com.example.market.models.DataXXXXXX
import com.example.market.models.DataXXXXXXX
import com.example.market.models.Item
import com.example.market.models.ItemX
import com.example.market.models.ProductCatResponse
import com.example.market.models.ProductDetailResponse
import com.example.market.models.ProductListResponse
import com.example.market.models.RemoveCartItemRequest
import com.example.market.models.UserRequest
import com.example.market.models.UserResponce


import dagger.hilt.android.lifecycle.HiltViewModel
import okhttp3.MultipartBody
import org.json.JSONObject
import retrofit2.Response
import retrofit2.http.Multipart
import javax.inject.Inject


class BaseRepository @Inject constructor(private val api: API) {

    private val _userResponseLiveData = MutableLiveData<NetworkResult<UserResponce>>()
    val userResponseLiveData: LiveData<NetworkResult<UserResponce>>
        get() = _userResponseLiveData

    suspend fun registerUser(userRequest: UserRequest) {
        _userResponseLiveData.postValue(NetworkResult.Loading())
        val response = api.signup(userRequest)
        handleResponse(response, _userResponseLiveData)
    }

    suspend fun loginUser(userRequest: UserRequest) {
        _userResponseLiveData.postValue(NetworkResult.Loading())
        val response = api.signin(userRequest)
        handleResponse(response, _userResponseLiveData)
    }

    private val _productCatResponseLiveData = MutableLiveData<NetworkResult<List<Data>>>()
    val productCatResponseLiveData : LiveData<NetworkResult<List<Data>>>
        get() = _productCatResponseLiveData

    suspend fun productCat(){
        _productCatResponseLiveData.postValue(NetworkResult.Loading())

        try {
            val response = api.getProductCategories()

            if (response.isSuccessful && response.body() != null) {
                val notesList = response.body()?.data?: emptyList()
                _productCatResponseLiveData.postValue(NetworkResult.Success(notesList))
            } else if (response.errorBody() != null) {
                val errorObj = JSONObject(response.errorBody()!!.charStream().readText())
                _productCatResponseLiveData.postValue(NetworkResult.Error(errorObj.getString("message")))
            } else {
                _productCatResponseLiveData.postValue(NetworkResult.Error("Something went wrong"))
            }
        } catch (e: Exception) {
            e.printStackTrace()
            _productCatResponseLiveData.postValue(NetworkResult.Error("Network call failed: ${e.message}"))
        }
    }

    private val _productListResponseLiveData = MutableLiveData<NetworkResult<List<DataX>>>()
    val productListResponseLiveData : LiveData<NetworkResult<List<DataX>>>
        get() = _productListResponseLiveData

    suspend fun productList(catId: Int){
        _productListResponseLiveData.postValue(NetworkResult.Loading())
        try {
            val response = api.getProductList(catId)
//            Log.d(TAG, api.getProductList(catId).body().toString())

            if (response.isSuccessful && response.body() != null) {
                val productList = response.body()?.data?: emptyList()
                _productListResponseLiveData.postValue(NetworkResult.Success(productList))
            } else if (response.errorBody() != null) {
                val errorObj = JSONObject(response.errorBody()!!.charStream().readText())
                _productListResponseLiveData.postValue(NetworkResult.Error(errorObj.getString("message")))
            } else {
                _productListResponseLiveData.postValue(NetworkResult.Error("Something went wrong"))
            }
        } catch (e: Exception) {
            e.printStackTrace()
            _productListResponseLiveData.postValue(NetworkResult.Error("Network call failed: ${e.message}"))
        }

    }
    private val _productDetailResponseLiveData = MutableLiveData<NetworkResult<DataXX>>()
    val productDetailResponseLiveData : LiveData<NetworkResult<DataXX>>
        get() = _productDetailResponseLiveData

    suspend fun productDetail(productId: Int){
        _productDetailResponseLiveData.postValue(NetworkResult.Loading())
        try {
            val response = api.getProductDetail(productId)
//            Log.d(TAG, response.body().toString()+"tfytfytf")


            if (response.isSuccessful && response.body() != null) {
                val productDetail = response.body()!!.data
                _productDetailResponseLiveData.postValue(NetworkResult.Success(productDetail))
            } else if (response.errorBody() != null) {
                val errorObj = JSONObject(response.errorBody()!!.charStream().readText())
                _productDetailResponseLiveData.postValue(NetworkResult.Error(errorObj.getString("message")))
            } else {
                _productDetailResponseLiveData.postValue(NetworkResult.Error("Something went wrong"))
            }
        } catch (e: Exception) {
            e.printStackTrace()
            _productDetailResponseLiveData.postValue(NetworkResult.Error("Network call failed: ${e.message}"))
        }


    }


    // Carousel_home_banner


    private val _homeBannerResponseLiveData = MutableLiveData<NetworkResult<List<DataXXX>>>()
    val homeBannerResponseLiveData : LiveData<NetworkResult<List<DataXXX>>>
        get() = _homeBannerResponseLiveData

    suspend fun homeBanner(){
        _homeBannerResponseLiveData.postValue(NetworkResult.Loading())

        try {
            val response = api.getHomeBanners()

            if (response.isSuccessful && response.body() != null) {
                val BannerList = response.body()?.data?: emptyList()
                _homeBannerResponseLiveData.postValue(NetworkResult.Success(BannerList))
            } else if (response.errorBody() != null) {
                val errorObj = JSONObject(response.errorBody()!!.charStream().readText())
                _homeBannerResponseLiveData.postValue(NetworkResult.Error(errorObj.getString("message")))
            } else {
                _homeBannerResponseLiveData.postValue(NetworkResult.Error("Something went wrong"))
            }
        } catch (e: Exception) {
            e.printStackTrace()
            _homeBannerResponseLiveData.postValue(NetworkResult.Error("Network call failed: ${e.message}"))
        }

    }

    // add_to_cart

    private val _AddToCartResponseLiveData = MutableLiveData<NetworkResult<DataXXXX>>()
    val AddToCartResponseLiveData : LiveData<NetworkResult<DataXXXX>>
        get() = _AddToCartResponseLiveData


    suspend fun addToCart(addToCartRequest: AddToCartRequest){
        _AddToCartResponseLiveData.postValue(NetworkResult.Loading())

        try {
            val response = api.addToCart(addToCartRequest)

            if (response.isSuccessful && response.body() != null) {
                val BannerList = response.body()!!.data
                _AddToCartResponseLiveData.postValue(NetworkResult.Success(BannerList))
            } else if (response.errorBody() != null) {
                val errorObj = JSONObject(response.errorBody()!!.charStream().readText())
                _AddToCartResponseLiveData.postValue(NetworkResult.Error(errorObj.getString("message")))
            } else {
                _AddToCartResponseLiveData.postValue(NetworkResult.Error("Something went wrong"))
            }
        } catch (e: Exception) {
            e.printStackTrace()
            _AddToCartResponseLiveData.postValue(NetworkResult.Error("Network call failed: ${e.message}"))
        }


    }

    // Remove_item_from_cart

    private val _RemoveCartItemResponseLiveData = MutableLiveData<NetworkResult<DataXXXXX>>()
    val RemoveCartItemResponseLiveData : LiveData<NetworkResult<DataXXXXX>>
        get() = _RemoveCartItemResponseLiveData

    suspend fun removeCartItem(removeCartItemRequest: RemoveCartItemRequest){
        _RemoveCartItemResponseLiveData.postValue(NetworkResult.Loading())

        try {
            val response = api.removeCartItem(removeCartItemRequest)

            if (response.isSuccessful && response.body() != null) {
                val BannerList = response.body()!!.data
                _RemoveCartItemResponseLiveData.postValue(NetworkResult.Success(BannerList))
            } else if (response.errorBody() != null) {
                val errorObj = JSONObject(response.errorBody()!!.charStream().readText())
                _RemoveCartItemResponseLiveData.postValue(NetworkResult.Error(errorObj.getString("message")))
            } else {
                _RemoveCartItemResponseLiveData.postValue(NetworkResult.Error("Something went wrong"))
            }
        } catch (e: Exception) {
            e.printStackTrace()
            _RemoveCartItemResponseLiveData.postValue(NetworkResult.Error("Network call failed: ${e.message}"))
        }


    }

    private val _UserCartResponseLiveData = MutableLiveData<NetworkResult<DataXXXXXX>>()
    val UserCartResponseLiveData : LiveData<NetworkResult<DataXXXXXX>>
        get() = _UserCartResponseLiveData

    suspend fun getUserCart(userId:String){
        _UserCartResponseLiveData.postValue(NetworkResult.Loading())

        try {
            val response = api.getUserCart(userId)

            if (response.isSuccessful && response.body() != null) {
                val cartResponse = response.body()!!.data
                _UserCartResponseLiveData.postValue(NetworkResult.Success(cartResponse))
            } else if (response.errorBody() != null) {
                val errorObj = JSONObject(response.errorBody()!!.charStream().readText())
                _UserCartResponseLiveData.postValue(NetworkResult.Error(errorObj.getString("message")))
            } else {
                _UserCartResponseLiveData.postValue(NetworkResult.Error("Something went wrong"))
            }
        } catch (e: Exception) {
            e.printStackTrace()
            _UserCartResponseLiveData.postValue(NetworkResult.Error("Network call failed: ${e.message}"))
        }


    }

    private val _SongListResponseLiveData = MutableLiveData<NetworkResult<List<DataXXXXXXX>>>()
    val SongListResponseLiveData : LiveData<NetworkResult<List<DataXXXXXXX>>>
        get() = _SongListResponseLiveData

    suspend fun getSongList(){
        _SongListResponseLiveData.postValue(NetworkResult.Loading())

        try {
            val response = api.getSongList()

            if (response.isSuccessful && response.body() != null) {
                val BannerList = response.body()?.data?: emptyList()
                _SongListResponseLiveData.postValue(NetworkResult.Success(BannerList))
            } else if (response.errorBody() != null) {
                val errorObj = JSONObject(response.errorBody()!!.charStream().readText())
                _SongListResponseLiveData.postValue(NetworkResult.Error(errorObj.getString("message")))
            } else {
                _SongListResponseLiveData.postValue(NetworkResult.Error("Something went wrong"))
            }
        } catch (e: Exception) {
            e.printStackTrace()
            _SongListResponseLiveData.postValue(NetworkResult.Error("Network call failed: ${e.message}"))
        }


    }





//    suspend fun userdetail() {
//        _userResponseLiveData.postValue(NetworkResult.Loading())
//        val response = api.getUserdetails()
//        handleResponse(response, _userResponseLiveData)
//
//    }

//
//    private val _userProfileLiveData = MutableLiveData<NetworkResult<updateProfileResponse>>()
//    val userProfileLiveData: LiveData<NetworkResult<updateProfileResponse>>
//        get() = _userProfileLiveData
//
//    suspend fun profileUpdate(multipart: MultipartBody.Part) {
//        _userProfileLiveData.postValue(NetworkResult.Loading())
//        val response = api.updateProfile(multipart)
//        handleResponse(response,_userProfileLiveData)
//
//    }
//
//    private val _updateUserProfileLiveData = MutableLiveData<NetworkResult<UpdateUserdetailsResponse>>()
//    val updateUserProfileLiveData: LiveData<NetworkResult<UpdateUserdetailsResponse>>
//        get() = _updateUserProfileLiveData
//
//    suspend fun UserdeatilsUpdate(updateUserdeatilsRequest: UpdateUserdeatilsRequest) {
//        _updateUserProfileLiveData.postValue(NetworkResult.Loading())
//        val response = api.updateUserdetails(updateUserdeatilsRequest)
//        handleResponse(response,_updateUserProfileLiveData)
//
//    }
//    // Notes repo
//    private val _notesLiveData = MutableLiveData<NetworkResult<List<Note>>>()
//    val notesLiveData : LiveData<NetworkResult<List<Note>>>
//        get() = _notesLiveData
//
//    private val _statusLiveData = MutableLiveData<NetworkResult<String>>()
//    val statusLiveData:  LiveData<NetworkResult<String>>
//        get()  = _statusLiveData
//
//
//    suspend fun getNotes(){
//        _notesLiveData.postValue((NetworkResult.Loading()))
//        try {
//            val response = api.getNotes()
//            if (response.isSuccessful && response.body() != null) {
//                val notesList = response.body()?.notes?: emptyList()
//                _notesLiveData.postValue(NetworkResult.Success(notesList))
//            } else if (response.errorBody() != null) {
//                val errorObj = JSONObject(response.errorBody()!!.charStream().readText())
//                _statusLiveData.postValue(NetworkResult.Error(errorObj.getString("message")))
//            } else {
//                _statusLiveData.postValue(NetworkResult.Error("Something went wrong"))
//            }
//        } catch (e: Exception) {
//            e.printStackTrace()
//            _statusLiveData.postValue(NetworkResult.Error("Network call failed: ${e.message}"))
//        }
//    }
//
//    suspend fun createNote(noteRequest: NoteRequest){
//        _notesLiveData.postValue(NetworkResult.Loading())
//        val response = api.createNote(noteRequest)
//        if(response.isSuccessful && response.body() != null){
//            _statusLiveData.postValue(NetworkResult.Success(response.body()!!.message))
//        }
//        else if(response.errorBody()!= null){
//            val errorObj = JSONObject(response.errorBody()!!.charStream().readText())
//            _notesLiveData.postValue(NetworkResult.Error(errorObj.getString("massage")))
//        }
//        else{
//            _notesLiveData.postValue(NetworkResult.Error("Something went wrong"))
//        }
//
//
//
//    }
//
//    suspend fun updateNote(noteId: String, noteRequest: NoteRequest){
//        _statusLiveData.postValue(NetworkResult.Loading())
//        val response = api.updateNote(noteId , noteRequest)
//        if(response.isSuccessful && response.body() != null){
//            _statusLiveData.postValue(NetworkResult.Success(response.body()!!.message))
//        }
//        else if(response.errorBody()!= null){
//            val errorObj = JSONObject(response.errorBody()!!.charStream().readText())
//            _notesLiveData.postValue(NetworkResult.Error(errorObj.getString("massage")))
//        }
//        else{
//            _notesLiveData.postValue(NetworkResult.Error("Something went wrong"))
//        }
//
//
//    }
//
//
//
//    suspend fun deleteNote(noteId: String){
//        _statusLiveData.postValue((NetworkResult.Loading()))
//        try {
//            val response = api.deleteNote(noteId)
//
//            if (response.isSuccessful && response.body() != null) {
//                _statusLiveData.postValue(NetworkResult.Success(response.body()!!.message))
//            } else if (response.errorBody() != null) {
//                val errorObj = JSONObject(response.errorBody()!!.charStream().readText())
//                _statusLiveData.postValue(NetworkResult.Error(errorObj.getString("message")))
//            } else {
//                _statusLiveData.postValue(NetworkResult.Error("Something went wrong"))
//            }
//        } catch (e: Exception) {
//            e.printStackTrace()
//            _statusLiveData.postValue(NetworkResult.Error("Network call failed: ${e.message}"))
//        }
//    }



    private fun <T> handleResponse(response: Response<T>, liveData: MutableLiveData<NetworkResult<T>>){
        try {
            if (response.isSuccessful && response.body() != null) {
                liveData.postValue(NetworkResult.Success(response.body()!!))
            }
            else if (response.errorBody() != null) {
                val errorObj = JSONObject(response.errorBody()!!.charStream().readText())
                Log.d(TAG, errorObj.toString())
                liveData.postValue(NetworkResult.Error(errorObj.getString("massage")))
                //            Log.d(TAG,_userResponseLiveData.postValue(NetworkResult.Error(errorObj.getString("massage"))).toString()
            } else {
                liveData.postValue(NetworkResult.Loading())
            }

        } catch (e: Exception) {
            e.printStackTrace()
            liveData.postValue(NetworkResult.Error("Network call failed: ${e.message}"))
        }

    }






}
