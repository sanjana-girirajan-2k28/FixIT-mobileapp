package com.fixit.app.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.fixit.app.R;
import com.fixit.app.models.Ticket;
import com.google.android.material.button.MaterialButton;

import java.text.DateFormat;
import java.util.Date;
import java.util.List;

public class AdminTicketAdapter extends RecyclerView.Adapter<AdminTicketAdapter.VH> {
    public interface OnStatusChange {
        void onStatusChange(Ticket ticket, String newStatus);
    }

    private final List<Ticket> items;
    private final OnStatusChange listener;

    public AdminTicketAdapter(List<Ticket> items, OnStatusChange listener) {
        this.items = items;
        this.listener = listener;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_admin_ticket, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        Ticket t = items.get(position);
        h.title.setText(t.issue);
        h.desc.setText(t.description);
        h.meta.setText(t.category + " - " + t.deviceType + " - " +
                DateFormat.getDateInstance().format(new Date(t.createdAt)));
        h.user.setText("User: " + (t.userId == null ? "-" : t.userId.substring(0, Math.min(8, t.userId.length()))));
        h.status.setText(t.status);

        h.btnPending.setOnClickListener(v -> listener.onStatusChange(t, "pending"));
        h.btnInProgress.setOnClickListener(v -> listener.onStatusChange(t, "in-progress"));
        h.btnResolved.setOnClickListener(v -> listener.onStatusChange(t, "resolved"));
    }

    @Override
    public int getItemCount() { return items.size(); }

    static class VH extends RecyclerView.ViewHolder {
        TextView title, desc, meta, user, status;
        MaterialButton btnPending, btnInProgress, btnResolved;

        VH(@NonNull View v) {
            super(v);
            title = v.findViewById(R.id.title);
            desc = v.findViewById(R.id.desc);
            meta = v.findViewById(R.id.meta);
            user = v.findViewById(R.id.user);
            status = v.findViewById(R.id.status);
            btnPending = v.findViewById(R.id.btnPending);
            btnInProgress = v.findViewById(R.id.btnInProgress);
            btnResolved = v.findViewById(R.id.btnResolved);
        }
    }
}
