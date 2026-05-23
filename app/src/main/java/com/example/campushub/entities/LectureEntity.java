package com.example.campushub.entities;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(
        tableName = "Lecture",
        foreignKeys = @ForeignKey(
                entity = CourseEntity.class,
                parentColumns = "CourseId",
                childColumns = "CourseId",
                onDelete = ForeignKey.CASCADE
        ),
        indices = {@Index("CourseId")}
)
public class LectureEntity {

    @PrimaryKey(autoGenerate = true)
    private int LectureId;

    @NonNull
    private final String Title;

    private final int LectureNumber;
    private final int CourseId;

    public LectureEntity(int LectureId, @NonNull String Title, int LectureNumber, int CourseId) {
        this.LectureId = LectureId;
        this.Title = Title;
        this.LectureNumber = LectureNumber;
        this.CourseId = CourseId;
    }

    public int getLectureId() { return LectureId; }
    public void setLectureId(int lectureId) { this.LectureId = lectureId; }

    @NonNull
    public String getTitle() { return Title; }

    public int getLectureNumber() { return LectureNumber; }
    public int getCourseId() { return CourseId; }
}
