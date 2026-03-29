package com.example.pratica1_dispositivosmoveis;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private EditText campo1;
    private EditText campo2;
    private TextView textoDoResultado;
    private Button botao1;
    private Button botao2;
    private Button botao3;
    private Button botao4;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        campo1 = findViewById(R.id.etValor1);
        campo2 = findViewById(R.id.etValor2);
        textoDoResultado = findViewById(R.id.tvResultado);
        botao1 = findViewById(R.id.btnSomar);
        botao2 = findViewById(R.id.btnSubtrair);
        botao3 = findViewById(R.id.btnMultiplicar);
        botao4 = findViewById(R.id.btnDividir);

        botao1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String s1 = campo1.getText().toString();
                String s2 = campo2.getText().toString();
                if (!s1.equals("") && !s2.equals("")) {
                    double v1 = Double.parseDouble(s1);
                    double v2 = Double.parseDouble(s2);
                    double res = v1 + v2;
                    DecimalFormat df = new DecimalFormat("0.##########");
                    String finalResult = df.format(res);
                    textoDoResultado.setText("Resultado: " + finalResult);
                } else {
                    Toast.makeText(MainActivity.this, "Preencha os dois valores.", Toast.LENGTH_SHORT).show();
                }
            }
        });

        botao2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String s1 = campo1.getText().toString();
                String s2 = campo2.getText().toString();
                if (!s1.equals("") && !s2.equals("")) {
                    double v1 = Double.parseDouble(s1);
                    double v2 = Double.parseDouble(s2);
                    double res = v1 - v2;
                    DecimalFormat df = new DecimalFormat("0.##########");
                    String finalResult = df.format(res);
                    textoDoResultado.setText("Resultado: " + finalResult);
                } else {
                    Toast.makeText(MainActivity.this, "Preencha os dois valores.", Toast.LENGTH_SHORT).show();
                }
            }
        });

        botao3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String s1 = campo1.getText().toString();
                String s2 = campo2.getText().toString();
                if (!s1.equals("") && !s2.equals("")) {
                    double v1 = Double.parseDouble(s1);
                    double v2 = Double.parseDouble(s2);
                    double res = v1 * v2;
                    DecimalFormat df = new DecimalFormat("0.##########");
                    String finalResult = df.format(res);
                    textoDoResultado.setText("Resultado: " + finalResult);
                } else {
                    Toast.makeText(MainActivity.this, "Preencha os dois valores.", Toast.LENGTH_SHORT).show();
                }
            }
        });

        botao4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String s1 = campo1.getText().toString();
                String s2 = campo2.getText().toString();
                if (!s1.equals("") && !s2.equals("")) {
                    double v1 = Double.parseDouble(s1);
                    double v2 = Double.parseDouble(s2);
                    if (v2 != 0) {
                        double res = v1 / v2;
                        DecimalFormat df = new DecimalFormat("0.##########");
                        String finalResult = df.format(res);
                        textoDoResultado.setText("Resultado: " + finalResult);
                    } else {
                        textoDoResultado.setText("Resultado: ERROR");

                    }
                } else {
                    Toast.makeText(MainActivity.this, "Preencha os dois valores.", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
