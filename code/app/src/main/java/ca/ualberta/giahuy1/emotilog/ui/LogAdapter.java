package ca.ualberta.giahuy1.emotilog.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import ca.ualberta.giahuy1.emotilog.R;
import ca.ualberta.giahuy1.emotilog.model.LogEntry;

public class LogAdapter extends RecyclerView.Adapter<LogAdapter.VH> {
    private final List<LogEntry> items = new ArrayList<>();
    private final DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
            .withZone(ZoneId.systemDefault());

    public void setItems(List<LogEntry> newItems) {
        items.clear();
        items.addAll(newItems);
        notifyDataSetChanged();
    }

    static class VH extends RecyclerView.ViewHolder {
        TextView txtEmotion, txtTime;
        VH(View itemView) {
            super(itemView);
            txtEmotion = itemView.findViewById(R.id.txtEmotion);
            txtTime = itemView.findViewById(R.id.txtTime);
        }
    }

    @NonNull
    @Override public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_log, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int i) {
        LogEntry e = items.get(i);
        h.txtEmotion.setText(e.getEmotion().name());
        h.txtTime.setText(fmt.format(e.getTimestamp()));
    }

    @Override public int getItemCount() { return items.size(); }
}
