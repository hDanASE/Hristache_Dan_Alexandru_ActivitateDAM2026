package com.example.seminar4;

import androidx.room.Database;
import android.content.Context;

import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.seminar4.Sandwich;

@Database(entities={Sandwich.class},version=1)
public abstract class SandwichDatabase extends RoomDatabase {
    private static SandwichDatabase instance;

    public static synchronized SandwichDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(context.getApplicationContext(),
                    SandwichDatabase.class, "SandwichDatabase")
                    .allowMainThreadQueries().build();
        }
        return instance;
    }

    public abstract SandwichDAO sandwichDAO();
}
