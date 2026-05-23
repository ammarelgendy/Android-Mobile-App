package com.example.campushub.UserInterface.lecture;

import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.campushub.R;
import com.example.campushub.entities.LectureEntity;

public class LectureViewHolder extends RecyclerView.ViewHolder {

    private final TextView textLectureTitle;
    private final TextView textLectureNumber;

    public LectureViewHolder(@NonNull View itemView) {
        super(itemView);
        textLectureTitle = itemView.findViewById(R.id.textLectureTitle);
        textLectureNumber = itemView.findViewById(R.id.textLectureNumber);
    }

    public void bind(final LectureEntity lecture, final LectureAdapter.OnItemClickListener listener) {
        textLectureTitle.setText(lecture.getTitle());
        textLectureNumber.setText("Lecture " + lecture.getLectureNumber());

        itemView.setOnClickListener(v -> {
            if (listener == null) return;
            if (getAdapterPosition() == RecyclerView.NO_POSITION) return;
            listener.onItemClick(lecture);
        });
    }
}
