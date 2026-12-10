
package com.raj.lab5;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText e_user, e_pass;
    Button b_login, b_registration;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Connecting XML components
        e_user = findViewById(R.id.m_e_username);
        e_pass = findViewById(R.id.m_e_password);
        b_login = findViewById(R.id.m_b_button);
        b_registration = findViewById(R.id.m_b_registration);

        // Login button click event
        b_login.setOnClickListener(v -> {

            String user = e_user.getText().toString().trim();
            String pass = e_pass.getText().toString();

            if (user.equals("admin") && pass.equals("12341234")) {

                // Creating intent
                Intent data = new Intent(
                        MainActivity.this, Dashboard.class
                );

                //passing data
                data.putExtra("username", user);
                data.putExtra("password", pass);

                //calling Dashboard Activity
                startActivity(data);

            } else {
                Toast.makeText(
                        MainActivity.this,
                        "Wrong Username or Password",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });

        // Registration button
        b_registration.setOnClickListener(v -> {
            Toast.makeText(
                    MainActivity.this,
                    "Registration Clicked",
                    Toast.LENGTH_SHORT
            ).show();
        });
    }
}
