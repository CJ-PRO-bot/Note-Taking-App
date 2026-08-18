package com.example.notetakingapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.notetakingapp.databinding.FragmentNoteListBinding

class NoteListFragment : Fragment() {

    private var _binding: FragmentNoteListBinding? = null
    private val binding get() = _binding!!

    private lateinit var noteAdapter: NoteAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentNoteListBinding.inflate(
            inflater,
            container,
            false
        )

        return binding.root
    }

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()

        binding.fabAddNote.setOnClickListener {
            openAddEditFragment()
        }

        updateEmptyMessage()
    }

    private fun setupRecyclerView() {

        noteAdapter = NoteAdapter(
            NoteRepository.notes,

            onNoteClick = { note ->
                openAddEditFragment(note.id)
            },

            onDeleteClick = { note ->
                showDeleteDialog(note)
            }
        )

        binding.recyclerViewNotes.layoutManager =
            LinearLayoutManager(requireContext())

        binding.recyclerViewNotes.adapter = noteAdapter
    }

    private fun openAddEditFragment(noteId: Int = -1) {

        val fragment = AddEditNoteFragment()

        if (noteId != -1) {
            val bundle = Bundle()
            bundle.putInt("NOTE_ID", noteId)
            fragment.arguments = bundle
        }

        parentFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .addToBackStack(null)
            .commit()
    }

    private fun showDeleteDialog(note: Note) {

        AlertDialog.Builder(requireContext())
            .setTitle("Delete Note")
            .setMessage("Are you sure you want to delete this note?")
            .setPositiveButton("Delete") { _, _ ->

                val position = NoteRepository.notes.indexOf(note)

                NoteRepository.deleteNote(note)

                if (position != -1) {
                    noteAdapter.notifyItemRemoved(position)
                }

                updateEmptyMessage()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun updateEmptyMessage() {

        if (NoteRepository.notes.isEmpty()) {

            binding.tvEmpty.visibility = View.VISIBLE
            binding.recyclerViewNotes.visibility = View.GONE

        } else {

            binding.tvEmpty.visibility = View.GONE
            binding.recyclerViewNotes.visibility = View.VISIBLE
        }
    }

    override fun onResume() {
        super.onResume()

        if (::noteAdapter.isInitialized) {
            noteAdapter.notifyDataSetChanged()
            updateEmptyMessage()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}