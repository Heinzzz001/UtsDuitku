package com.example.utsduitku;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class HistoryFragment extends Fragment {
    private RecyclerView rvHistory;
    private TextView tvEmpty;
    private TransactionAdapter adapter;
    private List<Transaction> transactions = new ArrayList<>();
    private SharedPreferences prefs;
    private Gson gson;
    private boolean isGridView = false;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_history, container, false);

        rvHistory = v.findViewById(R.id.rvHistory);
        tvEmpty = v.findViewById(R.id.tvEmpty);

        setHasOptionsMenu(true);

        // Ambil username dari session untuk membedakan data antar user
        SharedPreferences sessionPrefs = requireContext().getSharedPreferences("session", Context.MODE_PRIVATE);
        String username = sessionPrefs.getString("username", "default");

        prefs = requireContext().getSharedPreferences("duitku_data_" + username, Context.MODE_PRIVATE);
        gson = new Gson();

        loadTransactions();
        setupRecyclerView();

        return v;
    }

    @Override
    public void onResume() {
        super.onResume();
        loadTransactions();
        if (adapter != null) {
            adapter.updateData(transactions);
        }
        checkEmptyState();
    }

    private void loadTransactions() {
        String json = prefs.getString("transactions", "");
        if (!json.isEmpty()) {
            Type type = new TypeToken<List<Transaction>>(){}.getType();
            transactions = gson.fromJson(json, type);

            // Balik urutan jadi yang terbaru di ATAS
            List<Transaction> reversed = new ArrayList<>();
            for (int i = transactions.size() - 1; i >= 0; i--) {
                reversed.add(transactions.get(i));
            }
            transactions = reversed;
        } else {
            transactions = new ArrayList<>();
        }
    }

    private void setupRecyclerView() {
        if (isGridView) {
            rvHistory.setLayoutManager(new GridLayoutManager(getContext(), 2));
        } else {
            rvHistory.setLayoutManager(new LinearLayoutManager(getContext()));
        }

        adapter = new TransactionAdapter(getContext(), transactions);
        adapter.setGridView(isGridView);
        rvHistory.setAdapter(adapter);
        checkEmptyState();
    }

    private void checkEmptyState() {
        if (transactions.isEmpty()) {
            tvEmpty.setVisibility(View.VISIBLE);
            rvHistory.setVisibility(View.GONE);
        } else {
            tvEmpty.setVisibility(View.GONE);
            rvHistory.setVisibility(View.VISIBLE);
        }
    }

    @Override
    public void onCreateOptionsMenu(@NonNull Menu menu, @NonNull MenuInflater inflater) {
        inflater.inflate(R.menu.menu_main, menu);
        super.onCreateOptionsMenu(menu, inflater);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_list) {
            isGridView = false;
            setupRecyclerView();
            Toast.makeText(getContext(), "List View", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.action_grid) {
            isGridView = true;
            setupRecyclerView();
            Toast.makeText(getContext(), "Grid View (2 kolom)", Toast.LENGTH_SHORT).show();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}