package com.example.campushub.UserInterface.material;

import android.app.DownloadManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;

import com.example.campushub.R;
import com.example.campushub.entities.CourseMaterialEntity;
import com.example.campushub.viewmodel.CourseMaterialViewModel;

import java.util.ArrayList;

public class MaterialListFragment extends Fragment {

    private CourseMaterialViewModel materialViewModel;
    private MaterialAdapter materialAdapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_material_list, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        int lectureId = requireArguments().getInt("lectureId");

        RecyclerView rvMaterials = view.findViewById(R.id.rvMaterials);
        TextView tvEmpty = view.findViewById(R.id.tvEmptyMaterials);

        materialAdapter = new MaterialAdapter(
                new ArrayList<>(),
                this::openMaterial,
                this::downloadMaterial
        );

        rvMaterials.setAdapter(materialAdapter);

        materialViewModel = new ViewModelProvider(this).get(CourseMaterialViewModel.class);

        materialViewModel.getMaterialsByLecture(lectureId).observe(getViewLifecycleOwner(), materials -> {
            materialAdapter.updateList(materials);

            boolean empty = (materials == null || materials.isEmpty());
            tvEmpty.setVisibility(empty ? View.VISIBLE : View.GONE);
            rvMaterials.setVisibility(empty ? View.GONE : View.VISIBLE);
        });
    }

    private void openMaterial(CourseMaterialEntity material) {
        String type = material.getMaterialType();
        String url = material.getMaterialUrl();

        if (url == null || url.trim().isEmpty()) {
            Toast.makeText(requireContext(), "Material link is empty", Toast.LENGTH_SHORT).show();
            return;
        }

        Uri uri = Uri.parse(url);

        try {
            Intent intent = new Intent(Intent.ACTION_VIEW);

            // If it's a YouTube link, open as a web page
            if (url.contains("youtube.com") || url.contains("youtu.be")) {
                intent.setData(uri);
            } else if ("PDF".equalsIgnoreCase(type)) {
                intent.setDataAndType(uri, "application/pdf");
            } else if ("IMAGE".equalsIgnoreCase(type)) {
                intent.setDataAndType(uri, "image/*");
            } else if ("VIDEO".equalsIgnoreCase(type)) {
                intent.setDataAndType(uri, "video/*");
            } else {
                intent.setData(uri);
            }

            intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);

            startActivity(Intent.createChooser(intent, "Open with"));

        } catch (Exception e) {
            Toast.makeText(requireContext(), "No app found to open this material", Toast.LENGTH_SHORT).show();
        }
    }


    private void downloadMaterial(CourseMaterialEntity material) {
        try {
            Uri uri = Uri.parse(material.getMaterialUrl());

            String ext;
            String type = material.getMaterialType();
            if ("PDF".equalsIgnoreCase(type)) ext = ".pdf";
            else if ("IMAGE".equalsIgnoreCase(type)) ext = ".jpg";
            else if ("VIDEO".equalsIgnoreCase(type)) ext = ".mp4";
            else ext = "";

            String safeName = material.getTitle().replaceAll("[\\\\/:*?\"<>|]", "_") + ext;

            DownloadManager.Request request = new DownloadManager.Request(uri);
            request.setTitle(material.getTitle());
            request.setDescription("Downloading " + material.getTitle());
            request.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED);
            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, safeName);

            DownloadManager manager =
                    (DownloadManager) requireContext().getSystemService(Context.DOWNLOAD_SERVICE);

            if (manager != null) manager.enqueue(request);

        } catch (Exception e) {
            Toast.makeText(requireContext(), "Download failed", Toast.LENGTH_SHORT).show();
        }
    }
}
