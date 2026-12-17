package com.raj.pro16;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    TextView textView, result;
    EditText editText;
    Button button;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textView = findViewById(R.id.textView);
        editText = findViewById(R.id.editText);
        button = findViewById(R.id.button);
        result = findViewById(R.id.result);

        button.setOnClickListener(v -> {

            String name = editText.getText().toString();

            if (name.isEmpty()) {
                Toast.makeText(this,
                        "Please enter your name",
                        Toast.LENGTH_SHORT).show();
            }
            else {
                result.setText("Welcome " + name);
            }
        });
    }
}