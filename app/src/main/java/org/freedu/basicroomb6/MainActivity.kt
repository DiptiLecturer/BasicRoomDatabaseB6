package org.freedu.basicroomb6

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.DelicateCoroutinesApi
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import org.freedu.basicroomb6.database.NoteDatabase
import org.freedu.basicroomb6.databinding.ActivityMainBinding
import org.freedu.basicroomb6.entity.Note

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var db: NoteDatabase
    @OptIn(DelicateCoroutinesApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)

        setContentView(binding.root)
        db = NoteDatabase.getDatabase(this)




        binding.btnSave.setOnClickListener {
            val noteText = binding.editNote.text.toString()



            lifecycleScope.launch {
                db.noteDao().insertNote(Note(text = noteText))
                val notes = db.noteDao().getAllNotes()
                    binding.tvNotes.text = notes.joinToString("\n") { it.text }
                    binding.editNote.text.clear()



            }


        }

    }
}