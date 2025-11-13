package com.example.akentev_p_database;

import androidx.appcompat.app.AppCompatActivity;

import android.widget.SimpleCursorAdapter;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.ListView;

public class MainActivity extends AppCompatActivity {

    ListView sqlList;
    DatabaseHelper databaseHelper;
    SQLiteDatabase db;
    Cursor sqlCursor;
    SimpleCursorAdapter sqlAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        sqlList = findViewById(R.id.list);

        databaseHelper = new DatabaseHelper(getApplicationContext());
        databaseHelper.create_db();

        findViewById(R.id.button1).setOnClickListener(v -> {
            currentCategory = 3;
            loadData();
        });
        findViewById(R.id.button2).setOnClickListener(v -> {
            currentCategory = 2;
            loadData();
        });
        findViewById(R.id.button3).setOnClickListener(v -> {
            currentCategory = 1;
            loadData();
        });
    }
    private Integer currentCategory = 0;

    private void loadData() {
        if (currentCategory == 0) {
            return;
        }

        db = databaseHelper.open();
        String query = "SELECT * FROM " + DatabaseHelper.TABLE + " WHERE id_category = ?";

        String categoryString = String.valueOf(currentCategory);
        sqlCursor = db.rawQuery(query, new String[]{categoryString});

        String[] headers = new String[]{DatabaseHelper.COLUMN_NAME, DatabaseHelper.COLUMN_DESC, DatabaseHelper.COLUMN_PRICE};
        sqlAdapter = new SimpleCursorAdapter(this, R.layout.listview_item,
                sqlCursor, headers, new int[]{R.id.text1, R.id.text2, R.id.text3}, 0);
        sqlList.setAdapter(sqlAdapter);
    }

}