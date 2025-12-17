package com.example.skillbox_hw_quiz.ui.main


import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Shader
import android.os.Bundle
import android.transition.Explode
import android.transition.Slide
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.addCallback
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.skillbox_hw_quiz.R
import com.example.skillbox_hw_quiz.databinding.MainFragmentBinding

class MainFragment : Fragment() {
    private var _binding: MainFragmentBinding? = null
    private val binding get() = _binding!!

    private lateinit var viewModel: MainViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = MainFragmentBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // добавляем анимацию с помощью Transition Api программно
        enterTransition = Explode().apply {
            duration = 500
        }
        exitTransition = Slide(Gravity.START).apply {
            duration = 500
        }

        // задаем градиент через класс Shader
        val textShader = LinearGradient(
            0f,
            0f,
            binding.message.paint.measureText(binding.message.text.toString()),
            binding.message.textSize,
            intArrayOf(Color.GREEN, Color.MAGENTA, Color.CYAN),
            null,
            Shader.TileMode.CLAMP
        )
        binding.message.paint.shader = textShader
        binding.message.invalidate()

        binding.buttonHello.setOnClickListener {
            findNavController().navigate(R.id.action_mainFragment_to_questionFragment)
        }

        requireActivity().onBackPressedDispatcher.addCallback(viewLifecycleOwner) {
            requireActivity().finish()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}