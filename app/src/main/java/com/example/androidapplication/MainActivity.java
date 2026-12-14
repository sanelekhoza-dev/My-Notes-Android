package com.example.androidapplication;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private EditText noteEditText;
    private ArrayAdapter<Note> adapter;
    private ArrayList<Note> notes;
    private int selectedNoteIndex = -1; // Track the selected note index

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // Ensure this matches your XML filename

        noteEditText = findViewById(R.id.noteEditText);
        ListView notesListView = findViewById(R.id.notesListView);

        // Initialize notes array
        notes = new ArrayList<>();
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_activated_1, notes);
        notesListView.setAdapter(adapter);

        // Create button
        Button createButton = findViewById(R.id.createButton);
        createButton.setOnClickListener(v -> {
            String content = noteEditText.getText().toString().trim();
            if (!content.isEmpty()) {
                notes.add(new Note(content));
                adapter.notifyDataSetChanged();
                noteEditText.setText("");
            } else {
                Toast.makeText(MainActivity.this, "Cannot add empty note!", Toast.LENGTH_SHORT).show();
            }
        });

        // Save button
        Button saveButton = findViewById(R.id.saveButton);
        saveButton.setOnClickListener(this::onClick);

        // Delete button
        Button deleteButton = findViewById(R.id.deleteButton);
        deleteButton.setOnClickListener(v -> {
            if (selectedNoteIndex >= 0) {
                notes.remove(selectedNoteIndex);
                adapter.notifyDataSetChanged();
                noteEditText.setText("");
                selectedNoteIndex = -1; // Reset selected index
            }
        });

        // ListView item click listener
        notesListView.setOnItemClickListener((parent, view, position, id) -> {
            selectedNoteIndex = position;
            Note selectedNote = notes.get(position);
            noteEditText.setText(selectedNote.getContent());
        });
    }

    private void onClick(View v) {
        if (selectedNoteIndex >= 0) {
            String updatedContent = noteEditText.getText().toString().trim();
            if (!updatedContent.isEmpty()) {
                notes.get(selectedNoteIndex).setContent(updatedContent);
                adapter.notifyDataSetChanged();
                noteEditText.setText("");
                selectedNoteIndex = -1; // Reset selected index
            } else {
                Toast.makeText(MainActivity.this, "Cannot save empty note!", Toast.LENGTH_SHORT).show();
            }
        }
    }
}