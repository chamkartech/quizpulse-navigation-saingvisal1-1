package com.example.quizpulse

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.quizpulse.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, state: Bundle?): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false); return binding.root
    }
    override fun onViewCreated(view: View, state: Bundle?) {
        binding.btnStartQuiz.setOnClickListener {
            val category = when (binding.rgCategory.checkedRadioButtonId) {
                R.id.rbKotlin -> "Kotlin"; R.id.rbGeneral -> "General"; else -> "Android"
            }
            findNavController().navigate(HomeFragmentDirections.actionHomeFragmentToQuizFragment(category))
        }
    }
    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}
