package com.example.campushub.UserInterface.lecture;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.RecyclerView;

import com.example.campushub.R;
import com.example.campushub.viewmodel.LectureViewModel;

import java.util.ArrayList;

public class LectureListFragment extends Fragment {

    private LectureViewModel lectureViewModel;
    private LectureAdapter lectureAdapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_lecture_list, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        int courseId = requireArguments().getInt("courseId"); // from CourseListFragment

        RecyclerView rvLectures = view.findViewById(R.id.rvLectures);
        TextView tvEmpty = view.findViewById(R.id.tvEmptyLectures);

        lectureAdapter = new LectureAdapter(new ArrayList<>(), lecture -> {
            Bundle bundle = new Bundle();
            bundle.putInt("lectureId", lecture.getLectureId());

            // Change this id if your nav_graph uses a different action name
            Navigation.findNavController(view)
                    .navigate(R.id.action_lectureListFragment_to_materialListFragment, bundle);
        });

        rvLectures.setAdapter(lectureAdapter);

        lectureViewModel = new ViewModelProvider(this).get(LectureViewModel.class);

        lectureViewModel.getLecturesByCourse(courseId).observe(getViewLifecycleOwner(), lectures -> {
            lectureAdapter.updateList(lectures);

            boolean empty = (lectures == null || lectures.isEmpty());
            tvEmpty.setVisibility(empty ? View.VISIBLE : View.GONE);
            rvLectures.setVisibility(empty ? View.GONE : View.VISIBLE);
        });
    }
}
