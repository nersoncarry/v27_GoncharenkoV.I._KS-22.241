package com.example.ks_22241_goncharenkovi_v27;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class News_feed extends AppCompatActivity {

    private Button btnOpenThird;
    private Button btnOpenMap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.news_feed);

        btnOpenThird = findViewById(R.id.btnOpenThird);
        btnOpenMap = findViewById(R.id.btnOpenMap);

        btnOpenThird.setOnClickListener(v -> {
            Intent intent = new Intent(News_feed.this, Statistic.class);
            startActivity(intent);
        });

        btnOpenMap.setOnClickListener(v -> {
            Uri uri = Uri.parse("geo:55.0415,82.9346?q=Новосибирск");
            Intent intent = new Intent(Intent.ACTION_VIEW, uri);

            if (intent.resolveActivity(getPackageManager()) != null) {
                startActivity(intent);
            } else {
                Toast.makeText(News_feed.this, "Приложение карт не найдено", Toast.LENGTH_SHORT).show();
            }
        });
    }
}