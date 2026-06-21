package com.example.assignment1;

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

public class MainActivity extends AppCompatActivity {
Button btn;
EditText name, city, email, mobile;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            name = findViewById(R.id.name);
            city = findViewById(R.id.city);
            email = findViewById(R.id.email);
            mobile = findViewById(R.id.mobile);

            btn = findViewById(R.id.button);

            btn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if(name.getText().toString().equals("") && city.getText().toString().equals("") && email.getText().toString().equals("") && mobile.getText().toString().equals("")){
                        Toast.makeText(MainActivity.this, "The Data Not Enter in these", Toast.LENGTH_SHORT).show();
                    }else{
                        Toast.makeText(MainActivity.this, "Name - " + name.getText().toString() + "\n City - " + city.getText().toString() + "Email - " + email.getText().toString() + "Mobiel N.o - " + mobile.getText().toString(), Toast.LENGTH_LONG).show();
                    }
                }
            });
            return insets;
        });
    }
}