package com.example.mynotesapp.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.example.mynotesapp.R
import com.example.mynotesapp.databinding.FragmentShowNoteBinding
import com.example.mynotesapp.model.Note
import com.example.mynotesapp.model.NotesRepository
import com.example.mynotesapp.viewmodel.NotesViewModel
import kotlin.getValue

class ShowNoteFragment : Fragment() {

    val viewModel: NotesViewModel by activityViewModels { NotesViewModel.Factory(NotesRepository(requireContext())) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val binding = FragmentShowNoteBinding.inflate(inflater, container, false)

        val id = arguments?.getInt("id")
        val title = arguments?.getString("title")
        val description = arguments?.getString("description")

        title?.let {
            binding.noteTitleText.text = it
        }

        description?.let {
            binding.noteDescTextView.text = it
        }

        binding.backButton.setOnClickListener {
            findNavController().navigate(R.id.action_showNoteFragment_to_homeFragment)
        }

        binding.deletNoteButton.setOnClickListener {
            id?.let { it ->
                title?.let { it1 ->
                    description?.let { it2 ->
                        viewModel.removeNote(Note(it, it1, it2))
                    }
                }
            }
            findNavController().navigate(R.id.action_showNoteFragment_to_homeFragment)
        }

        return binding.root
    }
}