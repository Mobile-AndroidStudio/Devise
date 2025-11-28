package com.example.devise;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.*;

import com.example.devise.R;

public class MainActivity extends AppCompatActivity {

    EditText madInput, usdInput, euroInput;
    Button convertBtn, resetBtn;

    final double EURO_TO_MAD = 10.69;
    final double USD_TO_MAD = 9.85;
    final double USD_TO_EURO = 0.92;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        madInput = findViewById(R.id.madInput);
        usdInput = findViewById(R.id.usdInput);
        euroInput = findViewById(R.id.euroInput);
        convertBtn = findViewById(R.id.convertBtn);
        resetBtn = findViewById(R.id.resetBtn);

        convertBtn.setOnClickListener(v -> convert());
        resetBtn.setOnClickListener(v -> resetFields());
    }

    private void convert() {
        try {
            if (!madInput.getText().toString().isEmpty()) {
                double mad = Double.parseDouble(madInput.getText().toString());
                usdInput.setText(String.format("%.2f", mad / USD_TO_MAD));
                euroInput.setText(String.format("%.2f", mad / EURO_TO_MAD));
            } else if (!usdInput.getText().toString().isEmpty()) {
                double usd = Double.parseDouble(usdInput.getText().toString());
                madInput.setText(String.format("%.2f", usd * USD_TO_MAD));
                euroInput.setText(String.format("%.2f", usd * USD_TO_EURO));
            } else if (!euroInput.getText().toString().isEmpty()) {
                double euro = Double.parseDouble(euroInput.getText().toString());
                madInput.setText(String.format("%.2f", euro * EURO_TO_MAD));
                usdInput.setText(String.format("%.2f", euro / USD_TO_EURO));
            } else {
                Toast.makeText(this, "Veuillez saisir un montant", Toast.LENGTH_SHORT).show();
            }
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Entrée invalide", Toast.LENGTH_SHORT).show();
        }
    }

    private void resetFields() {
        madInput.setText("");
        usdInput.setText("");
        euroInput.setText("");
    }
}
