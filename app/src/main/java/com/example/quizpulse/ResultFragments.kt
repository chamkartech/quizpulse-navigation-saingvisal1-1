package com.example.quizpulse

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.example.quizpulse.databinding.FragmentQuizFailedBinding
import com.example.quizpulse.databinding.FragmentQuizWonBinding

class QuizWonFragment : Fragment() {
    private var _binding: FragmentQuizWonBinding? = null; private val binding get() = _binding!!
    private val args: QuizWonFragmentArgs by navArgs()
    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?): View { _binding=FragmentQuizWonBinding.inflate(i,c,false); return binding.root }
    override fun onViewCreated(v: View, s: Bundle?) { binding.tvScore.text=getString(R.string.score, args.score, args.total); binding.btnPlayAgain.setOnClickListener { findNavController().navigate(QuizWonFragmentDirections.actionQuizWonFragmentToHomeFragment()) } }
    override fun onDestroyView() { super.onDestroyView(); _binding=null }
}
class QuizFailedFragment : Fragment() {
    private var _binding: FragmentQuizFailedBinding? = null; private val binding get() = _binding!!
    private val args: QuizFailedFragmentArgs by navArgs()
    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?): View { _binding=FragmentQuizFailedBinding.inflate(i,c,false); return binding.root }
    override fun onViewCreated(v: View, s: Bundle?) {
        binding.tvScore.text = getString(R.string.score, args.score, args.total)
        binding.btnTryAgain.setOnClickListener { findNavController().navigate(QuizFailedFragmentDirections.actionQuizFailedFragmentToHomeFragment()) }
    }
    override fun onDestroyView() { super.onDestroyView(); _binding=null }
}
