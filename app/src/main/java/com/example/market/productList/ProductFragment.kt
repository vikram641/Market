package com.example.market.productList

import android.os.Bundle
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
import com.example.market.databinding.FragmentProductBinding
import com.example.market.home.CategoryAdapter
import com.example.market.models.Data
import com.example.market.models.DataX
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class ProductFragment : Fragment() {
    private var _binding: FragmentProductBinding? = null
    private val binding get() = _binding!!
    private lateinit var productListAdapter: ProductListAdapter

    private val productViewModel by viewModels<ProductViewModel>()




    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        _binding = FragmentProductBinding.inflate(inflater, container, false)
        productListAdapter = ProductListAdapter(::onListItemClick)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        productListAdapter = ProductListAdapter(::onListItemClick)
//        productListAdapter = ProductListAdapter { list ->
//            // handle category click if needed
//            Toast.makeText(requireContext(), list.title, Toast.LENGTH_SHORT).show()
//        }

        // ✅ Setup RecyclerView
        binding.categoryRecyclerView.apply {
            layoutManager = StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL)
            adapter = productListAdapter
        }
        binding.imageView.setOnClickListener {

            findNavController().navigate(R.id.action_productFragment_to_dashboardFragment)
        }

        val catId = arguments?.getInt("cat_id") ?: 0 // default = 0
        Log.d(TAG, catId.toString())
        productViewModel.productList(catId)





//        productViewModel.productList(catId = 10)


        bindObservers()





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
        productViewModel.productListResponse.observe(viewLifecycleOwner, Observer {
//            binding.progressBar.isVisible = false
            when (it) {
                is NetworkResult.Success -> {
                    viewLifecycleOwner.lifecycleScope.launch {
                        kotlinx.coroutines.delay(2000)
                        showLoading(false)
                        val data = it.data
                        if (!data.isNullOrEmpty()) {
                            productListAdapter.submitList(data)
                            binding.categoryRecyclerView.visibility = View.VISIBLE
                        } else {
                            binding.categoryRecyclerView.visibility = View.GONE
                        }

                    }


                }

                is NetworkResult.Error -> {
//                    binding.txtError.text = it.massage
//                    Log.d(TAG,it.massage.toString())

                }

                is NetworkResult.Loading -> {
                     showLoading(true)
//                    binding.progressBar.isVisible = true

                }

                else -> {}
            }
        })
    }

    private fun onListItemClick(data: DataX? = null) {


        data?.let {
            val bundle = Bundle().apply {
                putInt("product_id", it.id)   // or putInt("cat_id", it.id) if it’s Int
            }

            findNavController().navigate(R.id.action_productFragment_to_productDetailFragment, bundle)
        }

    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }





}