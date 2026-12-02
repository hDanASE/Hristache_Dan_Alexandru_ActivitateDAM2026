package com.example.seminar10;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.room.Room;

import java.util.List;

public class MainActivity extends AppCompatActivity {
    private static SandwichDatabase database;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        database = Room.databaseBuilder(
                this,
                SandwichDatabase.class,
                "SandwichDatabase"
        ).allowMainThreadQueries().build();
    }
    public void selectMethod(View view) {
        List<Sandwich> sandwichuri=database.sandwichDAO().getAllSandwich();
        Toast.makeText(this, sandwichuri.toString(), Toast.LENGTH_SHORT).show();
    }

    public void insertMethod(View view) {
        Sandwich sandwich=new Sandwich("Sandwich 1",25.6,false,"mare","alba", 4.5F,false);
        database.sandwichDAO().insertSandwich(sandwich);
    }
}