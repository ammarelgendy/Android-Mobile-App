package com.example.campushub.models;

public class PdfMaterial extends CourseMaterial
{

    public PdfMaterial(int materialId, String title, String materialUrl, String description, int lectureId)
    {
        super(materialId, title, materialUrl, description, lectureId);
    }

    @Override
    public String getMaterialType() {
        return "PDF";
    }
}
