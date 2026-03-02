package com.example.market.cart

import android.os.Bundle
import android.util.Base64
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.lifecycle.Observer
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.StaggeredGridLayoutManager
import com.example.market.R
import com.example.market.Utils.Constants.TAG
import com.example.market.Utils.NetworkResult
import com.example.market.Utils.TokenManager
import com.example.market.databinding.FragmentMyCartBinding
import com.example.market.home.BannerAdapter
import com.example.market.home.CategoryAdapter
import com.example.market.models.RemoveCartItemRequest
import com.example.market.productDetail.ProductDetailViewModel
import com.example.market.productList.ProductListAdapter
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.json.JSONObject
import javax.inject.Inject

@AndroidEntryPoint
class MyCartFragment : Fragment() {

    private var _binding: FragmentMyCartBinding? = null
    private val binding get() = _binding!!
    private lateinit var cartAdapter: CartAdapter

    @Inject
    lateinit var tokenManager: TokenManager

    private val userCartViewModel by viewModels<UserCartViewModel>()



    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        _binding = FragmentMyCartBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val token = tokenManager.getToken().toString()
        val payload = decodeJwt(token)
        Log.d(TAG, payload.toString())
        val userId = payload?.optString("id")


        cartAdapter = CartAdapter { cart ->

            userCartViewModel.removeCartItem(removeCartItemRequest = RemoveCartItemRequest(cart.product_id, userId.toString()))


        }

        binding.rvCartItems.apply {
            layoutManager = StaggeredGridLayoutManager(1, StaggeredGridLayoutManager.VERTICAL)
            adapter = cartAdapter
        }




        userCartViewModel.getUserCart(userId = userId.toString())


//        binding.btnCheckout.setOnClickListener {
//            findNavController().navigate(R.id.action_myCartFragment_to_checkOutFragment)
//        }


        bindObservers()


    }

    fun decodeJwt(token: String): JSONObject? {
        return try {
            val parts = token.split(".")
            if (parts.size != 3) {
                null
            } else {
                val payload = parts[1]
                val decodedBytes = Base64.decode(payload, Base64.URL_SAFE)
                val decodedString = String(decodedBytes, Charsets.UTF_8)
                JSONObject(decodedString)
            }
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    private fun showLoading(show: Boolean) {
        if (show) {
            binding.loadingOverlay.visibility = View.VISIBLE
            binding.lottieProgress.playAnimation()
        } else {
            binding.lottieProgress.cancelAnimation()
            binding.loadingOverlay.visibility = View.GONE
        }
    }


    private fun bindObservers() {
        userCartViewModel.removeCartItemResponse.observe(viewLifecycleOwner, Observer{
            when(it){
                is NetworkResult.Success -> {
                    val token = tokenManager.getToken().toString()
                    val payload = decodeJwt(token)
                    Log.d(TAG, payload.toString())
                    val userId = payload?.optString("id")
                    userCartViewModel.getUserCart(userId = userId.toString())
                    val data = it.data

                    if(data?.items.isNullOrEmpty()){
                        findNavController().navigateUp()
                    }

                }
                is NetworkResult.Loading ->{

                }
                is NetworkResult.Error -> {

                }
            }
        })
        userCartViewModel.getUserCartResponse.observe(viewLifecycleOwner, Observer {
            when(it){
                is NetworkResult.Success ->{
                    viewLifecycleOwner.lifecycleScope.launch {
                        delay(2000)
                        showLoading(false)
                        val data = it.data
                        if (data != null) {
                            val bundle = Bundle().apply {
                                putParcelable("total", it.data)
                            }

                            binding.btnCheckout.setOnClickListener {
                                findNavController().navigate(
                                    R.id.action_myCartFragment_to_checkOutFragment,
                                    bundle
                                )

                            }


                        }
                        if (data != null && data.items.isNotEmpty()) {
                            // Set items to adapter
                            cartAdapter.submitList(data.items)

                            // Set total
                            binding.tvTotalAmount.text = "₹${data.total}"

                            // Optional: show/hide views
//                        binding.recyclerViewCart.visibility = View.VISIBLE
                        } else {
//                        binding.recyclerViewCart.visibility = View.GONE
                        }
                    }

                }
                is NetworkResult.Loading ->{
                    showLoading(true)

                }
                is NetworkResult.Error ->{

                }
            }

        })
}






}