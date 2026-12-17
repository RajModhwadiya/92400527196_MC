package com.raj.pro22;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    TextView txtMessage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtMessage = findViewById(R.id.txtMessage);

        // Register TextView for Context Menu
        registerForContextMenu(txtMessage);
    }

    // Create Context Menu
    @Override
    public void onCreateContextMenu(
            ContextMenu menu, View v,
            ContextMenu.ContextMenuInfo menuInfo) {

        super.onCreateContextMenu(menu, v, menuInfo);

        menu.setHeaderTitle("Select Option");

        menu.add(0, 1, 0, "Edit");
        menu.add(0, 2, 1, "Delete");
        menu.add(0, 3, 2, "Share");
    }

    // Handle Menu Item Click
    @Override
    public boolean onContextItemSelected(MenuItem item) {

        int id = item.getItemId();

        if (id == 1) {
            Toast.makeText(this, "Edit Selected",
                    Toast.LENGTH_SHORT).show();
            return true;

        } else if (id == 2) {
            Toast.makeText(this, "Delete Selected",
                    Toast.LENGTH_SHORT).show();
            return true;

        } else if (id == 3) {
            Toast.makeText(this, "Share Selected",
                    Toast.LENGTH_SHORT).show();
            return true;
        }

        return super.onContextItemSelected(item);
    }
}