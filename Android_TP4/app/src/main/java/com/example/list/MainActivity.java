package com.example.list;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.ImageButton;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.list.Models.Student;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    AutoCompleteTextView autoCompleteTextView;
    ListView listView;
    ActivityResultLauncher launcher;

    ImageButton addstudent;
    FirebaseFirestore db;
    ArrayList<String> names;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = FirebaseFirestore.getInstance();
        autoCompleteTextView = findViewById(R.id.autotext);
        listView = findViewById(R.id.studentslist);
        addstudent = findViewById(R.id.addStudent);

         names = new ArrayList<>();

        ArrayList<Double> notes = new ArrayList<>();



        GetStudentsNames();

        launcher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result->{
           if (result.getResultCode() == RESULT_OK){
               //get data from result
              GetStudentsNames();
           }
        });
        addstudent.setOnClickListener(view ->{
            Intent intent = new Intent(MainActivity.this,NoteActivity.class);
            launcher.launch(intent);
        });



        ArrayAdapter adapter = new ArrayAdapter(this,android.R.layout.simple_dropdown_item_1line,names);
        autoCompleteTextView.setAdapter(adapter);


        autoCompleteTextView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {

                String selectedStudent = ((TextView) view).getText().toString();

                Log.v("Selected Student ",selectedStudent);


                db.collection("students").document(selectedStudent).get()
                        .addOnSuccessListener(res ->{
                    if (res.exists()){
                        List<Double> not = (List<Double>) res.get("notes");
                        MyAdapter  noteAdapter = new MyAdapter(MainActivity.this,not);
                        listView.setAdapter(noteAdapter);

                    }
                }).addOnFailureListener(error ->{
                    Toast.makeText(getApplicationContext(),error.toString(),Toast.LENGTH_SHORT).show();
                        });
               /* if (selectedStudent.equals("Sarra")){
                    Log.v("Selected",selectedStudent);
                    noteAdapter = new MyAdapter(MainActivity.this, noteSarra);
                }else if (selectedStudent.equals("Sami")){
                    noteAdapter = new MyAdapter(MainActivity.this,
                            noteSami);
                    Log.v("Selected",selectedStudent);

                }else {
                    Log.v("Selected",selectedStudent);
                    noteAdapter = new MyAdapter(MainActivity.this,noteAhmed);

                }*/

               // Log.v("Selected",selectedStudent);
                //listView.setAdapter(noteAdapter);

                listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                    @Override
                    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                        TextView txt = (TextView) view.findViewById(R.id.text);
                        Double note = Double.parseDouble(txt.getText().toString());
                        if (note>10){
                            Toast.makeText(getApplicationContext(),"Pass",Toast.LENGTH_LONG).show();
                        }else {
                            Toast.makeText(getApplicationContext(),"Faill",Toast.LENGTH_LONG).show();
                        }
                    }
                });

            }
        });


    }

    private void GetStudentsNames() {
        db.collection("students").get().addOnSuccessListener(query -> {
            for (QueryDocumentSnapshot doc : query){
                names.add(doc.getId());
            }
        });
    }


}