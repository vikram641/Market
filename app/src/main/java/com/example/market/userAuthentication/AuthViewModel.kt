package com.example.market.userAuthentication

import android.text.TextUtils
import android.util.Log
import android.util.Patterns
import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.market.Utils.Constants.TAG
import com.example.market.Utils.NetworkResult
import com.example.market.Utils.TokenManager

import com.example.market.models.UserRequest
import com.example.market.models.UserResponce
import com.example.market.repository.BaseRepository


import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(private val baseRepository: BaseRepository, private val tokenManager: TokenManager): ViewModel() {

     val userResponseLiveDate : LiveData<NetworkResult<UserResponce>>
    get() = baseRepository.userResponseLiveData

    fun registerUser(userRequest: UserRequest){
        val job = viewModelScope.launch {
            val result = baseRepository.registerUser(userRequest)

        }
        Log.d(TAG, job.toString())

    }
    fun loginUser(userRequest: UserRequest){
        viewModelScope.launch {
            baseRepository.loginUser(userRequest)

        }
    }
//    fun userdeatil(){
//        viewModelScope.launch {
//            baseRepository.userdetail()
//        }
//    }
    fun logout() {
        tokenManager.clearSession()
    }



    fun validateCredentials (username : String, password: String,email : String , isLogin:Boolean): Pair<Boolean,String> {
//        var result = Pair(true,"")
//        if((!isLogin && TextUtils.isEmpty(username)) || TextUtils.isEmpty(password) || TextUtils.isEmpty(email)){
//            result = Pair(false, "please provide Credentials")
//        }
//        else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()){
//            result = Pair(false, "Please provide valid email")
//
//        }
//        else if(password.length <= 5 ){
//            result = Pair(false, "Please length should be greatar then 5")
//        }
//        return result
//        fun String.isValidEmail():Boolean{
//            return this.contains("@")
//        }



        return when{
            (!isLogin && TextUtils.isEmpty(username)) || TextUtils.isEmpty(password) || TextUtils.isEmpty(email) ->{
                Pair(false, "please provide Credentials")
            }
//            !email.isValidEmail() -> Pair(false, "Please provide valid email")

            !Patterns.EMAIL_ADDRESS.matcher(email).matches() -> {
                Pair(false, "Please provide valid email")
            }
            password.length <= 5 -> {
                Pair(false, "Please length should be greatar then 5")
            }
            else->{
                Pair(true,"")
            }


        }



    }
    fun String.isValidEmail():Boolean{
        return this.contains("@")
    }



}