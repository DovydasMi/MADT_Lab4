package com.example.madt_lab4;

import android.os.Bundle;
import android.widget.AdapterView;
import android.widget.ListView;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.List;

public class DeleteNoteActivity extends AppCompatActivity {

    private ListView listView;
    private List<Note> notes;
    private NoteAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_delete_note);

        Toolbar toolbar = findViewById(R.id.toolbarDelete);
        setSupportActionBar(toolbar);

        if(getSupportActionBar()!=null){
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Delete note");
        }

        listView = findViewById(R.id.deleteList);

        loadNotes();

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener(){
            @Override
            public void onItemClick(AdapterView<?> parent, android.view.View view, int position, long id){
                Note selectedNote = notes.get(position);

                confirmDelete(selectedNote);
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    @Override
    public boolean onSupportNavigateUp(){
        finish();
        return true;
    }

    private void loadNotes(){
        notes = NoteFileUtils.readNotes(this);
        adapter = new NoteAdapter(this, notes);
        listView.setAdapter(adapter);
    }

    private void confirmDelete(Note note){
        new AlertDialog.Builder(this).setTitle("Delete note").setMessage("Are you sure you want to delete note: " + note.getTitle() + "?").setPositiveButton("Delete", new DialogInterface.OnClickListener(){
            @Override
            public void onClick(DialogInterface dialog, int which){
                NoteFileUtils.deleteNote(DeleteNoteActivity.this, note.getTitle());

                Toast.makeText(DeleteNoteActivity.this, "Note deleted", Toast.LENGTH_SHORT).show();

                finish();
            }
        }).setNegativeButton("Cancel", null).show();
    }
}