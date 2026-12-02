package com.example.seminar10;

import androidx.room.Database;
import androidx.room.RoomDatabase;
@Database(entities={Sandwich.class},version=1)
public abstract class SandwichDatabase extends RoomDatabase {
    public abstract SandwichDAO sandwichDAO();
}
