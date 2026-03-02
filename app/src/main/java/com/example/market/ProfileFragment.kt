package com.example.market

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.example.market.Utils.TokenManager
import com.example.market.databinding.FragmentProductBinding
import com.example.market.databinding.FragmentProfileBinding
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject


@AndroidEntryPoint
class ProfileFragment : Fragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!

    @Inject
    lateinit var tokenManager : TokenManager




    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)

        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

//        binding.setting.setOnClickListener {
//            findNavController().navigate(R.id.action_profileFragment_to_settingFragment)
//        }
        binding.btnSignOut.setOnClickListener {
            tokenManager.clearSession()
//            findNavController().popBackStack()
            findNavController().navigate(R.id.action_profileFragment_to_loginFragment)

        }
    }




}