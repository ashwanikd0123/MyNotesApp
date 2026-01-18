package com.example.mynotesapp.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.example.mynotesapp.R
import com.example.mynotesapp.databinding.FragmentAddNoteBinding
import com.example.mynotesapp.model.NotesRepository
import com.example.mynotesapp.viewmodel.NotesViewModel
import kotlin.getValue

class AddNoteFragment : Fragment() {

    val viewModel: NotesViewModel by activityViewModels { NotesViewModel.Factory(NotesRepository(requireContext())) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val binding = FragmentAddNoteBinding.inflate(inflater, container, false)

        binding.backButton.setOnClickListener {
            findNavController().navigate(R.id.action_addNoteFragment_to_homeFragment)
        }

        binding.addNoteButton.setOnClickListener {
            viewModel.addNote(binding.titleText.text.toString(), binding.descText.text.toString())
            findNavController().navigate(R.id.action_addNoteFragment_to_homeFragment)
        }

        return binding.root
    }
}