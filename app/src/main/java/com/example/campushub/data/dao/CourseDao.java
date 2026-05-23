package com.example.campushub.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Query;

import com.example.campushub.entities.CourseEntity;

import java.util.List;

@Dao
public interface CourseDao {

    @Query("SELECT * FROM Course")
    LiveData<List<CourseEntity>> getAllCourses();

    @Query("SELECT * FROM Course WHERE SemesterId = :semesterId")
    LiveData<List<CourseEntity>> getCoursesBySemester(int semesterId);

    @Query("SELECT * FROM Course WHERE CourseId = :courseId")
    LiveData<CourseEntity> getCourseById(int courseId);
}
