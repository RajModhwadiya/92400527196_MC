package com.raj.lab7;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button b_login, b_register;
    EditText e_user, e_pass;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        b_login = findViewById(R.id.b_login);
        b_register = findViewById(R.id.b_register);

        e_user = findViewById(R.id.e_user);
        e_pass = findViewById(R.id.e_pass);

// for creating shared preferences.
        b_register.setOnClickListener(v -> {
        //  getSharedPreferences() creates a xml file as Data in Internsl Directory
            SharedPreferences sp = getSharedPreferences("Data", MODE_PRIVATE);
        //  SharedPreferences.Editor let you enter XML tags inside Data file as Objects.
            SharedPreferences.Editor editor = sp.edit();
        //  we are creating two objects user and pass inside XML file.
            editor.putString("user", e_user.getText().toString());
            editor.putString("pass", e_pass.getText().toString());
        //  apply is needed to set the changes in XML file.
            editor.apply(); // editor.commit();
            Toast.makeText(this, "User Created Successfully", Toast.LENGTH_SHORT).show();
        });

// for fetching data inside shared preferences.
        b_login.setOnClickListener(v -> {

            SharedPreferences sp = getSharedPreferences("Data", MODE_PRIVATE);

            if(sp.contains("user")) {
                String user = sp.getString("user", "");
                String pass = sp.getString("pass", "");

                if (user.equals(e_user.getText().toString()) && pass.equals(e_pass.getText().toString())) {
                    Toast.makeText(this, "Welcome", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this, "Sorry This User not Found", Toast.LENGTH_SHORT).show();
                }
            }else {
                Toast.makeText(this, "No record found", Toast.LENGTH_SHORT).show();
            }
        });
    }
}