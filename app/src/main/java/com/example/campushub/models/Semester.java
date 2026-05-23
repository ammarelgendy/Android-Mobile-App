package com.example.campushub.models;
import java.util.List;



   public class Semester
   {
  private final int SemesterId;
    private final int SemesterNumber;

    public Semester(int SemesterId, int SemesterNumber)
    {
        this.SemesterId = SemesterId;
        this.SemesterNumber = SemesterNumber;

    }

    public int getSemesterNumber()
    {
        return SemesterNumber;
    }


    public int getSemesterId()
    {
        return SemesterId;
    }
}
