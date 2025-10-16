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

public class UpdateFragment extends Fragment {

    private EditText idInput, nameInput, amountInput;
    private Button updateButton;
    private DBHelper dbHelper;
    private BottomNavigationView bottomNavigationView;

    public UpdateFragment() {
        // Required empty public constructor
    }

    public static UpdateFragment newInstance(String param1, String param2) {
        UpdateFragment fragment = new UpdateFragment();
        Bundle args = new Bundle();
        fragment.setArguments(args);
        return fragment;
    }

    @SuppressLint({"MissingInflatedId", "WrongViewCast"})
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_update, container, false);

        idInput = view.findViewById(R.id.textView5);
        nameInput = view.findViewById(R.id.textView6);
        amountInput = view.findViewById(R.id.textView7);
        updateButton = view.findViewById(R.id.button5);
        bottomNavigationView = view.findViewById(R.id.menuUpdate11);

        dbHelper = new DBHelper(getActivity());

        bottomNavigationView.setSelectedItemId(R.id.menuUpdate);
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
                activity.switchFragment(AddFragment.newInstance(null, null));
                return true;
            } else if (id == R.id.menuUpdate) {
                return true; // already here
            }
            return false;
        });

        updateButton.setOnClickListener(v -> {
            String idStr = idInput.getText().toString();
            String name = nameInput.getText().toString();
            String amountStr = amountInput.getText().toString();

            if (idStr.isEmpty() || name.isEmpty() || amountStr.isEmpty()) {
                Toast.makeText(getActivity(), "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            int id, amount;
            try {
                id = Integer.parseInt(idStr);
                amount = Integer.parseInt(amountStr);
            } catch (NumberFormatException e) {
                Toast.makeText(getActivity(), "Id and amount must be numbers", Toast.LENGTH_SHORT).show();
                return;
            }

            ModelClient client = new ModelClient(name, amount, id);
            int result = dbHelper.update(client);
            if (result > 0) {
                Toast.makeText(getActivity(), "Client updated", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(getActivity(), "Update failed. Check ID.", Toast.LENGTH_SHORT).show();
            }
        });

        return view;
    }
}
