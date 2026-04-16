package com.example.ks_22241_goncharenkovi_v27;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Switch;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Statistic extends AppCompatActivity {

    private Button btnBack;
    private Switch switch1;
    private Switch switch2;
    private Switch switch3;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.statistic);

        btnBack = findViewById(R.id.btnBack);
        switch1 = findViewById(R.id.switch1);
        switch2 = findViewById(R.id.switch2);
        switch3 = findViewById(R.id.switch3);

        btnBack.setOnClickListener(v -> finish());

        switch1.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                Toast.makeText(Statistic.this, "Переключатель 1 включен", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(Statistic.this, "Переключатель 1 выключен", Toast.LENGTH_SHORT).show();
            }
        });

        switch2.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                Toast.makeText(Statistic.this, "Переключатель 2 включен", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(Statistic.this, "Переключатель 2 выключен", Toast.LENGTH_SHORT).show();
            }
        });

        switch3.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                Toast.makeText(Statistic.this, "Переключатель 3 включен", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(Statistic.this, "Переключатель 3 выключен", Toast.LENGTH_SHORT).show();
            }
        });
    }
}