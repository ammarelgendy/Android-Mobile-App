package com.example.campushub.UserInterface.course;

import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.campushub.R;
import com.example.campushub.entities.CourseEntity;

public class CourseViewHolder extends RecyclerView.ViewHolder {

    private final TextView textCourseName;
    private final TextView textCourseCode;

    public CourseViewHolder(@NonNull View itemView)
    {
        super(itemView);
        textCourseName = itemView.findViewById(R.id.textCourseName);
        textCourseCode = itemView.findViewById(R.id.textCourseCode);
    }

    public void bind(final CourseEntity course, final CourseAdapter.OnItemClickListener listener) {
        textCourseName.setText(course.getCourseName());
        textCourseCode.setText(course.getCourseCode() == null ? "" : course.getCourseCode());

        itemView.setOnClickListener(v -> {
            if (listener == null) return;
            if (getAdapterPosition() == RecyclerView.NO_POSITION) return;
            listener.onItemClick(course);
        });
    }
}
