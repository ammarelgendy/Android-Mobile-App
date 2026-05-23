package com.example.campushub.models;

import java.util.List;
public class Lecture
{
    private final int LectureId;
    private final String Title;
    private final int LectureNumber;

    private final int CourseId;

    public Lecture(int LectureId, String Title, int LectureNumber, int CourseId) {
        this.LectureId = LectureId;
        this.Title = Title;
        this.LectureNumber = LectureNumber;
        this.CourseId = CourseId;
    }

    public int getLectureId()
    {
        return LectureId;
    }

    public String getTitle()
    {
        return Title;
    }

    public int getLectureNumber()
    {
        return LectureNumber;
    }

    public int getCourseId()
    {
        return CourseId;
    }
}
