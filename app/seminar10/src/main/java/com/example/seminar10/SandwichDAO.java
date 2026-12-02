package com.example.seminar10;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface SandwichDAO {
    @Insert
    void insertSandwich(Sandwich sandwich);
    @Query("SELECT * FROM Sandwich")
    List<Sandwich> getAllSandwich();
    @Update
    void update(Sandwich sandwich);
    @Delete
    void delete(Sandwich sandwich);
}
