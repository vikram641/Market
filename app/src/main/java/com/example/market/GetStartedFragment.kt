package com.example.market

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.Animation
import android.view.animation.AnimationUtils
import androidx.navigation.fragment.findNavController
import com.example.market.Utils.TokenManager
import com.example.market.databinding.FragmentGetStartedBinding
import com.example.market.databinding.FragmentRegisterBinding
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class GetStartedFragment : Fragment() {

    private var _binding: FragmentGetStartedBinding? = null
    private val binding get() = _binding!!
    @Inject
    lateinit var tokenManager : TokenManager


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        _binding = FragmentGetStartedBinding.inflate(inflater, container, false)
//        if(tokenManager.getToken()!= null){
//            findNavController().navigate(R.id.action_registerFragment_to_dashboardFragment)
//        }
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnGetStarted.setOnClickListener {
            playSlideAnimation()

        }
    }

    private fun playSlideAnimation() {

        val slideOut = AnimationUtils.loadAnimation(requireContext(), R.anim.slide_out_left)

        binding.root.startAnimation(slideOut)

        slideOut.setAnimationListener(object : Animation.AnimationListener {

            override fun onAnimationStart(animation: Animation?) {
                // optional
            }

            override fun onAnimationEnd(animation: Animation?) {
                findNavController().navigate(
                    R.id.action_getStartedFragment_to_dashboardFragment
                )
            }

            override fun onAnimationRepeat(animation: Animation?) {}
        })
    }



}