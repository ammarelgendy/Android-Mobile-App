package com.example.campushub.UserInterface.material;

import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.campushub.R;
import com.example.campushub.entities.CourseMaterialEntity;

public class MaterialViewHolder extends RecyclerView.ViewHolder {

    private final TextView textMaterialTitle;
    private final TextView textMaterialType;
    private final ImageButton btnDownload;

    public MaterialViewHolder(@NonNull View itemView) {
        super(itemView);
        textMaterialTitle = itemView.findViewById(R.id.textMaterialTitle);
        textMaterialType = itemView.findViewById(R.id.textMaterialType);
        btnDownload = itemView.findViewById(R.id.btnDownload);
    }

    public void bind(CourseMaterialEntity material,
                     MaterialAdapter.OnMaterialClickListener clickListener,
                     MaterialAdapter.OnMaterialDownloadListener downloadListener) {

        textMaterialTitle.setText(material.getTitle());
        textMaterialType.setText(material.getMaterialType());

        itemView.setOnClickListener(v -> {
            if (clickListener == null) return;
            if (getAdapterPosition() == RecyclerView.NO_POSITION) return;
            clickListener.onMaterialClick(material);
        });

        btnDownload.setOnClickListener(v -> {
            if (downloadListener == null) return;
            downloadListener.onDownloadClick(material);
        });
    }
}
