package com.example.mynotesapp.fragments.homefragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.mynotesapp.R
import com.example.mynotesapp.databinding.FragmentHomeBinding
import com.example.mynotesapp.model.NotesRepository
import com.example.mynotesapp.viewmodel.NotesViewModel

class HomeFragment : Fragment() {

    val viewModel: NotesViewModel by activityViewModels { NotesViewModel.Factory(NotesRepository(requireContext())) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val binding = FragmentHomeBinding.inflate(inflater, container, false)

        binding.addNotMainButton.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_addNoteFragment)
        }

        binding.recView.adapter = RecViewAdapter()
            .submitList(viewModel.notes)
            .setOnNoteClicked {
                val bundle = Bundle().apply {
                    putInt("id", it.id)
                    putString("title", it.title)
                    putString("description", it.description)
                }
                findNavController().navigate(R.id.action_homeFragment_to_showNoteFragment, bundle)
            }
            .setOnNoteDeleted {
                viewModel.removeNote(it)
            }

        binding.recView.layoutManager = LinearLayoutManager(context, LinearLayoutManager.VERTICAL, false)

        viewModel.listUpdated.observe(viewLifecycleOwner) {
            (binding.recView.adapter as RecViewAdapter?)?.let {
                it.submitList(viewModel.notes)
            }
        }

        return binding.root
    }
}