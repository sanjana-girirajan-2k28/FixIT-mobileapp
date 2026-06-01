package com.fixit.app.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.fixit.app.R;
import com.fixit.app.models.Ticket;

import java.text.DateFormat;
import java.util.Date;
import java.util.List;

public class TicketAdapter extends RecyclerView.Adapter<TicketAdapter.VH> {
    private final List<Ticket> items;

    public TicketAdapter(List<Ticket> items) { this.items = items; }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_ticket, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        Ticket t = items.get(position);
        h.title.setText(t.issue);
        h.desc.setText(t.description);
        h.meta.setText(t.category + " - " + t.deviceType + " - " +
                DateFormat.getDateInstance().format(new Date(t.createdAt)));
        h.status.setText(t.status);
    }

    @Override
    public int getItemCount() { return items.size(); }

    static class VH extends RecyclerView.ViewHolder {
        TextView title, desc, meta, status;
        VH(@NonNull View v) {
            super(v);
            title = v.findViewById(R.id.title);
            desc = v.findViewById(R.id.desc);
            meta = v.findViewById(R.id.meta);
            status = v.findViewById(R.id.status);
        }
    }
}
