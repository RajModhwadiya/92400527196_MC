package com.raj.pro20;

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

    EditText edtName;
    Button btnClick;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtName = findViewById(R.id.edtName);
        btnClick = findViewById(R.id.btnClick);

        btnClick.setOnClickListener(v -> {
            String name = edtName.getText().toString();

            Toast.makeText(
                    MainActivity.this,
                    "Hello " + name,
                    Toast.LENGTH_SHORT
            ).show();
        });
    }
}