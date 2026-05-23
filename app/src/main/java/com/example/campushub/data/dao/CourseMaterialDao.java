package com.example.campushub.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Query;

import com.example.campushub.entities.CourseMaterialEntity;

import java.util.List;

@Dao
public interface CourseMaterialDao {

    @Query("SELECT * FROM CourseMaterial")
    LiveData<List<CourseMaterialEntity>> getAllMaterials();

    @Query("SELECT * FROM CourseMaterial WHERE LectureId = :lectureId")
    LiveData<List<CourseMaterialEntity>> getMaterialsByLecture(int lectureId);

    @Query("SELECT * FROM CourseMaterial WHERE MaterialId = :materialId")
    LiveData<CourseMaterialEntity> getMaterialById(int materialId);
}
