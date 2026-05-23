package com.example.campushub.models;
import java.util.List;
public class Course
{
    private final int CourseId;
    private final String CourseCode;
    private final String CourseName;
    private final int SemesterId;
    private final List<Lecture> lectures;
    public Course(int CourseId, String CourseCode, String CourseName, int SemesterId,List<Lecture> lectures) {
        this.CourseId = CourseId;
        this.CourseCode = CourseCode;
        this.CourseName = CourseName;
        this.SemesterId = SemesterId;
        this.lectures=lectures;
    }

    public int getCourseId()
    {
        return CourseId;
    }

    public String getCourseCode()
    {
        return CourseCode;
    }

    public String getCourseName()
    {
        return CourseName;
    }

    public int getSemesterId()
    {
        return SemesterId;
    }

    public List<Lecture> getLectures()
    {
        return lectures;
    }
}
