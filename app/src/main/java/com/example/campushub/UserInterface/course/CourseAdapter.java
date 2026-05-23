package com.example.campushub.UserInterface.course;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.campushub.R;
import com.example.campushub.entities.CourseEntity;

import java.util.List;

public class CourseAdapter extends RecyclerView.Adapter<CourseViewHolder> {

    private List<CourseEntity> courses;
    private final OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(CourseEntity course);
    }

    public CourseAdapter(List<CourseEntity> courses, OnItemClickListener listener) {
        this.courses = courses;
        this.listener = listener;
    }

    @NonNull
    @Override
    public CourseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_course, parent, false);
        return new CourseViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CourseViewHolder holder, int position) {
        holder.bind(courses.get(position), listener);
    }

    @Override
    public int getItemCount() {
        return courses == null ? 0 : courses.size();
    }

    public void updateList(List<CourseEntity> newCourses) {
        this.courses = newCourses;
        notifyDataSetChanged();
    }
}
