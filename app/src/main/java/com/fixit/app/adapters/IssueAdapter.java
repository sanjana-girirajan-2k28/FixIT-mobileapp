package com.fixit.app.adapters;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.fixit.app.IssueActivity;
import com.fixit.app.R;
import com.fixit.app.models.Issue;

import java.util.List;

public class IssueAdapter extends RecyclerView.Adapter<IssueAdapter.VH> {
    private final String catId;
    private final List<Issue> items;

    public IssueAdapter(String catId, List<Issue> items) {
        this.catId = catId;
        this.items = items;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_issue, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        Issue issue = items.get(position);
        h.title.setText(issue.title);
        h.desc.setText(issue.description);
        h.itemView.setOnClickListener(v -> {
            Intent i = new Intent(v.getContext(), IssueActivity.class);
            i.putExtra(IssueActivity.EXTRA_CAT_ID, catId);
            i.putExtra(IssueActivity.EXTRA_ISSUE_ID, issue.id);
            v.getContext().startActivity(i);
        });
    }

    @Override
    public int getItemCount() { return items.size(); }

    static class VH extends RecyclerView.ViewHolder {
        TextView title, desc;
        VH(@NonNull View v) {
            super(v);
            title = v.findViewById(R.id.title);
            desc = v.findViewById(R.id.desc);
        }
    }
}
