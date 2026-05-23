package com.example.campushub.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Query;

import com.example.campushub.entities.SemesterEntity;

import java.util.List;

@Dao
public interface SemesterDao {

    @Query("SELECT * FROM Semester")
    LiveData<List<SemesterEntity>> getAllSemesters();

    @Query("SELECT * FROM Semester WHERE SemesterId = :semesterId")
    LiveData<SemesterEntity> getSemesterById(int semesterId);
}
