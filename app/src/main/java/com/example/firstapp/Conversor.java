package com.example.firstapp;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.w3c.dom.Text;

public class Conversor extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_conversor);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public void converter(View view) {

        // variables declaration
        double valorDolar;
        String valorDolarStr;
        double valorReal;
        String valorRealStr;
        double taxaConversao = 5.17;
        TextView resultado;
        EditText dolarInput;

        // find the components by id
        dolarInput = findViewById(R.id.inputDolar);
        resultado = findViewById(R.id.result);

        // catching the input value
        valorDolarStr = dolarInput.getText().toString().trim();

        if (valorDolarStr.isEmpty()) {
            // seting a result if the EditText field is null
            resultado.setText("Nenhum valor Inputado!");
            return;

        } else {
            // changing the text , for .
            valorDolarStr = valorDolarStr.replace(",", ".");

            // catching the dolar input value
            valorDolar = Double.parseDouble(valorDolarStr);

            // catching the brl value
            valorReal = valorDolar * taxaConversao;

            // transform to string
            valorRealStr = Double.toString(valorReal);

            // showing the results
            resultado.setText("R$ " + valorRealStr);
        }
    }
}