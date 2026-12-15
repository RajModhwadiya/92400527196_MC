package com.raj.lab6;

import android.os.Bundle;
import android.view.View;
import android.widget.Adapter;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    // Declarations
    ListView list;
    ArrayAdapter<String> arrayAdapter;
    ArrayList<String> arrayList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
// Referencing
        list = findViewById(R.id.listview);
// Dataset
        arrayList = new ArrayList<>();
        arrayList.add("Apple");
        arrayList.add("Mango");
        arrayList.add("Banana");
        arrayList.add("Orange");
        arrayList.add("Grapes");
// Adapter with 3 parameters: context, layout, data
//        arrayAdapter = new ArrayAdapter<>(
//                MainActivity.this,
//                android.R.layout.simple_list_item_1,
//                arrayList
//        );

// Adapter with  parameters: context, layout, data
        arrayAdapter = new ArrayAdapter<>(
                MainActivity.this,
                R.layout.custom,
                R.id.c_t_data,
                arrayList
        );

// Setting the data to adapter
        list.setAdapter(arrayAdapter);
// Listener on click item on list
        list.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                String item = parent.getItemAtPosition(position).toString();
                Toast.makeText(MainActivity.this, "You Selected: " + item, Toast.LENGTH_LONG).show();
            }
        });
    }
}