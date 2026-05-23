package com.example.campushub.UserInterface.semester;

import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.campushub.R;
import com.example.campushub.entities.SemesterEntity;

public class SemesterViewHolder extends RecyclerView.ViewHolder {

    private final TextView semesterNumberText;

    public SemesterViewHolder(@NonNull View itemView) {
        super(itemView);
        semesterNumberText = itemView.findViewById(R.id.textSemesterNumber);
    }

    public void bind(final SemesterEntity semester, final SemesterAdapter.OnItemClickListener listener) {
        semesterNumberText.setText("Semester " + semester.getSemesterNumber());

        itemView.setOnClickListener(v -> {
            if (listener == null) return;
            if (getAdapterPosition() == RecyclerView.NO_POSITION) return;
            listener.onItemClick(semester);
        });
    }
}
