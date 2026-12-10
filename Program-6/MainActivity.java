package com.raj.lab5;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button b_register,b_login;
    EditText e_user,e_pass;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        //generating reference
        b_login = findViewById(R.id.m_b_button);
        b_register = findViewById(R.id.m_b_registration);

        e_user = findViewById(R.id.m_e_username);
        e_pass = findViewById(R.id.m_e_password);

        //creating listener for button.
        // It's a lambda click listener
        b_login.setOnClickListener(v->{
            //get data from edit text
            String user = e_user.getText().toString();
            String pass = e_pass.getText().toString();

            //creating condition for username and password
            if(user.equals("admin")) {
                //creating intent
                Intent data = new Intent(MainActivity.this, Dashboard.class);
                //passing data with intent to dashboard activity
                data.putExtra("username", user);
                data.putExtra("password", pass);
                //calling dashboard activity
                startActivity(data);
            }
            else{
                Toast.makeText(this, "Wrong Username", Toast.LENGTH_SHORT).show();
            }

    });
    }
}