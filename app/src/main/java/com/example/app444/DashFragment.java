package com.example.app444;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;

public class DashFragment extends Fragment {

    private ListView listView;
    private Button addBtn, updateBtn, deleteBtn, sortBtn;
    private DBHelper dbHelper;
    private ArrayList<ModelClient> clients;
    private ArrayAdapter<String> adapter;
    private BottomNavigationView bottomNavigationView;

    public DashFragment() {
        // Required empty public constructor
    }

    public static DashFragment newInstance(String param1, String param2) {
        DashFragment fragment = new DashFragment();
        Bundle args = new Bundle();
        fragment.setArguments(args);
        return fragment;
    }

    @SuppressLint("MissingInflatedId")
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_dash, container, false);

        listView = view.findViewById(R.id.listView);
        addBtn = view.findViewById(R.id.button);
        updateBtn = view.findViewById(R.id.button2);
        deleteBtn = view.findViewById(R.id.button3);
        sortBtn = view.findViewById(R.id.button4);
        bottomNavigationView = view.findViewById(R.id.menuDash11);

        dbHelper = new DBHelper(getActivity());

        bottomNavigationView.setSelectedItemId(R.id.menuDash);
        bottomNavigationView.setOnNavigationItemSelectedListener(item -> {
            MainActivity activity = (MainActivity) requireActivity();
            int id = item.getItemId();

            if (id == R.id.menuHome) {
                activity.switchFragment(LoginFragment.newInstance());
                return true;
            } else if (id == R.id.menuDash) {
                return true; // already here
            } else if (id == R.id.menuAdd) {
                activity.switchFragment(AddFragment.newInstance(null, null));
                return true;
            } else if (id == R.id.menuUpdate) {
                activity.switchFragment(UpdateFragment.newInstance(null, null));
                return true;
            }
            return false;
        });

        loadClients();

        deleteBtn.setOnClickListener(v -> {
            if (!clients.isEmpty()) {
                ModelClient client = clients.get(0); // delete first client as example
                dbHelper.deleteById(client.getId());
                Toast.makeText(getActivity(), "Deleted: " + client.getName(), Toast.LENGTH_SHORT).show();
                loadClients();
            }
        });

        sortBtn.setOnClickListener(v -> loadClients()); // sorted by amount desc in DB

        addBtn.setOnClickListener(v -> ((MainActivity) requireActivity()).switchFragment(AddFragment.newInstance(null, null)));

        updateBtn.setOnClickListener(v -> ((MainActivity) requireActivity()).switchFragment(UpdateFragment.newInstance(null, null)));

        return view;
    }

    private void loadClients() {
        clients = dbHelper.selectAll();
        ArrayList<String> displayList = new ArrayList<>();
        for (ModelClient client : clients) {
            displayList.add(client.getName() + " - " + client.getamount());
        }
        adapter = new ArrayAdapter<>(getActivity(), android.R.layout.simple_list_item_1, displayList);
        listView.setAdapter(adapter);
    }
}
