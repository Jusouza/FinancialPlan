package com.example.financialPlan

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.financialplan.R
import com.example.financialplan.databinding.FragmentHomeBinding
import com.example.financialplan.databinding.FragmentListBinding

class ListFragment : Fragment() {
    private var _binding: FragmentListBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentListBinding.inflate(inflater, container,false)
        return binding.root

    }

    companion object{
        const val OPEN_BOTTOM_SHEET =  "openCategorySheet"
    }
}