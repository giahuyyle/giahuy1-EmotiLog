package ca.ualberta.giahuy1.emotilog.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import ca.ualberta.giahuy1.emotilog.R;
import ca.ualberta.giahuy1.emotilog.model.DailySummaryItem;
import ca.ualberta.giahuy1.emotilog.model.Emotion;

public class SummaryAdapter extends RecyclerView.Adapter<SummaryAdapter.VH> {
    private final List<DailySummaryItem> items = new ArrayList<>();

    public void setItems(List<DailySummaryItem> newItems) {
        items.clear();
        items.addAll(newItems);
        notifyDataSetChanged();
    }

    static class VH extends RecyclerView.ViewHolder {
        TextView txtDate, txtCounts, txtTotal;
        VH(View itemView) {
            super(itemView);
            txtDate = itemView.findViewById(R.id.txtDate);
            txtCounts = itemView.findViewById(R.id.txtCounts);
            txtTotal = itemView.findViewById(R.id.txtTotal);
        }
    }

    @NonNull
    @Override public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_summary, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int i) {
        DailySummaryItem d = items.get(i);
        h.txtDate.setText(d.getDate().toString());

        StringBuilder sb = new StringBuilder();
        int total = d.getTotal();
        for (Emotion e : Emotion.values()) {
            int c = d.getCounts().get(e);
            if (c > 0) sb.append(e.name()).append(": ").append(c).append("  ");
        }

        h.txtCounts.setText(sb.length() == 0 ? "No entries" : sb.toString());
        h.txtTotal.setText("Total: " + total);
    }

    @Override public int getItemCount() { return items.size(); }
}
