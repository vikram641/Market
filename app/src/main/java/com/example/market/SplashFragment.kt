package com.example.market

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.Animation
import android.view.animation.AnimationUtils
import androidx.appcompat.content.res.AppCompatResources
import androidx.fragment.app.Fragment
import com.example.market.Utils.TokenManager
import androidx.navigation.fragment.findNavController
import com.example.market.databinding.FragmentSplashBinding
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class SplashFragment : Fragment() {

    private var _binding: FragmentSplashBinding? = null
    private val binding get() = _binding!!


    @Inject
    lateinit var tokenManager : TokenManager

    private var currentIndex = 0

    private val images = listOf(
        R.drawable.rafiki,
        R.drawable.pana,
        R.drawable.rafik
    )

    private val titles = listOf(
        "Choose Products",
        "Make Payment",
        "Get Your Order"
    )

    private val descriptions = listOf(
        "Choose your favourite products easily.",
        "Make fast and secure payments.",
        "Get your order delivered quickly."
    )

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?

    ): View {
        _binding = FragmentSplashBinding.inflate(inflater, container, false)
        if(tokenManager.getToken()!= null){
            findNavController().navigate(R.id.action_splashFragment_to_dashboardFragment)
        }
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 👈 VERY IMPORTANT
        updateUI()

        binding.tvNext.setOnClickListener {
            if (currentIndex < 2) {
                playSlideAnimation()

                
            } else {
                onboardingDone()
                findNavController().navigate(R.id.loginFragment)
            }
        }

        binding.tvSkip.setOnClickListener {
            onboardingDone()
            findNavController().navigate(R.id.loginFragment)
        }
    }

    // -------------------------
    // Update UI
    // -------------------------
    private fun updateUI() = with(binding) {
        imgOnboarding.setImageResource(images[currentIndex])
        tvTitle.text = titles[currentIndex]
        tvDesc.text = descriptions[currentIndex]
        tvCount.text = "${currentIndex + 1}/3"

        updateDots()

        tvNext.text = if (currentIndex == 2) "Get Started" else "Next"
    }

    // -------------------------
    // Dots Indicator
    // -------------------------
    private fun updateDots() = with(binding) {
        dot1.background = AppCompatResources.getDrawable(
            requireContext(),
            if (currentIndex == 0) R.drawable.indicator_active else R.drawable.indicator_inactive
        )

        dot2.background = AppCompatResources.getDrawable(
            requireContext(),
            if (currentIndex == 1) R.drawable.indicator_active else R.drawable.indicator_inactive
        )

        dot3.background = AppCompatResources.getDrawable(
            requireContext(),
            if (currentIndex == 2) R.drawable.indicator_active else R.drawable.indicator_inactive
        )
    }

    // -------------------------
    // Save onboarding flag
    // -------------------------
    private fun onboardingDone() {
        requireContext()
            .getSharedPreferences("app_pref", Context.MODE_PRIVATE)
            .edit()
            .putBoolean("onboarding_done", true)
            .apply()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private fun playSlideAnimation() {
        val slideOut = AnimationUtils.loadAnimation(requireContext(), R.anim.slide_out_left)
        val slideIn = AnimationUtils.loadAnimation(requireContext(), R.anim.slide_in_right)

        // Views to animate
        val views = listOf(
            binding.imgOnboarding,
            binding.tvTitle,
            binding.tvDesc
        )

        views.forEach { it.startAnimation(slideOut) }

        slideOut.setAnimationListener(object : Animation.AnimationListener {
            override fun onAnimationStart(animation: Animation?) {}

            override fun onAnimationEnd(animation: Animation?) {
                currentIndex++
                updateUI()

                views.forEach { it.startAnimation(slideIn) }
            }

            override fun onAnimationRepeat(animation: Animation?) {}
        })
    }

}
