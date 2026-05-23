package com.example.campushub.entities;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(
        tableName = "Course",
        foreignKeys = @ForeignKey(
                entity = SemesterEntity.class,
                parentColumns = "SemesterId",
                childColumns = "SemesterId",
                onDelete = ForeignKey.CASCADE
        ),
        indices = {@Index("SemesterId")}   // ✅ ADD THIS
)
public class CourseEntity {

    @PrimaryKey(autoGenerate = true)
    private int CourseId;

    @NonNull
    private final String CourseCode;

    @NonNull
    private final String CourseName;

    private final int SemesterId;

    public CourseEntity(int CourseId, @NonNull String CourseCode, @NonNull String CourseName, int SemesterId) {
        this.CourseId = CourseId;
        this.CourseCode = CourseCode;
        this.CourseName = CourseName;
        this.SemesterId = SemesterId;
    }

    public int getCourseId() { return CourseId; }
    public void setCourseId(int courseId) { this.CourseId = courseId; }

    @NonNull
    public String getCourseCode() { return CourseCode; }

    @NonNull
    public String getCourseName() { return CourseName; }

    public int getSemesterId() { return SemesterId; }
}
