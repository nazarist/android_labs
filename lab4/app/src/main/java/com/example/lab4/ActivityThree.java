package com.example.lab4;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.graphics.Color;

public class ActivityThree extends AppCompatActivity implements View.OnClickListener {

    Button btnNext;
    TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_three);

        tvResult = findViewById(R.id.tvResult);
        btnNext = findViewById(R.id.btnNext);
        btnNext.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.btnNext) {

            Intent intent = new Intent(this, ActivityFour.class);
            startActivity(intent);
        }
    }

    public void wrongAnswer(View v) {
        tvResult.setText("Помилка!");
        tvResult.setTextColor(Color.RED);
    }

    public void correctAnswer(View v) {
        tvResult.setText("Точно! Папка manifests.");
        tvResult.setTextColor(Color.GREEN);
    }
}