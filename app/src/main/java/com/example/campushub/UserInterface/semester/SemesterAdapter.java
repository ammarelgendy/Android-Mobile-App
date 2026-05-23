package com.example.campushub.UserInterface.semester;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.campushub.R;
import com.example.campushub.entities.SemesterEntity;

import java.util.List;

public class SemesterAdapter extends RecyclerView.Adapter<SemesterViewHolder> {

    private List<SemesterEntity> semesters;
    private final OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(SemesterEntity semester);
    }

    public SemesterAdapter(List<SemesterEntity> semesters, OnItemClickListener listener) {
        this.semesters = semesters;
        this.listener = listener;
    }

    @NonNull
    @Override
    public SemesterViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_semester, parent, false);
        return new SemesterViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SemesterViewHolder holder, int position) {
        holder.bind(semesters.get(position), listener);
    }

    @Override
    public int getItemCount() {
        return semesters == null ? 0 : semesters.size();
    }

    public void updateList(List<SemesterEntity> newSemesters) {
        this.semesters = newSemesters;
        notifyDataSetChanged();
    }
}
