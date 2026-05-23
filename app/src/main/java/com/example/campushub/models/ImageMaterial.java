package com.example.campushub.models;

public class ImageMaterial extends CourseMaterial
{

    public ImageMaterial(int materialId, String title, String materialUrl, String description, int lectureId)
    {
        super(materialId, title, materialUrl, description, lectureId);
    }

    @Override
    public String getMaterialType()
    {
        return "IMAGE";
    }
}
