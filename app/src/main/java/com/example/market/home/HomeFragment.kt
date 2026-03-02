package com.example.market.home

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.lifecycle.Observer
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.StaggeredGridLayoutManager
import com.example.market.R
import com.example.market.Utils.NetworkResult
import com.example.market.databinding.FragmentHomeBinding
import com.example.market.models.Data
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import kotlinx.coroutines.time.delay

@AndroidEntryPoint
class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private lateinit var categoryAdapter: CategoryAdapter
    private lateinit var bannerAdapter: BannerAdapter
    private val homeViewModel by viewModels<HomeViewModel>()



    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)



        // ✅ Initialize adapter first
        categoryAdapter = CategoryAdapter { category ->
            // handle category click if needed
            Toast.makeText(requireContext(), category.cat_name, Toast.LENGTH_SHORT).show()


        }
        bannerAdapter = BannerAdapter{ banner ->
            Toast.makeText(requireContext(), banner.id, Toast.LENGTH_SHORT).show()

        }

        // ✅ Setup RecyclerView
        categoryAdapter = CategoryAdapter(::onProductClick)
        binding.rvCategories.apply {
//            layoutManager = StaggeredGridLayoutManager(6, StaggeredGridLayoutManager.VERTICAL)
            layoutManager = LinearLayoutManager(requireContext(),LinearLayoutManager.HORIZONTAL, false)
            adapter = categoryAdapter
        }
        binding.ivBanner.apply {
            layoutManager = LinearLayoutManager(requireContext(),LinearLayoutManager.HORIZONTAL, false)
            adapter = bannerAdapter

        }

        // ✅ Observe data
        bindObservers()


        // ✅ Call API
        homeViewModel.productCat()
        homeViewModel.homeBanner()



    }
    private fun showLoading(show: Boolean) {
        if (show) {
            binding.loaderLayout.visibility = View.VISIBLE
            binding.lottieProgress.playAnimation()
        } else {
            binding.lottieProgress.cancelAnimation()
            binding.loaderLayout.visibility = View.GONE
        }
    }
    private fun bindObservers() {
        homeViewModel.homeBannerResponse.observe(viewLifecycleOwner, Observer{
            when(it){
                is NetworkResult.Success ->{
                    viewLifecycleOwner.lifecycleScope.launch {
                        kotlinx.coroutines.delay(2000)
//                        showLoading(false)
                        val data = it.data
                        if(!data.isNullOrEmpty()){
                            bannerAdapter.submitList(data)





                        }

                    }



                }
                is NetworkResult.Error ->{

                }
                is NetworkResult.Loading ->{
                    showLoading(true)


                }
            }
        })
        homeViewModel.productCatResponse.observe(viewLifecycleOwner, Observer {
//            binding.progressBar.isVisible = false
            when (it){
                is NetworkResult.Success -> {
                    viewLifecycleOwner.lifecycleScope.launch {
                        kotlinx.coroutines.delay(2000)
                        showLoading(false)
                        val data = it.data
                        if (!data.isNullOrEmpty()) {
                            categoryAdapter.submitList(data)
                            binding.rvCategories.visibility = View.VISIBLE
                        } else {
                            binding.rvCategories.visibility = View.GONE
                        }
                    }



                }
                is NetworkResult.Error -> {
//                    binding.txtError.text = it.massage
//                    Log.d(TAG,it.massage.toString())

                }
                is NetworkResult.Loading -> {
//                   showLoading(true)
//                    binding.progressBar.isVisible = true

                }

                else -> {}
            }
        })
    }

    private fun onProductClick(data: Data? = null) {


        data?.let {
            val bundle = Bundle().apply {
                putInt("cat_id", it.id)   // or putInt("cat_id", it.id) if it’s Int
            }

            findNavController().navigate(R.id.action_dashboardFragment_to_productFragment, bundle)
        }



    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }




}