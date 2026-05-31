package com.example.practice6_task2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import com.example.practice6_task2.User;
import com.google.gson.Gson;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;

public class MainActivity extends AppCompatActivity {

    // Имя файла в котором будем хранить JSON
    private static final String FILE_NAME = "user_data.json";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText editName  = findViewById(R.id.editName);
        EditText editAge   = findViewById(R.id.editAge);
        EditText editEmail = findViewById(R.id.editEmail);
        TextView txtResult = findViewById(R.id.txtResult);
        Button btnSave     = findViewById(R.id.btnSaveJson);
        Button btnLoad     = findViewById(R.id.btnLoadJson);

        // --- Кнопка СОХРАНИТЬ ---
        // Берём данные из полей, создаём User, сериализуем в JSON и пишем в файл
        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name  = editName.getText().toString();
                int age      = Integer.parseInt(editAge.getText().toString());
                String email = editEmail.getText().toString();

                // Создаём объект пользователя
                User user = new User(name, age, email);

                // Преобразуем объект в JSON строку
                Gson gson = new Gson();
                String jsonString = gson.toJson(user);

                // Записываем JSON строку в файл
                try {
                    FileOutputStream fos = openFileOutput(FILE_NAME, MODE_PRIVATE);
                    fos.write(jsonString.getBytes());
                    fos.close();
                    txtResult.setText("Сохранено в файл:\n" + jsonString);
                } catch (Exception e) {
                    txtResult.setText("Ошибка сохранения: " + e.getMessage());
                }
            }
        });

        // --- Кнопка ЗАГРУЗИТЬ ---
        // Читаем JSON из файла и десериализуем обратно в объект User
        btnLoad.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    // Читаем файл построчно
                    FileInputStream fis = openFileInput(FILE_NAME);
                    BufferedReader reader = new BufferedReader(new InputStreamReader(fis));
                    StringBuilder sb = new StringBuilder();
                    String line;
                    while ((line = reader.readLine()) != null) {
                        sb.append(line);
                    }
                    reader.close();

                    // Преобразуем JSON строку обратно в объект User
                    Gson gson = new Gson();
                    User user = gson.fromJson(sb.toString(), User.class);

                    // Выводим данные по полям
                    editName.setText(user.name);
                    editAge.setText(String.valueOf(user.age));
                    editEmail.setText(user.email);

                    txtResult.setText(
                            "Загружено из файла:\n" +
                                    "Имя: " + user.name + "\n" +
                                    "Возраст: " + user.age + "\n" +
                                    "Email: " + user.email
                    );
                } catch (Exception e) {
                    txtResult.setText("Ошибка загрузки: " + e.getMessage());
                }
            }
        });
    }
}