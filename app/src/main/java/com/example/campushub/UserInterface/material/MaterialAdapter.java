package com.example.campushub.UserInterface.material;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.campushub.R;
import com.example.campushub.entities.CourseMaterialEntity;

import java.util.List;

public class MaterialAdapter extends RecyclerView.Adapter<MaterialViewHolder> {

    public interface OnMaterialClickListener {
        void onMaterialClick(CourseMaterialEntity material);
    }

    public interface OnMaterialDownloadListener {
        void onDownloadClick(CourseMaterialEntity material);
    }

    private List<CourseMaterialEntity> materials;
    private final OnMaterialClickListener clickListener;
    private final OnMaterialDownloadListener downloadListener;

    public MaterialAdapter(List<CourseMaterialEntity> materials,
                           OnMaterialClickListener clickListener,
                           OnMaterialDownloadListener downloadListener) {
        this.materials = materials;
        this.clickListener = clickListener;
        this.downloadListener = downloadListener;
    }

    @NonNull
    @Override
    public MaterialViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_material, parent, false);
        return new MaterialViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MaterialViewHolder holder, int position) {
        holder.bind(materials.get(position), clickListener, downloadListener);
    }

    @Override
    public int getItemCount() {
        return materials == null ? 0 : materials.size();
    }

    public void updateList(List<CourseMaterialEntity> newMaterials) {
        this.materials = newMaterials;
        notifyDataSetChanged();
    }
}
