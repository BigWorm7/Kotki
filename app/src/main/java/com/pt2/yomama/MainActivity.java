package com.pt2.yomama;

import android.graphics.Color;
import android.media.Image;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.Switch;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    LinearLayout main;

    Switch sw;

    Button next;
    Button prev;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ArrayList<Image> lista = new ArrayList<>();

        main = findViewById(R.id.main);
        sw = findViewById(R.id.switch1);
        next = findViewById(R.id.button);
        prev = findViewById(R.id.button2);



        sw.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull CompoundButton compoundButton, boolean b) {
                if(sw.isChecked()){
                    main.setBackgroundColor(Color.BLUE);
                }else if(!sw.isChecked()){
                    main.setBackgroundColor(Color.parseColor("#00796B"));
                }
            }
        });

    }
}