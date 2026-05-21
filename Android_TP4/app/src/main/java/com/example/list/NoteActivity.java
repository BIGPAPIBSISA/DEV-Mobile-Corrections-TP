package com.example.list;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.list.Models.Note;
import com.example.list.Models.Student;
import com.google.firebase.FirebaseApp;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class NoteActivity extends AppCompatActivity {

    EditText name,note1,note2,note3,note4,note5,note6;
    Button savedata;
    FirebaseFirestore db;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        db = FirebaseFirestore.getInstance();
        setContentView(R.layout.activity_note);

        name = findViewById(R.id.studentname);
        note1 = findViewById(R.id.subj1);
        note2 = findViewById(R.id.subj2);
        note3 = findViewById(R.id.subj3);
        note4 = findViewById(R.id.subj4);
        note5 = findViewById(R.id.subj5);
        note6 = findViewById(R.id.subj6);

        savedata = findViewById(R.id.ssd);


        savedata.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
              /*  Note n1 = new Note("Android",note1.getText().toString());
                Note n2 = new Note("Android",note2.getText().toString());
                Note n3 = new Note("Android",note3.getText().toString());
                Note n4 = new Note("Android",note4.getText().toString());
                Note n5 = new Note("Android",note5.getText().toString());
                Note n6 = new Note("Android",note6.getText().toString());
                ArrayList<Note> notes = new ArrayList<>();
                notes.add(n1);
                notes.add(n2);
                notes.add(n3);
                notes.add(n4);
                notes.add(n5);
                notes.add(n6);


                Student std = new Student(name.getText().toString(),notes);
                Intent i = new Intent();
                i.putExtra("Student",std);
                setResult(RESULT_OK,i);
                finish();*/
                 SaveSTudentData();

            }
        });


    }

    private void SaveSTudentData() {
        String nusername = name.getText().toString().trim();
        if (nusername.isEmpty()){
            Toast.makeText(getApplicationContext(),"Enter Student Name ",Toast.LENGTH_SHORT).show();
            return;
        }

        List<Double> notes = new ArrayList<>();
        try {
            notes.add(Double.parseDouble(note1.getText().toString()));
            notes.add(Double.parseDouble(note2.getText().toString()));
            notes.add(Double.parseDouble(note3.getText().toString()));
            notes.add(Double.parseDouble(note4.getText().toString()));
            notes.add(Double.parseDouble(note5.getText().toString()));
            notes.add(Double.parseDouble(note6.getText().toString()));

        }catch (Exception e){
            Toast.makeText(getApplicationContext(),"Enter a ValidNumber ",Toast.LENGTH_SHORT).show();
             return;
        }
        Map<String,Object> student = new HashMap<>();
        student.put("notes",notes);
        db.collection("students").document(nusername).set(student).addOnSuccessListener(value ->{
          Toast.makeText(getApplicationContext(),"Student added ",Toast.LENGTH_SHORT).show();
          Intent intent = new Intent();
           setResult(RESULT_OK,intent);
          finish();
        }).addOnFailureListener(value->{
            Toast.makeText(getApplicationContext(),"There is an Error  ",Toast.LENGTH_SHORT).show();
        });

    }

}