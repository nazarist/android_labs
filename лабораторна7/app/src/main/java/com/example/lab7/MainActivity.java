package com.example.lab7; // Перевірте пакет!

import androidx.appcompat.app.AppCompatActivity;
import android.content.ContentResolver;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;

public class MainActivity extends AppCompatActivity {

    ListView friendsList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        friendsList = findViewById(R.id.friendsList);

        // 1. Формуємо список колонок, які хочемо отримати
        String[] projection = {
                FriendsContract.Columns._ID,   // ID обов'язково потрібен для адаптера
                FriendsContract.Columns.NAME,  // Ім'я
                FriendsContract.Columns.PHONE  // Телефон
        };

        // 2. Отримуємо ContentResolver
        ContentResolver resolver = getContentResolver();

        // 3. Робимо запит до нашого Провайдера (query)
        // Це аналог SQL: SELECT * FROM friends
        Cursor cursor = resolver.query(
                FriendsContract.CONTENT_URI, // URI (адреса таблиці)
                projection,                  // Які колонки брати
                null,                        // WHERE (умова) - тут беремо всіх
                null,                        // Аргументи умови
                null                         // Сортування
        );

        // 4. Налаштовуємо адаптер для списку
        if (cursor != null) {
            // Звідки беремо дані (назви колонок у БД)
            String[] fromColumns = {
                    FriendsContract.Columns.NAME,
                    FriendsContract.Columns.PHONE
            };

            // Куди кладемо дані (ID текстових полів у стандартному макеті Android)
            // android.R.layout.simple_list_item_2 - це стандартний макет з двома рядками тексту
            int[] toViews = {
                    android.R.id.text1, // Верхній великий текст (для Імені)
                    android.R.id.text2  // Нижній менший текст (для Телефону)
            };

            // Створюємо адаптер
            SimpleCursorAdapter adapter = new SimpleCursorAdapter(
                    this,
                    android.R.layout.simple_list_item_2, // Стандартний дизайн рядка
                    cursor,
                    fromColumns,
                    toViews,
                    0
            );

            // 5. Прив'язуємо адаптер до ListView
            friendsList.setAdapter(adapter);
        }
    }
}