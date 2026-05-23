package com.example.campushub.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Query;

import com.example.campushub.entities.LectureEntity;

import java.util.List;

@Dao
public interface LectureDao {

    @Query("SELECT * FROM Lecture")
    LiveData<List<LectureEntity>> getAllLectures();

    @Query("SELECT * FROM Lecture WHERE CourseId = :courseId")
    LiveData<List<LectureEntity>> getLecturesByCourse(int courseId);

    @Query("SELECT * FROM Lecture WHERE LectureId = :lectureId")
    LiveData<LectureEntity> getLectureById(int lectureId);
}
