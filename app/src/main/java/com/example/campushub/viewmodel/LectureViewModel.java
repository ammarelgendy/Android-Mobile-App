package com.example.campushub.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.campushub.data.dao.LectureDao;
import com.example.campushub.data.database.CampusHubDatabase;
import com.example.campushub.entities.LectureEntity;

import java.util.List;

public class LectureViewModel extends AndroidViewModel {

    private final LectureDao lectureDao;

    public LectureViewModel(@NonNull Application application) {
        super(application);
        lectureDao = CampusHubDatabase.getInstance(application).lectureDao();
    }

    public LiveData<List<LectureEntity>> getLecturesByCourse(int courseId) {
        return lectureDao.getLecturesByCourse(courseId);
    }

    public LiveData<List<LectureEntity>> getAllLectures() {
        return lectureDao.getAllLectures();
    }

    public LiveData<LectureEntity> getLectureById(int lectureId) {
        return lectureDao.getLectureById(lectureId);
    }
}
