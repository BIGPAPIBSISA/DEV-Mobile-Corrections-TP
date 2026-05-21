package com.example.tp4_a;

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

import com.example.tp4_a.Models.Student;
import com.google.firebase.firestore.FirebaseFirestore;

import java.sql.Struct;
import java.util.ArrayList;

public class AddStudent extends AppCompatActivity {

    FirebaseFirestore db = FirebaseFirestore.getInstance();

    EditText etName , etg1,etg2,etg3,etg4,etg5,etg6;
    Button addStudent ;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_add_student);


        etName = findViewById(R.id.stdname);

        etg1 = findViewById(R.id.etg1);
        etg2 = findViewById(R.id.etg2);
        etg3 = findViewById(R.id.etg3);
        etg4 = findViewById(R.id.etg4);
        etg5 = findViewById(R.id.etg5);
        etg6 = findViewById(R.id.etg6);

        addStudent =findViewById(R.id.valider);

        addStudent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String name = etName.getText().toString();
                if (name.isEmpty()){
                    etName.setError("Required");
                    return;
                }

                ArrayList<Double> grades = new ArrayList<>();

                try {
                    grades.add(Double.parseDouble(etg1.getText().toString()));
                    grades.add(Double.parseDouble(etg2.getText().toString()));
                    grades.add(Double.parseDouble(etg3.getText().toString()));
                    grades.add(Double.parseDouble(etg4.getText().toString()));
                    grades.add(Double.parseDouble(etg5.getText().toString()));
                    grades.add(Double.parseDouble(etg6.getText().toString()));

                }catch (Exception e){
                    Toast.makeText(getApplicationContext(),"Enter Valid Grade (0-20)",Toast.LENGTH_SHORT).show();
                    return;
                }


                Student student = new Student(name,grades);

                db.collection("students").document(name).set(student).addOnSuccessListener(succeess ->{
                    Toast.makeText(getApplicationContext(),"Student Added ",Toast.LENGTH_SHORT).show();
                    finish();
                }).addOnFailureListener(fail ->{
                    Toast.makeText(getApplicationContext(),"Fail "+fail.getMessage(),Toast.LENGTH_SHORT).show();

                });
            }
        });
    }
}