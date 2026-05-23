package com.example.campushub.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.campushub.data.dao.CourseMaterialDao;
import com.example.campushub.data.database.CampusHubDatabase;
import com.example.campushub.entities.CourseMaterialEntity;

import java.util.List;

public class CourseMaterialViewModel extends AndroidViewModel {

    private final CourseMaterialDao materialDao;

    public CourseMaterialViewModel(@NonNull Application application) {
        super(application);
        materialDao = CampusHubDatabase.getInstance(application).courseMaterialDao();
    }

    public LiveData<List<CourseMaterialEntity>> getMaterialsByLecture(int lectureId) {
        return materialDao.getMaterialsByLecture(lectureId);
    }

    public LiveData<List<CourseMaterialEntity>> getAllMaterials() {
        return materialDao.getAllMaterials();
    }

    public LiveData<CourseMaterialEntity> getMaterialById(int materialId) {
        return materialDao.getMaterialById(materialId);
    }
}
