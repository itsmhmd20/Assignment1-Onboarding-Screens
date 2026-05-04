package com.example.myapplication;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.example.myapplication.databinding.Fragment2Binding;

public class Fragment2 extends Fragment {

    private Fragment2Binding binding;
    private OnFragment2ContinueListener listener;

    public interface OnFragment2ContinueListener {
        void onFragment2Continue(String name, String email, String gender);
    }

    public Fragment2() {
        // Required empty public constructor
    }

    public static Fragment2 newInstance(String param1, String param2) {
        return new Fragment2();
    }

    public static Fragment2 newInstance() {
        return new Fragment2();
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);

        if (context instanceof OnFragment2ContinueListener) {
            listener = (OnFragment2ContinueListener) context;
        } else {
            throw new RuntimeException(context.toString()
                    + " must implement OnFragment2ContinueListener");
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        binding = Fragment2Binding.inflate(inflater, container, false);

        binding.buttonContinueFragment2.setOnClickListener(view -> {
            String name = binding.editTextName.getText().toString().trim();
            String email = binding.editTextEmail.getText().toString().trim();
            String gender = "";

            int selectedGenderId = binding.radioGroupGender.getCheckedRadioButtonId();

            if (selectedGenderId == binding.radioMale.getId()) {
                gender = "Male";
            } else if (selectedGenderId == binding.radioFemale.getId()) {
                gender = "Female";
            } else {
                Toast.makeText(getContext(), "Select gender!", Toast.LENGTH_SHORT).show();
                return;
            }

            if (TextUtils.isEmpty(name)) {
                Toast.makeText(getContext(), "Enter name!", Toast.LENGTH_SHORT).show();
                return;
            }

            listener.onFragment2Continue(name, email, gender);
        });

        return binding.getRoot();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}