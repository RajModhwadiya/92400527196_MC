package com.raj.lab10;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    ImageView img1, img3;
    ImageButton img2;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

    // binding xml widgets to java variables
        img1 = findViewById(R.id.img1);
        img2 = findViewById(R.id.img2);
        img3 = findViewById(R.id.img3);


    // create event listnear for image button
        img2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (img1.getDrawable().getConstantState() == getResources().getDrawable(R.drawable.photo).getConstantState()){
                img1.setImageResource(R.drawable.photo2);
                img3.setImageResource(R.drawable.photo);
                }else{
                    img1.setImageResource(R.drawable.photo);
                    img3.setImageResource(R.drawable.photo2);
                }
            }
        });
    }
}