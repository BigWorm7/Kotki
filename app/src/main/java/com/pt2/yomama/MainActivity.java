package com.pt2.yomama;

import android.graphics.Color;
import android.media.Image;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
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
    EditText et;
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
        et = findViewById(R.id.editTextText);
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
                    x+=1;
                }else{
                    x=0;
                }
                current.setImageResource(zdj.get(x));
            }
        });
        prev.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(x!=0){
                    x-=1;
                }else{
                    x=3;
                }
                current.setImageResource(zdj.get(x));
            }
        });


        et.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable editable) {

            }

            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                String cos = et.getText().toString();
                if(cos.equals("")){

                }else{
                    int cos2 = Integer.parseInt(cos);
                    if(cos2<5 && cos2>0){
                        current.setImageResource(zdj.get(cos2-1));
                    }
                }
            }
        });
    }
}