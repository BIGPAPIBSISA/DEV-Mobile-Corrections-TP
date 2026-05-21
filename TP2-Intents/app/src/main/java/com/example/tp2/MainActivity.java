package com.example.tp2;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText etnote1,etnote2,etnote3;
    EditText etCoef1,etCoef2,etCoef3;
    Button btnCalculer;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        etnote1 = findViewById(R.id.note1);
        etnote2 = findViewById(R.id.note2);
        etnote3 = findViewById(R.id.note3);

        etCoef1 = findViewById(R.id.coef1);
        etCoef2 = findViewById(R.id.coef2);
        etCoef3 = findViewById(R.id.coef3);

        btnCalculer = findViewById(R.id.calcul);

        btnCalculer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String n1 = etnote1.getText().toString().trim();
                String n2 = etnote2.getText().toString().trim();
                String n3 = etnote3.getText().toString().trim();


                String c1 = etCoef1.getText().toString().trim();
                String c2 = etCoef2.getText().toString().trim();
                String c3 = etCoef3.getText().toString().trim();

                if (n1.isEmpty() || n2.isEmpty() || n3.isEmpty()
                     || c1.isEmpty() || c2.isEmpty() || c3.isEmpty()){
                     showError();
                    return;
                }

                double note1 = Double.parseDouble(n1);
                double note2 = Double.parseDouble(n2);
                double note3 = Double.parseDouble(n3);

                double coef1 = Double.parseDouble(c1);
                double coef2 = Double.parseDouble(c2);
                double coef3 = Double.parseDouble(c3);

                double somme = (note1 * coef1) + (note2 * coef2) + (note3 * coef3);

                double moyenne = somme / (coef1+coef2+coef3);

                Intent intent;

                if (moyenne >= 10) {
                    intent = new Intent(MainActivity.this, SuccessActivity.class);
                }else{
                    intent = new Intent(MainActivity.this, FailedActivity.class);
                }

                intent.putExtra("MOYENNE",moyenne);
                startActivity(intent);
            }
        });

    }

    private void showError() {
      if(!isDestroyed() && !isFinishing()){
          new AlertDialog.Builder(getApplicationContext()).setTitle("Erreur").setMessage("Veuillez tous les champs ")
                  .setPositiveButton("OK",(dialog,wish)->{
                      dialog.dismiss();
                  }).show(); new AlertDialog.Builder(getApplicationContext()).setTitle("Erreur").setMessage("Veuillez tous les champs ")
                  .setPositiveButton("OK",(dialog,wish)->{
                      dialog.dismiss();
                  }).show();
      }
    }
}