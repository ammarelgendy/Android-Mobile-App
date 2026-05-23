package com.example.campushub.models;

public abstract class CourseMaterial
{

    private final int materialId;
    private final String title;
    private final String materialUrl;
    private final String description;
    private final int lectureId;

    protected CourseMaterial(int materialId, String title, String materialUrl, String description, int lectureId)
    {
        this.materialId = materialId;
        this.title = title;
        this.materialUrl = materialUrl;
        this.description = description;
        this.lectureId = lectureId;
    }

    public int getMaterialId()
    {
        return materialId;
    }

    public String getTitle()
    {
        return title;
    }

    public String getMaterialUrl()
    {
        return materialUrl;
    }

    public String getDescription()
    {
        return description;
    }

    public int getLectureId()
    {
        return lectureId;
    }


    public abstract String getMaterialType();
}
