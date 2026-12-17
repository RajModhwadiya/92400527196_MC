package com.raj.pro19;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
        EditText edtUrl;
        Button btnDisplay;
        TextView txtResult;

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_main);

            edtUrl = findViewById(R.id.edtUrl);
            btnDisplay = findViewById(R.id.btnDisplay);
            txtResult = findViewById(R.id.txtResult);

            btnDisplay.setOnClickListener(v -> {
                String url = edtUrl.getText().toString();

                txtResult.setText("Entered URL: " + url);
            });
    }
}