package com.example.campushub.entities;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(
        tableName = "CourseMaterial",
        foreignKeys = @ForeignKey(
                entity = LectureEntity.class,
                parentColumns = "LectureId",
                childColumns = "LectureId",
                onDelete = ForeignKey.CASCADE
        ),
        indices = {@Index("LectureId")}
)
public class CourseMaterialEntity {

    @PrimaryKey(autoGenerate = true)
    private int MaterialId;

    @NonNull
    private final String Title;

    @NonNull
    private final String MaterialUrl;

    @NonNull
    private final String Description;

    /** Must be: "PDF", "VIDEO", or "IMAGE" */
    @NonNull
    private final String MaterialType;

    private final int LectureId;

    public CourseMaterialEntity(
            int MaterialId,
            @NonNull String Title,
            @NonNull String MaterialUrl,
            @NonNull String Description,
            @NonNull String MaterialType,
            int LectureId
    ) {
        this.MaterialId = MaterialId;
        this.Title = Title;
        this.MaterialUrl = MaterialUrl;
        this.Description = Description;
        this.MaterialType = MaterialType;
        this.LectureId = LectureId;
    }

    public int getMaterialId() { return MaterialId; }
    public void setMaterialId(int materialId) { this.MaterialId = materialId; }

    @NonNull
    public String getTitle() { return Title; }

    @NonNull
    public String getMaterialUrl() { return MaterialUrl; }

    @NonNull
    public String getDescription() { return Description; }

    @NonNull
    public String getMaterialType() { return MaterialType; }

    public int getLectureId() { return LectureId; }
}
