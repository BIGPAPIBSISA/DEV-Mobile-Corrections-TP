package com.example.tp4_a;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.ImageButton;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.tp4_a.Adapters.StudentAdapter;
import com.example.tp4_a.Models.Student;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

    AutoCompleteTextView autoCompleteTextView;
    ListView listView;
    ImageButton buttonAdd;
    FirebaseFirestore db;

    List<String> names = new ArrayList<>();
    String[] subjects = {"Android","Big Data","Angular","UX","Databases","C++"};
    ArrayAdapter<String> autoCompletAdapter ;
    boolean mockdata = false;
     @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        db = FirebaseFirestore.getInstance();

        autoCompleteTextView = findViewById(R.id.autoComplete);
        listView = findViewById(R.id.lst);
        buttonAdd = findViewById(R.id.addStudent);


        autoCompletAdapter = new ArrayAdapter<>(this, androidx.appcompat.R.layout.support_simple_spinner_dropdown_item,names);
        autoCompleteTextView.setAdapter(autoCompletAdapter);


        loadStudentsNames();

        autoCompleteTextView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                String name = autoCompleteTextView.getText().toString();

                db.collection("students").document(name).get()
                        .addOnSuccessListener(s ->{
                            if (s.exists()){
                                Student student = s.toObject(Student.class);
                                Log.v("Names", String.valueOf(student));
                                if (student != null && student.getGrades() != null ){

                                    ArrayList<Double> grades = student.getGrades();

                                    StudentAdapter studentAdapter = new StudentAdapter(MainActivity.this,grades);

                                    listView.setAdapter(studentAdapter);

                                    listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                                        @Override
                                        public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                                            double g = grades.get(i);
                                            String message = (g >=10)? "Validated ":"Failed ";
                                            Toast.makeText(getApplicationContext(),subjects[i]+" : "+message,Toast.LENGTH_SHORT).show();
                                        }
                                    });
                                }
                            }
                        }).addOnFailureListener(fail ->{
                            Toast.makeText(getApplicationContext(),"Error Loading Grades "+fail.getMessage(),Toast.LENGTH_SHORT).show();

                        });
            }
        });


        buttonAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(MainActivity.this, AddStudent.class));
            }
        });
    }

    private void loadStudentsNames() {

         db.collection("students").get().addOnSuccessListener((QuerySnapshot query)->{

             names.clear();

             if (query.isEmpty() && !mockdata) {
                 loadMockData();
                 return;
             }

             mockdata = true;

             for (DocumentSnapshot doc : query){
                 names.add(doc.getId());
             }

             autoCompletAdapter.notifyDataSetChanged();
         }).addOnFailureListener( fail ->{
             Toast.makeText(getApplicationContext(),"Error "+fail.getMessage(),Toast.LENGTH_SHORT).show();

             if (!mockdata){
                 loadMockData();
             }
         });
    }

    private void loadMockData() {

        Map<String,ArrayList<Double>> mockStudentsnames = new HashMap<>();

        mockStudentsnames.put("sara",new ArrayList<>(Arrays.asList(12.0,20.0,5.5,7.5,10.5,8.5)));
        mockStudentsnames.put("sami",new ArrayList<>(Arrays.asList(14.0,20.0,5.5,7.5,10.5,8.5)));
        mockStudentsnames.put("samira",new ArrayList<>(Arrays.asList(19.0,20.0,5.5,7.5,10.5,8.5)));


        for (Map.Entry<String,ArrayList<Double>> entry : mockStudentsnames.entrySet()){
            Student student = new Student(entry.getKey(),entry.getValue());

           db.collection("students").document(student.getName()).set(student);
        }

        names.addAll(mockStudentsnames.keySet());
        autoCompletAdapter.notifyDataSetChanged();
        mockdata = true;
        Toast.makeText(getApplicationContext(),"Mock data Loaded ",Toast.LENGTH_SHORT).show();
    }
}