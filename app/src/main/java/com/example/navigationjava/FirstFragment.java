package com.example.navigationjava;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavDirections;
import androidx.navigation.Navigation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;


public class FirstFragment extends Fragment {

    public FirstFragment() {
        // Required empty public constructor
    }



    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_first, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) { //fragment içindeki görünümler oluştukran sonra çağırılan metod
        super.onViewCreated(view, savedInstanceState);
        Button button = view.findViewById(R.id.button); //fragmentteki buttonu bulsun istiyoruz o yüzden view

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                goSecond(view);
            }
        });
    }

    public void goSecond(View view){
        //NavDirections action = FirstFragmentDirections.actionFirstFragmentToSecondFragment(); // 1.fragmentten 2.fragmente geçme aksiyonu
        FirstFragmentDirections.ActionFirstFragmentToSecondFragment action = FirstFragmentDirections.actionFirstFragmentToSecondFragment();
        action.setAge(20);
        Navigation.findNavController(view).navigate(action); // intent gibi çalışan bir olay

    }
}