package com.example.campushub.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.campushub.data.dao.SemesterDao;
import com.example.campushub.data.database.CampusHubDatabase;
import com.example.campushub.entities.SemesterEntity;

import java.util.List;

public class SemesterViewModel extends AndroidViewModel {

    private final SemesterDao semesterDao;

    public SemesterViewModel(@NonNull Application application) {
        super(application);
        semesterDao = CampusHubDatabase.getInstance(application).semesterDao();
    }

    public LiveData<List<SemesterEntity>> getAllSemesters() {
        return semesterDao.getAllSemesters();
    }
}
