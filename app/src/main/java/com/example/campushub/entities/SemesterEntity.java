package com.example.campushub.entities;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "Semester")
public class SemesterEntity
{

    @PrimaryKey(autoGenerate = true)
    private int SemesterId;

    private final int SemesterNumber;

    public SemesterEntity(int SemesterId, int SemesterNumber) {
        this.SemesterId = SemesterId;
        this.SemesterNumber = SemesterNumber;
    }

    public int getSemesterId() {
        return SemesterId;
    }

    public void setSemesterId(int semesterId) {
        this.SemesterId = semesterId;
    }

    public int getSemesterNumber() {
        return SemesterNumber;
    }
}
