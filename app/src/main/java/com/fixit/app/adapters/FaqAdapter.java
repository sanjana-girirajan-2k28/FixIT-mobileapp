package com.fixit.app.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.fixit.app.R;
import com.fixit.app.models.Faq;

import java.util.List;

public class FaqAdapter extends RecyclerView.Adapter<FaqAdapter.VH> {
    private final List<Faq> items;

    public FaqAdapter(List<Faq> items) { this.items = items; }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_faq, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        Faq f = items.get(position);
        h.q.setText(f.question);
        h.a.setText(f.answer);
        h.a.setVisibility(f.expanded ? View.VISIBLE : View.GONE);
        h.itemView.setOnClickListener(v -> {
            f.expanded = !f.expanded;
            notifyItemChanged(position);
        });
    }

    @Override
    public int getItemCount() { return items.size(); }

    static class VH extends RecyclerView.ViewHolder {
        TextView q, a;
        VH(@NonNull View v) {
            super(v);
            q = v.findViewById(R.id.question);
            a = v.findViewById(R.id.answer);
        }
    }
}
