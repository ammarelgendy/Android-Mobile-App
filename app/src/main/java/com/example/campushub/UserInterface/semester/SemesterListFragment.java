package com.example.campushub.UserInterface.semester;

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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.campushub.R;
import com.example.campushub.viewmodel.SemesterViewModel;

import java.util.ArrayList;

public class SemesterListFragment extends Fragment {

    private SemesterViewModel semesterViewModel;
    private SemesterAdapter semesterAdapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_semester_list, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        RecyclerView recyclerView = view.findViewById(R.id.recyclerView);
        TextView tvEmpty = view.findViewById(R.id.tvEmptySemesters); // must exist in XML

        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));

        semesterAdapter = new SemesterAdapter(new ArrayList<>(), semester -> {
            Bundle bundle = new Bundle();
            bundle.putInt("semesterId", semester.getSemesterId());

            Navigation.findNavController(view)
                    .navigate(R.id.action_semesterListFragment_to_courseListFragment, bundle);
        });

        recyclerView.setAdapter(semesterAdapter);

        semesterViewModel = new ViewModelProvider(this).get(SemesterViewModel.class);

        semesterViewModel.getAllSemesters().observe(getViewLifecycleOwner(), semesters -> {
            semesterAdapter.updateList(semesters);

            boolean empty = (semesters == null || semesters.isEmpty());
            tvEmpty.setVisibility(empty ? View.VISIBLE : View.GONE);
            recyclerView.setVisibility(empty ? View.GONE : View.VISIBLE);
        });
    }
}
