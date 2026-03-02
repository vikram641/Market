package com.example.market.productDetail

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Observer
import androidx.navigation.fragment.findNavController
import coil.load
import com.example.market.R

import com.example.market.Utils.Constants.TAG
import com.example.market.Utils.NetworkResult
import com.example.market.Utils.TokenManager
import com.example.market.databinding.FragmentProductBinding
import com.example.market.databinding.FragmentProductDetailBinding
import com.example.market.models.DataXX
import com.example.market.productList.ProductListAdapter
import com.example.market.productList.ProductViewModel
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject
import android.util.Base64
import androidx.lifecycle.lifecycleScope
import com.example.market.models.AddToCartRequest
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.json.JSONObject
import kotlin.concurrent.timer

@AndroidEntryPoint
class ProductDetailFragment : Fragment() {

    private var _binding: FragmentProductDetailBinding? = null
    private val binding get() = _binding!!
    private lateinit var productDetailAdapter: ProductDetailAdapter
    @Inject
    lateinit var tokenManager: TokenManager

    private val productDetailViewModel by viewModels<ProductDetailViewModel>()
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        _binding = FragmentProductDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val productId = arguments?.getInt("product_id") ?: 1 // default = 0

        productDetailViewModel.productDetail(productId)
        binding.topAppBar.setNavigationOnClickListener {
            findNavController().navigateUp()
        }

        binding.btnAddToCart.setOnClickListener {

            productDetailViewModel.addToCart(addToCartRequest())
            viewLifecycleOwner.lifecycleScope.launch {
                // Optional: show a success Lottie animation or toast
                delay(200)  // Wait for 200ms
                findNavController().navigate(R.id.action_productDetailFragment_to_myCartFragment)
            }


        }

        binding.btnBuyNow.setOnClickListener {
            findNavController().navigate(R.id.action_productDetailFragment_to_myCartFragment)
        }





        
//        binding.topAppBar.setOnMenuItemClickListener{item->
//            when (item.itemId) {
//                R.id. -> {
//                    Toast.makeText(requireContext(), "Search clicked", Toast.LENGTH_SHORT).show()
//                    true
//                }
//
//                else -> false
//            }
//        }



        bindObservers()
    }
    private fun addToCartRequest(): AddToCartRequest {
//        val username = "dgd"
        val token = tokenManager.getToken().toString()
        val payload = decodeJwt(token)
        val userId = payload?.optString("id")
        val name = productDetailViewModel.title.value ?: ""
        val price = productDetailViewModel.price.value ?: ""
        val product_id = productDetailViewModel.product_id.value ?: ""
        val quantity = 1
        val user_id  = userId.toString()
        return  AddToCartRequest(name, price, product_id, quantity, user_id)
    }
    private fun bindObservers() {
        productDetailViewModel.addToCartResponse.observe(viewLifecycleOwner, Observer {
            when (it){
                is NetworkResult.Success->{

                }
                is NetworkResult.Loading->{


                }
                is NetworkResult.Error->{

                }
            }
        })
        productDetailViewModel.productDetailResponse.observe(viewLifecycleOwner, Observer {
//            binding.progressBar.isVisible = false
            when (it) {
                is NetworkResult.Success -> {

                    val product = it.data

                    product?.let {
//                         Bind product info to views
                        binding.productName.text = it.title
                        binding.productPrice.text = "₹${it.price}"
                        binding.productDescription.text = it.description
                        binding.reviewCount.text = it.rating.count.toString()


                        binding.productImage.load(it.image) {
                            crossfade(true)
                            placeholder(R.drawable.img_2)
                            error(R.drawable.img_2)
                        }
                    }



                }

                is NetworkResult.Error -> {
//                    binding.txtError.text = it.massage
//                    Log.d(TAG,it.massage.toString())

                }

                is NetworkResult.Loading -> {
//                    binding.progressBar.isVisible = true

                }

                else -> {}
            }
        })
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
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

}