package com.example.campushub.models;

public class VideoMaterial extends CourseMaterial {

    private final int videoDuration; // optional metadata

    public VideoMaterial(int materialId, String title, String materialUrl, String description, int lectureId, int videoDuration)
    {
        super(materialId, title, materialUrl, description, lectureId);
        this.videoDuration = videoDuration;
    }

    public int getVideoDuration()
    {
        return videoDuration;
    }

    @Override
    public String getMaterialType()
    {
        return "VIDEO";
    }
}
