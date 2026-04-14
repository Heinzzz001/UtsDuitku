package com.example.utsduitku;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class HomeFragment extends Fragment {
    private TextView tvSaldo, tvPemasukan, tvPengeluaran;
    private EditText etPemasukan, etPengeluaran;
    private Button btnTambahPemasukan, btnTambahPengeluaran;
    private SharedPreferences prefs;
    private Gson gson;
    private int totalPemasukan = 0, totalPengeluaran = 0;
    private List<Transaction> transactions = new ArrayList<>();

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_home, container, false);

        tvSaldo = v.findViewById(R.id.tvSaldo);
        tvPemasukan = v.findViewById(R.id.tvPemasukan);
        tvPengeluaran = v.findViewById(R.id.tvPengeluaran);
        etPemasukan = v.findViewById(R.id.etPemasukan);
        etPengeluaran = v.findViewById(R.id.etPengeluaran);
        btnTambahPemasukan = v.findViewById(R.id.btnTambahPemasukan);
        btnTambahPengeluaran = v.findViewById(R.id.btnTambahPengeluaran);

        // Ambil username dari session untuk membedakan data antar user
        SharedPreferences sessionPrefs = requireContext().getSharedPreferences("session", Context.MODE_PRIVATE);
        String username = sessionPrefs.getString("username", "default");

        prefs = requireContext().getSharedPreferences("duitku_data_" + username, Context.MODE_PRIVATE);
        gson = new Gson();

        loadData();
        updateUI();

        btnTambahPemasukan.setOnClickListener(view -> tambahPemasukan());
        btnTambahPengeluaran.setOnClickListener(view -> tambahPengeluaran());

        return v;
    }

    private void loadData() {
        totalPemasukan = prefs.getInt("total_pemasukan", 0);
        totalPengeluaran = prefs.getInt("total_pengeluaran", 0);

        String json = prefs.getString("transactions", "");
        if (!json.isEmpty()) {
            Type type = new TypeToken<List<Transaction>>(){}.getType();
            transactions = gson.fromJson(json, type);
        } else {
            transactions = new ArrayList<>();
        }
    }

    private void saveAllData() {
        prefs.edit()
                .putInt("total_pemasukan", totalPemasukan)
                .putInt("total_pengeluaran", totalPengeluaran)
                .putString("transactions", gson.toJson(transactions))
                .apply();
    }

    private void tambahPemasukan() {
        String input = etPemasukan.getText().toString().trim();
        if (input.isEmpty()) {
            Toast.makeText(getContext(), "Masukkan nominal", Toast.LENGTH_SHORT).show();
            return;
        }

        int jumlah = Integer.parseInt(input);
        String date = new SimpleDateFormat("dd-MM-yyyy", Locale.getDefault()).format(new Date());
        String title = "Pemasukan " + date;

        totalPemasukan += jumlah;
        transactions.add(new Transaction(title, "Pemasukan", jumlah, date));

        saveAllData();
        updateUI();
        etPemasukan.setText("");

        Toast.makeText(getContext(), "Pemasukan Rp" + jumlah + " berhasil", Toast.LENGTH_SHORT).show();
    }

    private void tambahPengeluaran() {
        String input = etPengeluaran.getText().toString().trim();
        if (input.isEmpty()) {
            Toast.makeText(getContext(), "Masukkan nominal", Toast.LENGTH_SHORT).show();
            return;
        }

        int jumlah = Integer.parseInt(input);
        String date = new SimpleDateFormat("dd-MM-yyyy", Locale.getDefault()).format(new Date());
        String title = "Pengeluaran " + date;

        totalPengeluaran += jumlah;
        transactions.add(new Transaction(title, "Pengeluaran", jumlah, date));

        saveAllData();
        updateUI();
        etPengeluaran.setText("");

        Toast.makeText(getContext(), "Pengeluaran Rp" + jumlah + " berhasil", Toast.LENGTH_SHORT).show();
    }

    private void updateUI() {
        tvPemasukan.setText(formatRupiah(totalPemasukan));
        tvPengeluaran.setText(formatRupiah(totalPengeluaran));
        tvSaldo.setText(formatRupiah(totalPemasukan - totalPengeluaran));
    }

    private String formatRupiah(int amount) {
        return NumberFormat.getCurrencyInstance(new Locale("in", "ID")).format(amount).replace(",00", "");
    }
}