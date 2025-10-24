package com.example.madt_lab4;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import java.util.List;

public class NoteAdapter extends ArrayAdapter<Note> {
    public NoteAdapter(Context context, List<Note> notes){
        super(context, 0, notes);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent){
        if(convertView == null){
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.list_item_note, parent, false);
        }

        Note note = getItem(position);

        TextView titleText = convertView.findViewById(R.id.txtTitle);

        TextView contentText = convertView.findViewById(R.id.txtContent);

        titleText.setText(note.getTitle());

        contentText.setText(note.getContent());

        return convertView;
    }
}
