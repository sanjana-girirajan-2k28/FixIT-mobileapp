package com.fixit.app.adapters;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.fixit.app.CategoryActivity;
import com.fixit.app.R;
import com.fixit.app.models.Category;

import java.util.List;

public class CategoryAdapter extends RecyclerView.Adapter<CategoryAdapter.VH> {
    private final List<Category> items;

    public CategoryAdapter(List<Category> items) { this.items = items; }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_category, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        Category c = items.get(position);
        h.title.setText(c.title);
        h.desc.setText(c.description);
        h.count.setText(String.valueOf(c.issues.size()));
        h.icon.setImageResource(c.iconRes);
        h.icon.setColorFilter(c.color);
        h.iconBg.getBackground().setTint((c.color & 0x00FFFFFF) | 0x33000000);
        h.itemView.setOnClickListener(v -> {
            Intent i = new Intent(v.getContext(), CategoryActivity.class);
            i.putExtra(CategoryActivity.EXTRA_CATEGORY_ID, c.id);
            v.getContext().startActivity(i);
        });
    }

    @Override
    public int getItemCount() { return items.size(); }

    static class VH extends RecyclerView.ViewHolder {
        TextView title, desc, count;
        ImageView icon;
        View iconBg;
        VH(@NonNull View v) {
            super(v);
            title = v.findViewById(R.id.title);
            desc = v.findViewById(R.id.desc);
            count = v.findViewById(R.id.count);
            icon = v.findViewById(R.id.icon);
            iconBg = v.findViewById(R.id.iconBg);
        }
    }
}
