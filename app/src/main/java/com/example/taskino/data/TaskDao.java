package com.example.taskino.data;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Delete;


import com.example.taskino.model.Task;

import java.util.List;

@Dao
public interface TaskDao {

    @Insert
    void insert(Task task);

    @Query("SELECT * FROM tasks ORDER BY time ASC")
    List<Task> getAllTasks();

    @Delete
    void delete(Task task);

}
