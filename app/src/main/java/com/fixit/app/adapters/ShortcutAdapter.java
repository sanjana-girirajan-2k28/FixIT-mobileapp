package com.fixit.app.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.fixit.app.R;
import com.fixit.app.models.Shortcut;

import java.util.List;

public class ShortcutAdapter extends RecyclerView.Adapter<ShortcutAdapter.VH> {
    private final List<Shortcut> items;

    public ShortcutAdapter(List<Shortcut> items) { this.items = items; }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_shortcut_group, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        Shortcut s = items.get(position);
        h.title.setText(s.groupTitle);
        h.container.removeAllViews();
        LayoutInflater inf = LayoutInflater.from(h.itemView.getContext());
        for (String[] e : s.entries) {
            View row = inf.inflate(R.layout.item_shortcut_row, h.container, false);
            ((TextView) row.findViewById(R.id.desc)).setText(e[1]);
            ((TextView) row.findViewById(R.id.kbd)).setText(e[0]);
            h.container.addView(row);
        }
    }

    @Override
    public int getItemCount() { return items.size(); }

    static class VH extends RecyclerView.ViewHolder {
        TextView title;
        LinearLayout container;
        VH(@NonNull View v) {
            super(v);
            title = v.findViewById(R.id.title);
            container = v.findViewById(R.id.container);
        }
    }
}
