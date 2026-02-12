package com.example.mynotesapp.fragments.homefragment

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.example.mynotesapp.databinding.RecViewItemBinding
import com.example.mynotesapp.model.Note

class RecViewAdapter : RecyclerView.Adapter<RecViewAdapter.ViewHolder>() {

    class NotesDiffCallback(val oldList: List<Note>, val newList: List<Note>) : DiffUtil.Callback() {
        override fun getOldListSize(): Int {
            return oldList.size
        }

        override fun getNewListSize(): Int {
            return newList.size
        }

        override fun areItemsTheSame(
            oldItemPosition: Int,
            newItemPosition: Int
        ): Boolean {
            return oldList[oldItemPosition].id == newList[newItemPosition].id
        }

        override fun areContentsTheSame(
            oldItemPosition: Int,
            newItemPosition: Int
        ): Boolean {
            return oldList[oldItemPosition].title == newList[newItemPosition].title &&
                    oldList[oldItemPosition].description == newList[newItemPosition].description
        }
    }

    private var notes = mutableListOf<Note>()

    private var onNoteClicked: ((Note) -> Unit)? = null
    private var onNoteDeleteClicked: ((Note) -> Unit)? = null

    fun submitList(notes: List<Note>) : RecViewAdapter {
        val diffResult = DiffUtil.calculateDiff(NotesDiffCallback(this.notes, notes))
        this.notes.clear()
        this.notes.addAll(notes)
        diffResult.dispatchUpdatesTo(this)
        return this
    }

    fun setOnNoteClicked(onClicked: (Note) -> Unit) : RecViewAdapter {
        this.onNoteClicked = onClicked
        return this
    }

    fun setOnNoteDeleted(onClicked: (Note) -> Unit) : RecViewAdapter {
        this.onNoteDeleteClicked = onClicked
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
        val note = notes[position]
        holder.binding.let {
            it.titleText.text = note.title
            it.titleText.setOnClickListener {
                onNoteClicked?.invoke(note)
            }
            it.deleteButton.setOnClickListener {
                onNoteDeleteClicked?.invoke(note)
            }
        }
    }

    override fun getItemCount(): Int = notes.count()

    class ViewHolder(val binding: RecViewItemBinding) : RecyclerView.ViewHolder(binding.root)
}