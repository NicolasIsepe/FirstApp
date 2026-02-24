package com.example.firstapp;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private ImageView objAndroid;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main); //Mostra em qual tela esse metodo está ligado
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        objAndroid = findViewById(R.id.imgAndroid);

        //Forma implicita de utilizar um metodo
        objAndroid.setOnClickListener( view -> {
            // Mensagem toast (nao pode ser modificada)
            Toast.makeText(this, "Ops... Clicou", Toast.LENGTH_LONG).show();
            objAndroid.setVisibility(View.INVISIBLE);
        });

//        //Forma explicita de utilizar um metodo
//        objAndroid.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                // Colocar a mensagem aqui
//            }
//        });
//
    }

    public void volta(View view) {
        objAndroid.setVisibility(View.VISIBLE);
    }
}