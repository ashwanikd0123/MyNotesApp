package com.example.mynotesapp.fragments.homefragment

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.mynotesapp.databinding.RecViewItemBinding
import com.example.mynotesapp.model.Note

class RecViewAdapter : RecyclerView.Adapter<RecViewAdapter.ViewHolder>() {
    private var notes = mutableListOf<Note>()

    private var onNoteClicked: ((Note) -> Unit)? = null

    fun addNote(note: Note) {
        notes.add(note)
        notifyItemInserted(notes.size - 1)
    }

    fun deleteNote(note: Note) {
        val index = notes.indexOf(note)
        notes.removeAt(index)
        notifyItemRemoved(index)
    }

    fun submitList(notes: List<Note>) : RecViewAdapter {
        this.notes = notes.toMutableList()
        notifyDataSetChanged()
        return this
    }

    fun setOnNoteClicked(onClicked: (Note) -> Unit) : RecViewAdapter {
        this.onNoteClicked = onClicked
        return this
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val binding = RecViewItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return RecViewAdapter.ViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        (holder.binding as RecViewItemBinding).let {
            it.titleText.text = notes[position].title
            it.root.setOnClickListener {
                onNoteClicked?.invoke(notes[position])
            }
        }
    }

    override fun getItemCount(): Int = notes.count()

    class ViewHolder(val binding: RecViewItemBinding) : RecyclerView.ViewHolder(binding.root)
}