package com.example.campushub.UserInterface.course;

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
import com.example.campushub.viewmodel.CourseViewModel;

import java.util.ArrayList;

public class CourseListFragment extends Fragment {

    private CourseViewModel courseViewModel;
    private CourseAdapter courseAdapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_course_list, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        int semesterId = requireArguments().getInt("semesterId"); // from SemesterListFragment

        RecyclerView rvCourses = view.findViewById(R.id.rvCourses);
        TextView tvEmpty = view.findViewById(R.id.tvEmptyCourses);

        courseAdapter = new CourseAdapter(new ArrayList<>(), course -> {
            Bundle bundle = new Bundle();
            bundle.putInt("courseId", course.getCourseId());

            Navigation.findNavController(view)
                    .navigate(R.id.action_courseListFragment_to_lectureListFragment, bundle);
        });

        rvCourses.setAdapter(courseAdapter);

        courseViewModel = new ViewModelProvider(this).get(CourseViewModel.class);

        courseViewModel.getCoursesBySemester(semesterId).observe(getViewLifecycleOwner(), courses -> {
            courseAdapter.updateList(courses);

            boolean empty = (courses == null || courses.isEmpty());
            tvEmpty.setVisibility(empty ? View.VISIBLE : View.GONE);
            rvCourses.setVisibility(empty ? View.GONE : View.VISIBLE);
        });
    }
}
