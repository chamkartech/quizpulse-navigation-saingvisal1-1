package com.example.quizpulse

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.example.quizpulse.databinding.FragmentQuizBinding

class QuizFragment : Fragment() {
    private var _binding: FragmentQuizBinding? = null
    private val binding get() = _binding!!
    private val args: QuizFragmentArgs by navArgs()
    private val questions = listOf(
        Question("What survives configuration changes?", listOf("ViewModel", "LiveData", "Fragment", "Activity"), 0),
        Question("Which class navigates between fragments?", listOf("NavController", "FragmentManager", "Intent", "Router"), 0),
        Question("Safe Args prevents which error at compile time?", listOf("Type mismatch", "NullPointerException", "Stack overflow", "Class cast"), 0)
    )
    private var current = 0; private var score = 0
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, state: Bundle?): View { _binding = FragmentQuizBinding.inflate(inflater, container, false); return binding.root }
    override fun onViewCreated(view: View, state: Bundle?) {
        binding.tvCategory.text = args.categoryName; showQuestion()
        binding.btnSubmit.setOnClickListener {
            val selected = binding.rgAnswers.checkedRadioButtonId
            if (selected == -1) return@setOnClickListener
            val answer = when (selected) { R.id.rb1 -> 0; R.id.rb2 -> 1; R.id.rb3 -> 2; else -> 3 }
            if (answer != questions[current].correct) {
                findNavController().navigate(
                    QuizFragmentDirections.actionQuizFragmentToQuizFailedFragment(score, questions.size)
                )
            }
            else { score++; current++; if (current == questions.size) findNavController().navigate(QuizFragmentDirections.actionQuizFragmentToQuizWonFragment(score, questions.size)) else showQuestion() }
        }
    }
    private fun showQuestion() { val q = questions[current]; binding.tvQuestion.text = q.text; binding.rb1.text=q.answers[0]; binding.rb2.text=q.answers[1]; binding.rb3.text=q.answers[2]; binding.rb4.text=q.answers[3]; binding.rgAnswers.clearCheck(); binding.tvProgress.text=getString(R.string.progress, current + 1, questions.size) }
    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}
data class Question(val text: String, val answers: List<String>, val correct: Int)
