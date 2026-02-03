package com.mouredev.horoscopeapp.ui.palmistry

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.mouredev.horoscopeapp.R
import com.mouredev.horoscopeapp.databinding.FragmentHoroscopeBinding
import com.mouredev.horoscopeapp.databinding.FragmentLuckBinding
import com.mouredev.horoscopeapp.databinding.FragmentPalmistryBinding

class PalmistryFragment : Fragment() {

    private var _binding: FragmentPalmistryBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPalmistryBinding.inflate(layoutInflater, container, false)
        return binding.root
    }
}

