package com.example.tp2;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SuccessActivity extends AppCompatActivity {

    TextView result;
    Button btnSms;
    EditText phoneNumber;
    double moyenne;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_success);

        result = findViewById(R.id.resultS);
        phoneNumber = findViewById(R.id.PhoneNumberS);
        btnSms = findViewById(R.id.sendSmsS);


        moyenne = getIntent().getDoubleExtra("MOYENNE",0);

        String message = "Felicitation ! Votre moyenne est : "+ moyenne;

        result.setText(message);

        btnSms.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String nbr = phoneNumber.getText().toString().trim();

                if (nbr.isEmpty()){
                    Toast.makeText(getApplicationContext(),"Empty Phone Number ",Toast.LENGTH_SHORT).show();
                }else {
                    Intent smsintent = new Intent(Intent.ACTION_SENDTO);
                    smsintent.setData(Uri.parse("smsto:"+nbr));
                    smsintent.putExtra("sms_body",message);
                    startActivity(smsintent);

                }
            }
        });


    }
}