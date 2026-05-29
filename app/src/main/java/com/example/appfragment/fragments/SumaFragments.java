package com.example.appfragment.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.appfragment.R;

public class SumaFragments extends Fragment {

    public SumaFragments() {}

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_suma, container, false);

        EditText etNumero1 = view.findViewById(R.id.etNumero1);
        EditText etNumero2 = view.findViewById(R.id.etNumero2);
        Button btnSumar = view.findViewById(R.id.btnSumar);
        TextView tvResultado = view.findViewById(R.id.tvResultado);

        btnSumar.setOnClickListener(v -> {
            String s1 = etNumero1.getText().toString();
            String s2 = etNumero2.getText().toString();

            if (s1.isEmpty() || s2.isEmpty()) {
                tvResultado.setText("Ingresa los dos números");
                return;
            }

            double n1 = Double.parseDouble(s1);
            double n2 = Double.parseDouble(s2);

            tvResultado.setText("Resultado: " + (int) (n1 + n2));
        });

        return view;
    }
}