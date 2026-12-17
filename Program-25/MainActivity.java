package com.raj.por25;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText principal, rate, years;
    TextView result;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        androidx.appcompat.widget.Toolbar toolbar =
                findViewById(R.id.toolbar);

        setSupportActionBar(toolbar);

        principal = findViewById(R.id.principal);
        rate = findViewById(R.id.rate);
        years = findViewById(R.id.years);
        result = findViewById(R.id.result);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        menu.add("Simple Interest");
        menu.add("Compound Interest");
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        String p = principal.getText().toString();
        String r = rate.getText().toString();
        String t = years.getText().toString();

        if (p.isEmpty() || r.isEmpty() || t.isEmpty()) {
            Toast.makeText(this, "Please enter all values",
                    Toast.LENGTH_SHORT).show();
            return true;
        }

        double P = Double.parseDouble(p);
        double R = Double.parseDouble(r);
        double T = Double.parseDouble(t);

        double interest;

        if (item.getTitle().equals("Simple Interest")) {

            interest = (P * R * T) / 100;

            result.setText("Simple Interest = " + interest);

        } else if (item.getTitle().equals("Compound Interest")) {

            double amount = P * Math.pow((1 + R / 100), T);

            interest = amount - P;

            result.setText("Compound Interest = " + interest);
        }

        return true;
    }
}