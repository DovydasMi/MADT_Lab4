package com.example.madt_lab4;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private ListView listView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        Button btnAddNote = findViewById(R.id.btnAdd);
        btnAddNote.setOnClickListener(v -> {
            Intent intentAdd = new Intent(MainActivity.this, AddNoteActivity.class);
            startActivity(intentAdd);
        });

        Button btnDeleteNote = findViewById(R.id.btnDelete);
        btnDeleteNote.setOnClickListener(v -> {
            Intent intentDelete = new Intent(MainActivity.this, DeleteNoteActivity.class);
            startActivity(intentDelete);
        });

        /*
        ListView listview = findViewById(R.id.noteList);

        ArrayList<String> items = new ArrayList<>(Arrays.asList("Apple", "Banana", "Orange"));

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, items);

        listview.setAdapter(adapter);
    */
        listView = findViewById(R.id.noteList);

        List<Note> notes = NoteFileUtils.readNotes(this);

        NoteAdapter adapter = new NoteAdapter(this, notes);
        listView.setAdapter(adapter);


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}