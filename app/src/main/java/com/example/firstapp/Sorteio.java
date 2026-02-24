package com.example.firstapp;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class Sorteio extends AppCompatActivity {

    // declarando um objeto para o texto onde aparecerão os números
    private TextView numSort;
    private int valorSort;
    private String valorString;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_sorteio);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

    }

    public void sortear(View view) {
        // achando o objeto pelo id
        numSort = findViewById(R.id.numSorteio);

        Random rd = new Random();

        valorSort = rd.nextInt(100);
        valorString = Integer.toString(valorSort);

        numSort.setText(valorString);
    }
}