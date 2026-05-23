package com.example.campushub.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.campushub.data.dao.CourseDao;
import com.example.campushub.data.database.CampusHubDatabase;
import com.example.campushub.entities.CourseEntity;

import java.util.List;

public class CourseViewModel extends AndroidViewModel {

    private final CourseDao courseDao;

    public CourseViewModel(@NonNull Application application) {
        super(application);
        courseDao = CampusHubDatabase.getInstance(application).courseDao();
    }

    public LiveData<List<CourseEntity>> getCoursesBySemester(int semesterId) {
        return courseDao.getCoursesBySemester(semesterId);
    }

    public LiveData<List<CourseEntity>> getAllCourses() {
        return courseDao.getAllCourses();
    }

    public LiveData<CourseEntity> getCourseById(int courseId) {
        return courseDao.getCourseById(courseId);
    }
}
