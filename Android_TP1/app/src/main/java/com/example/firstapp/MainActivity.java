package com.example.firstapp;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText input1,input2;
    TextView result;
    ImageButton add,minus,multply,divide;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        input1 = findViewById(R.id.fistnumber);
        input2 = findViewById(R.id.second);

        result = findViewById(R.id.result);

        add = findViewById(R.id.add);
        minus = findViewById(R.id.minus);
        multply = findViewById(R.id.multply);
        divide = findViewById(R.id.divide);


        add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                calculer("+");
            }
        });
        minus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                calculer("-");
            }
        });
        multply.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                calculer("*");
            }
        });
        divide.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                calculer("/");
            }
        });

    }

    private void calculer(String s) {
        String num1 = input1.getText().toString();
        String num2 = input2.getText().toString();


        Double num1d = Double.valueOf(num1);
        Double num2d = Double.parseDouble(num2);

        switch (s){
            case "+" : result.setText(String.valueOf(num1d+num2d));break;
            case "-" : result.setText(String.valueOf(num1d-num2d));break;
            case "*" : result.setText(String.valueOf(num1d*num2d));break;
            case "/" : if (num2d == 0){
                result.setText("Division par zero !!!!");
            }else {
                result.setText(String.valueOf(num1d/num2d));break;
            }

        }


    }
}