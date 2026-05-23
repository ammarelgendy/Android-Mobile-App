package com.example.campushub.UserInterface.lecture;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.campushub.R;
import com.example.campushub.entities.LectureEntity;

import java.util.List;

public class LectureAdapter extends RecyclerView.Adapter<LectureViewHolder> {

    private List<LectureEntity> lectures;
    private final OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(LectureEntity lecture);
    }

    public LectureAdapter(List<LectureEntity> lectures, OnItemClickListener listener) {
        this.lectures = lectures;
        this.listener = listener;
    }

    @NonNull
    @Override
    public LectureViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_lecture, parent, false);
        return new LectureViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull LectureViewHolder holder, int position) {
        holder.bind(lectures.get(position), listener);
    }

    @Override
    public int getItemCount() {
        return lectures == null ? 0 : lectures.size();
    }

    public void updateList(List<LectureEntity> newLectures) {
        this.lectures = newLectures;
        notifyDataSetChanged();
    }
}

