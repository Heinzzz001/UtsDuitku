package com.example.utsduitku;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class TransactionAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private static final int TYPE_LIST = 0;
    private static final int TYPE_GRID = 1;

    private Context context;
    private List<Transaction> list;
    private boolean isGridView = false;

    public TransactionAdapter(Context context, List<Transaction> list) {
        this.context = context;
        this.list = list;
    }

    public void setGridView(boolean isGridView) {
        this.isGridView = isGridView;
    }

    public void updateData(List<Transaction> newList) {
        this.list = newList;
        notifyDataSetChanged();
    }

    @Override
    public int getItemViewType(int position) {
        return isGridView ? TYPE_GRID : TYPE_LIST;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == TYPE_GRID) {
            View v = LayoutInflater.from(context).inflate(R.layout.item_transaction_grid, parent, false);
            return new GridViewHolder(v);
        } else {
            View v = LayoutInflater.from(context).inflate(R.layout.item_transaction, parent, false);
            return new ListViewHolder(v);
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        Transaction t = list.get(position);

        if (holder instanceof ListViewHolder) {
            ListViewHolder h = (ListViewHolder) holder;
            h.tvTitle.setText(t.getTitle());
            h.tvType.setText(t.getType());
            h.tvDate.setText(t.getDate());
            h.tvAmount.setText(formatRupiah(t.getAmount()));

            if (t.getType().equals("Pemasukan")) {
                h.tvAmount.setTextColor(context.getColor(R.color.green_primary));
                h.tvType.setTextColor(context.getColor(R.color.green_primary));
            } else {
                h.tvAmount.setTextColor(context.getColor(R.color.red_text));
                h.tvType.setTextColor(context.getColor(R.color.red_text));
            }

            h.itemView.setOnClickListener(v -> {
                Toast.makeText(context, t.getTitle() + "\n" + formatRupiah(t.getAmount()), Toast.LENGTH_SHORT).show();
            });

        } else if (holder instanceof GridViewHolder) {
            GridViewHolder h = (GridViewHolder) holder;
            h.tvTitle.setText(t.getTitle());
            h.tvType.setText(t.getType());
            h.tvDate.setText(t.getDate());
            h.tvAmount.setText(formatRupiah(t.getAmount()));

            if (t.getType().equals("Pemasukan")) {
                h.tvAmount.setTextColor(context.getColor(R.color.green_primary));
                h.tvType.setTextColor(context.getColor(R.color.green_primary));
            } else {
                h.tvAmount.setTextColor(context.getColor(R.color.red_text));
                h.tvType.setTextColor(context.getColor(R.color.red_text));
            }

            h.itemView.setOnClickListener(v -> {
                Toast.makeText(context, t.getTitle() + "\n" + formatRupiah(t.getAmount()), Toast.LENGTH_SHORT).show();
            });
        }
    }

    private String formatRupiah(int amount) {
        return NumberFormat.getCurrencyInstance(new Locale("in", "ID")).format(amount).replace(",00", "");
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    // ViewHolder untuk List Mode
    static class ListViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvType, tvDate, tvAmount;
        ListViewHolder(View v) {
            super(v);
            tvTitle = v.findViewById(R.id.tvTitle);
            tvType = v.findViewById(R.id.tvType);
            tvDate = v.findViewById(R.id.tvDate);
            tvAmount = v.findViewById(R.id.tvAmount);
        }
    }

    // ViewHolder untuk Grid Mode
    static class GridViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvType, tvDate, tvAmount;
        GridViewHolder(View v) {
            super(v);
            tvTitle = v.findViewById(R.id.tvTitle);
            tvType = v.findViewById(R.id.tvType);
            tvDate = v.findViewById(R.id.tvDate);
            tvAmount = v.findViewById(R.id.tvAmount);
        }
    }
}