package com.example.market

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.NavOptions
import androidx.navigation.fragment.findNavController
import com.example.market.databinding.FragmentDashboardBinding
import com.example.market.databinding.FragmentRegisterBinding
import com.example.market.home.HomeFragment


class DashboardFragment : Fragment() {
    private var _binding: FragmentDashboardBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        _binding = FragmentDashboardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        if (savedInstanceState == null) {
            loadChildFragment(HomeFragment())
        }


        binding.bottomNavigationView.setOnItemSelectedListener { item ->
            when (item.itemId) {

                R.id.nav_home -> {
                    loadChildFragment(HomeFragment(), isForward = false)
                    true
                }

                R.id.nav_account -> {
                    loadChildFragment(ProfileFragment(), isForward = true)
                    true
                }
                R.id.nav_gostore -> {
                    loadChildFragment(MusicScreenFragment(), isForward = true)
                    true
                }
                R.id.nav_help ->{
                    loadChildFragment(GoogleMapsFragment(), isForward = true)
                    true
                }

                else -> false
            }



//                R.id.nav_profile -> {
//                    // Load ProfileFragment
//                    loadFragment(ProfileFragment())
//                    true
//                }

//                R.id.nav_cart -> {
//                    // Load CartFragment
//                    loadFragment(CartFragment())
//                    true
//                }


            }
        }

    private fun loadChildFragment(fragment: Fragment, isForward: Boolean = true) {
        val transaction = childFragmentManager.beginTransaction()

        if (isForward) {
            transaction.setCustomAnimations(
                R.anim.slide_in_right,
                R.anim.slide_out_left
            )
        } else {
            transaction.setCustomAnimations(
                R.anim.slide_in_left,
                R.anim.slide_out_right
            )
        }

        transaction.replace(R.id.dashboardContainer, fragment)
        transaction.commit()
    }





}











