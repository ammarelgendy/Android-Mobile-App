package com.example.campushub.data.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.campushub.data.dao.CourseDao;
import com.example.campushub.data.dao.CourseMaterialDao;
import com.example.campushub.data.dao.LectureDao;
import com.example.campushub.data.dao.SemesterDao;
import com.example.campushub.entities.CourseEntity;
import com.example.campushub.entities.CourseMaterialEntity;
import com.example.campushub.entities.LectureEntity;
import com.example.campushub.entities.SemesterEntity;

@Database(
        entities = {SemesterEntity.class, CourseEntity.class, LectureEntity.class, CourseMaterialEntity.class},
        version = 8,                 // ✅ changed from 1 to 2
        exportSchema = false
)
public abstract class CampusHubDatabase extends RoomDatabase {

    private static volatile CampusHubDatabase INSTANCE;

    public abstract SemesterDao semesterDao();
    public abstract CourseDao courseDao();
    public abstract LectureDao lectureDao();
    public abstract CourseMaterialDao courseMaterialDao();

    public static CampusHubDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (CampusHubDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                                    context.getApplicationContext(),
                                    CampusHubDatabase.class,
                                    "Project1.db"
                            )
                            .createFromAsset("Project1.db")
                            .fallbackToDestructiveMigration()
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}
