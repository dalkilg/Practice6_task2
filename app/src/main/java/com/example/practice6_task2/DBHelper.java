package com.example.practice6_task2;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBHelper extends SQLiteOpenHelper {

    public DBHelper(Context context) {
        super(context, "books.db", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Создаём таблицу книг
        db.execSQL("CREATE TABLE books (" +
                "_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "title TEXT," +
                "author TEXT)");

        // Добавляем тестовые данные
        db.execSQL("INSERT INTO books (title, author) VALUES ('Война и мир', 'Толстой')");
        db.execSQL("INSERT INTO books (title, author) VALUES ('Преступление и наказание', 'Достоевский')");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS books");
        onCreate(db);
    }
}
