package com.example.myapplication;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;

import com.example.myapplication.databinding.Fragment3Binding;

public class Fragment3 extends Fragment {

    private static final String ARG_NAME = "name";

    private Fragment3Binding binding;
    private String name;

    public interface CheckboxStateListener {
        void onCheckboxStateChanged(boolean isChecked);
    }

    public Fragment3() {
        // Required empty public constructor
    }

    public static Fragment3 newInstance(String name) {
        Fragment3 fragment = new Fragment3();
        Bundle args = new Bundle();
        args.putString(ARG_NAME, name);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        if (getArguments() != null) {
            name = getArguments().getString(ARG_NAME);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        binding = Fragment3Binding.inflate(inflater, container, false);

        binding.textViewName.setText("Welcome, " + name);

        CheckboxStateListener checkboxListener = isChecked -> {
            binding.buttonFinish.setEnabled(isChecked);

            if (isChecked) {
                binding.buttonFinish.setText("Finish");
            } else {
                binding.buttonFinish.setText("Continue");
            }
        };

        binding.checkBoxConfirm.setOnCheckedChangeListener((buttonView, isChecked) -> {
            checkboxListener.onCheckboxStateChanged(isChecked);
        });

        return binding.getRoot();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}