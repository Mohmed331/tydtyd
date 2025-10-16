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

public class LoginFragment extends Fragment {

    private EditText usernameEditText, passwordEditText;
    private Button loginButton, signupButton, exitButton;
    private BottomNavigationView bottomNavigationView;
    private DBHelper dbHelper;

    public LoginFragment() {
        // Required empty public constructor
    }

    public static LoginFragment newInstance() {
        return new LoginFragment();
    }

    @SuppressLint("MissingInflatedId")
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_login, container, false);

        dbHelper = new DBHelper(getActivity());

        usernameEditText = view.findViewById(R.id.textView);
        passwordEditText = view.findViewById(R.id.textView2);
        loginButton = view.findViewById(R.id.button);
        signupButton = view.findViewById(R.id.button2);
        exitButton = view.findViewById(R.id.button3);
        bottomNavigationView = view.findViewById(R.id.menuHome11);

        // Select Login menu item
        bottomNavigationView.setSelectedItemId(R.id.menuHome);

        bottomNavigationView.setOnNavigationItemSelectedListener(item -> {
            MainActivity activity = (MainActivity) requireActivity();
            int id = item.getItemId();

            if (id == R.id.menuHome) {
                // already here
                return true;
            } else if (id == R.id.menuDash) {
                activity.switchFragment(DashFragment.newInstance(null, null));
                return true;
            } else if (id == R.id.menuAdd) {
                activity.switchFragment(AddFragment.newInstance(null, null));
                return true;
            } else if (id == R.id.menuUpdate) {
                activity.switchFragment(UpdateFragment.newInstance(null, null));
                return true;
            }
            return false;
        });

        loginButton.setOnClickListener(v -> {
            String user = usernameEditText.getText().toString();
            String pass = passwordEditText.getText().toString();

            // Check if user exists in DB and password matches
            // Since your DBHelper doesn't have password, use name only for example

            if (dbHelper.genericSelectByClientName(user).size() > 0) {
                Toast.makeText(getActivity(), "Login successful", Toast.LENGTH_SHORT).show();
                // Navigate to dashboard
                ((MainActivity) requireActivity()).switchFragment(DashFragment.newInstance(null, null));
            } else {
                Toast.makeText(getActivity(), "Invalid credentials", Toast.LENGTH_SHORT).show();
            }
        });

        signupButton.setOnClickListener(v -> {
            String user = usernameEditText.getText().toString();
            String pass = passwordEditText.getText().toString();

            if (user.isEmpty()) {
                Toast.makeText(getActivity(), "Please enter a username", Toast.LENGTH_SHORT).show();
                return;
            }
            // Add user to DB with amount=0 and id auto
            ModelClient client = new ModelClient(user, 0, 0);
            dbHelper.insert(client);
            Toast.makeText(getActivity(), "User signed up", Toast.LENGTH_SHORT).show();
        });

        exitButton.setOnClickListener(v -> requireActivity().finish());

        return view;
    }
}
