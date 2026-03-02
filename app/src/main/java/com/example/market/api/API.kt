package com.example.market.api


import com.example.market.models.AddToCartRequest
import com.example.market.models.AddToCartResponse
import com.example.market.models.Data
import com.example.market.models.GetSongListResponse
import com.example.market.models.GetUserCartResponse
import com.example.market.models.HomeBannerResponse
import com.example.market.models.ProductCatResponse
import com.example.market.models.ProductDetailResponse
import com.example.market.models.ProductListResponse
import com.example.market.models.RemoveCartItemRequest
import com.example.market.models.RemoveCartItemResponse
import com.example.market.models.UserRequest
import com.example.market.models.UserResponce
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface API {

    @POST("users/signup")
    suspend fun signup(@Body userRequest: UserRequest): Response<UserResponce>

    @POST("users/signin")
    suspend fun signin(@Body userRequest: UserRequest): Response<UserResponce>

    @GET("products/product-category")
    suspend fun getProductCategories():Response<ProductCatResponse>


    @GET("products/product-list")
    suspend fun getProductList(@Query("cat_id") catId: Int): Response<ProductListResponse>

    //val response = api.getProductList(catId = 10)

    @GET("products/product-detail")
    suspend fun getProductDetail(@Query("product_id") productId: Int):Response<ProductDetailResponse>

    @GET("home/home-banners")
    suspend fun getHomeBanners():Response<HomeBannerResponse>

    @POST("api/cart/add_to_cart")
    suspend fun addToCart(@Body addToCartRequest: AddToCartRequest) : Response<AddToCartResponse>

    @POST("api/cart/remove_item_from_cart")
    suspend fun removeCartItem(@Body removeCartItemRequest: RemoveCartItemRequest): Response<RemoveCartItemResponse>

    @GET("api/cart/get_user_cart/{user_id}")
    suspend fun getUserCart(@Path("user_id") userId: String): Response<GetUserCartResponse>

    @GET("products/audio-list")
    suspend fun getSongList():Response<GetSongListResponse>

}