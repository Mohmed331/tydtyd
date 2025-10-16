package com.example.app444;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class AddFragment extends Fragment {

    private EditText nameInput, amountInput;
    private Button saveButton;
    private DBHelper dbHelper;
    private BottomNavigationView bottomNavigationView;

    public AddFragment() {
        // Required empty public constructor
    }

    public static AddFragment newInstance(String param1, String param2) {
        AddFragment fragment = new AddFragment();
        Bundle args = new Bundle();
        fragment.setArguments(args);
        return fragment;
    }

    @SuppressLint("MissingInflatedId")
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_add, container, false);

        nameInput = view.findViewById(R.id.textView3);
        amountInput = view.findViewById(R.id.textView4);
        saveButton = view.findViewById(R.id.button4);
        bottomNavigationView = view.findViewById(R.id.menuAdd11);

        dbHelper = new DBHelper(getActivity());

        bottomNavigationView.setSelectedItemId(R.id.menuAdd);
        bottomNavigationView.setOnNavigationItemSelectedListener(item -> {
            MainActivity activity = (MainActivity) requireActivity();
            int id = item.getItemId();

            if (id == R.id.menuHome) {
                activity.switchFragment(LoginFragment.newInstance());
                return true;
            } else if (id == R.id.menuDash) {
                activity.switchFragment(DashFragment.newInstance(null, null));
                return true;
            } else if (id == R.id.menuAdd) {
                return true; // already here
            } else if (id == R.id.menuUpdate) {
                activity.switchFragment(UpdateFragment.newInstance(null, null));
                return true;
            }
            return false;
        });

        saveButton.setOnClickListener(v -> {
            String name = nameInput.getText().toString();
            String amountStr = amountInput.getText().toString();

            if (name.isEmpty() || amountStr.isEmpty()) {
                Toast.makeText(getActivity(), "Please enter both name and amount", Toast.LENGTH_SHORT).show();
                return;
            }

            int amount;
            try {
                amount = Integer.parseInt(amountStr);
            } catch (NumberFormatException e) {
                Toast.makeText(getActivity(), "Amount must be a number", Toast.LENGTH_SHORT).show();
                return;
            }

            ModelClient client = new ModelClient(name, amount, 0);
            dbHelper.insert(client);
            Toast.makeText(getActivity(), "Client added", Toast.LENGTH_SHORT).show();
            nameInput.setText("");
            amountInput.setText("");
        });

        return view;
    }
}
