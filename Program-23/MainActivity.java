package com.raj.pro23;

import android.graphics.Color;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.LinearLayout;
import androidx.appcompat.widget.Toolbar;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    LinearLayout mainLayout;
    Toolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        mainLayout = findViewById(R.id.mainLayout);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {

        menu.add(0, 1, 0, "Red");
        menu.add(0, 2, 1, "Green");
        menu.add(0, 3, 2, "Blue");
        menu.add(0, 4, 3, "Yellow");

        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        int id = item.getItemId();

        if (id == 1) {
            mainLayout.setBackgroundColor(Color.RED);
        }
        else if (id == 2) {
            mainLayout.setBackgroundColor(Color.GREEN);
        }
        else if (id == 3) {
            mainLayout.setBackgroundColor(Color.BLUE);
        }
        else if (id == 4) {
            mainLayout.setBackgroundColor(Color.YELLOW);
        }
        else {
            return super.onOptionsItemSelected(item);
        }

        return true;
    }
}