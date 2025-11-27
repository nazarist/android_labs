package com.example.lab1;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Знаходимо наші елементи на екрані за їх ID
        TextView textElement = findViewById(R.id.helloTextView);
        Button buttonElement = findViewById(R.id.myButton);

        // 2. Додаємо слухач натискання (що робити, коли клікнули)
        buttonElement.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Змінюємо текст напису
                textElement.setText("Все працює!");

                // Показуємо спливаюче повідомлення (Toast) знизу екрана
                Toast.makeText(MainActivity.this, "Вітаю, це твій перший код!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}