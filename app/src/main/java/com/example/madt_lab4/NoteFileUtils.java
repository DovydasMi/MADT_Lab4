package com.example.madt_lab4;

import android.content.Context;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class NoteFileUtils {
    public static void saveNotes(Context context, Note note){
        File file = new File(context.getFilesDir(), "notes.txt");
        try (FileWriter writer = new FileWriter(file, true)){
            writer.write(note.getTitle() +  "::" +  note.getContent() + "\n");
        } catch (IOException e){
            e.printStackTrace();
        }
    }


    public static List<Note> readNotes(Context context){
        List<Note> notes = new ArrayList<>();
        File file = new File(context.getFilesDir(), "notes.txt");

        if(!file.exists()) return notes;

        try(BufferedReader reader = new BufferedReader(new FileReader(file))){
            String line;
            while((line = reader.readLine()) != null){
                String[] parts = line.split("::", 2);

                if(parts.length == 2){
                    notes.add(new Note(parts[0], parts[1]));
                }
            }
        } catch (IOException e){
            e.printStackTrace();
        }
        return notes;
    }

    public static void deleteNote(Context context, String noteToDelete){
        File file = new File(context.getFilesDir(), "notes.txt");
        if (!file.exists()) return;

        List<Note> notes = readNotes(context);
        List<Note> updatedNotes = new ArrayList<>();

        for(Note note : notes){
            if(!note.getTitle().equals(noteToDelete)){
                updatedNotes.add(note);
            }
        }

        try (FileWriter writer = new FileWriter(file, false)){
            for (Note n : updatedNotes){
                writer.write(n.getTitle() + "::" + n.getContent() + "\n");
            }
        } catch (IOException e){
            e.printStackTrace();
        }
    }

}
