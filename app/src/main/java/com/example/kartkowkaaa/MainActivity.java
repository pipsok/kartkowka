package com.example.kartkowkaaa;

import static android.view.View.INVISIBLE;
import static android.view.View.VISIBLE;

import android.opengl.Visibility;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private int[] zdjecia = {
            R.drawable.bryt,
            R.drawable.lysol,
            R.drawable.syjamski
    };
    private String[] opisy = {
            "Bardzo ladny brytyjski kotek",
            "bardzo brzydki lysy kocur",
            "bardzo ladny kot syjamski"
    };
    private int indeksaktualny = 0;
    private int idopisu = 0;
    private Button lewo;
    private Button prawo;
    private ImageView zdjecie;
    private Button opis;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        lewo = findViewById(R.id.button3);
        prawo = findViewById(R.id.button2);
        zdjecie = findViewById(R.id.imageView2);
        opis = findViewById(R.id.button);
        ustawObrazek();

        lewo.setOnClickListener(v -> {
            if (indeksaktualny > 0) {
                indeksaktualny--;
                idopisu--;
                opis.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        opis.setVisibility(INVISIBLE);
                    }
                });
            }
            ustawObrazek();

        });
        prawo.setOnClickListener(v -> {
            if (indeksaktualny < zdjecia.length - 1) {
                indeksaktualny++;
                idopisu++;
                opis.setVisibility(VISIBLE);
                opis.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        opis.setVisibility(INVISIBLE);
                    }
                });
            }
            ustawObrazek();

        });



    }
    private void ustawObrazek() {
        zdjecie.setImageResource(zdjecia[indeksaktualny]);
        opis.setText(opisy[idopisu]);
    }
}