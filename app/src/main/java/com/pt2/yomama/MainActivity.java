package com.pt2.yomama;

import android.graphics.Color;
import android.media.Image;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ImageView;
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
    ImageView current;
    int x = 0;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ArrayList<Image> lista = new ArrayList<>();

        main = findViewById(R.id.main);
        sw = findViewById(R.id.switch1);
        prev = findViewById(R.id.button);
        next = findViewById(R.id.button2);
        current = findViewById(R.id.imageView);
        ArrayList<Integer>zdj = new ArrayList<>();
        zdj.add(R.drawable.kot1);
        zdj.add(R.drawable.kot2);
        zdj.add(R.drawable.kot3);
        zdj.add(R.drawable.kot4);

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


        next.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(x!=3){
                    current.setImageResource(zdj.get(x+1));
                    x+=1;
                }else{
                    current.setImageResource(zdj.get(0));
                    x=0;
                }

            }
        });
        prev.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(x!=0){
                    current.setImageResource(zdj.get(x-1));
                    x-=1;
                }else{
                    current.setImageResource(zdj.get(3));
                    x=3;
                }

            }
        });

    }
}