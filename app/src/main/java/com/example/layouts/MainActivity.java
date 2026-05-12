package com.example.layouts;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private LinearLayout chatContainer;
    private EditText etMessage;
    private ScrollView scrollView;
    private int messageCount = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Инициализация элементов
        chatContainer = findViewById(R.id.chat_container);
        etMessage = findViewById(R.id.et_message);
        scrollView = findViewById(R.id.scroll_view);
        Button btnSend = findViewById(R.id.btn_send);

        // Добавляем демо-сообщения для проверки скролла
        addDemoMessages();

        // Обработчик нажатия на кнопку
        btnSend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendMessage();
            }
        });
    }

    // Демо-сообщения, чтобы скролл был заметен
    private void addDemoMessages() {
        String[] demoMessages = {
                "Привет! Как дела?",
                "Отлично! А у тебя?",
                "Тоже хорошо. Что делаешь?",
                "Изучаю Android разработку",
                "Круто! Это интересно",
                "Да, особенно верстка на XML",
                "Скролл работает отлично!",
                "Можно добавить много сообщений",
                "И они будут прокручиваться",
                "Это очень удобно для чатов",
                "Ещё одно сообщение",
                "И ещё одно, чтобы проверить скролл"
        };

        for (String msg : demoMessages) {
            addMessageToChat(msg);
        }
    }

    // Отправка сообщения из поля ввода
    private void sendMessage() {
        String message = etMessage.getText().toString().trim();

        if (!message.isEmpty()) {
            addMessageToChat(message);
            etMessage.setText(""); // Очищаем поле ввода

            // Автоматическая прокрутка вниз после добавления сообщения
            scrollView.post(new Runnable() {
                @Override
                public void run() {
                    scrollView.fullScroll(ScrollView.FOCUS_DOWN);
                }
            });
        }
    }

    // Добавление сообщения в чат
    private void addMessageToChat(String message) {
        // Создаём новый TextView динамически
        TextView textView = new TextView(this);

        // Форматируем сообщение с номером и временем
        messageCount++;
        String time = new SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(new Date());
        String formattedMessage = "[" + time + "] " + messageCount + ". " + message;

        textView.setText(formattedMessage);
        textView.setTextSize(16);
        textView.setPadding(0, 8, 0, 8);

        // Добавляем TextView в контейнер
        chatContainer.addView(textView);
    }
}