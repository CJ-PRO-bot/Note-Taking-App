package com.example.notetakingapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.notetakingapp.databinding.FragmentAddEditNoteBinding

class AddEditNoteFragment : Fragment() {

    private var _binding: FragmentAddEditNoteBinding? = null
    private val binding get() = _binding!!

    private var noteId: Int = -1

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentAddEditNoteBinding.inflate(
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

        noteId = arguments?.getInt("NOTE_ID", -1) ?: -1

        if (noteId != -1) {
            loadExistingNote()
        }

        binding.btnSave.setOnClickListener {
            saveNote()
        }

        binding.btnCancel.setOnClickListener {
            parentFragmentManager.popBackStack()
        }
    }

    private fun loadExistingNote() {

        val note = NoteRepository.getNoteById(noteId)

        if (note != null) {
            binding.tvScreenTitle.text = "Edit Note"
            binding.etTitle.setText(note.title)
            binding.etContent.setText(note.content)
        }
    }

    private fun saveNote() {

        val title = binding.etTitle.text.toString().trim()
        val content = binding.etContent.text.toString().trim()

        if (title.isEmpty()) {
            binding.etTitle.error = "Title is required"
            return
        }

        if (content.isEmpty()) {
            binding.etContent.error = "Content is required"
            return
        }

        if (noteId == -1) {
            NoteRepository.addNote(title, content)
        } else {
            NoteRepository.updateNote(noteId, title, content)
        }

        parentFragmentManager.popBackStack()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}