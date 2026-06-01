package com.fixit.app;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.fixit.app.data.DataSource;
import com.fixit.app.databinding.ActivityIssueBinding;
import com.fixit.app.models.Issue;
import com.fixit.app.models.Solution;

public class IssueActivity extends AppCompatActivity {
    public static final String EXTRA_CAT_ID = "catId";
    public static final String EXTRA_ISSUE_ID = "issueId";

    private ActivityIssueBinding b;
    private Issue issue;
    private int currentLevel = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        b = ActivityIssueBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());

        String catId = getIntent().getStringExtra(EXTRA_CAT_ID);
        String issueId = getIntent().getStringExtra(EXTRA_ISSUE_ID);
        issue = DataSource.findIssue(catId, issueId);
        if (issue == null) { finish(); return; }

        b.toolbar.setNavigationOnClickListener(v -> finish());
        b.title.setText(issue.title);
        b.description.setText(issue.description);
        showLevel(1);

        b.btnYes.setOnClickListener(v -> {
            b.solutionCard.setVisibility(View.GONE);
            b.solvedCard.setVisibility(View.VISIBLE);
        });
        b.btnNo.setOnClickListener(v -> {
            if (currentLevel < 3) showLevel(currentLevel + 1);
            else {
                b.solutionCard.setVisibility(View.GONE);
                b.escalateCard.setVisibility(View.VISIBLE);
            }
        });
        b.btnRaise.setOnClickListener(v -> {
            Intent i = new Intent(this, NewTicketActivity.class);
            i.putExtra(NewTicketActivity.EXTRA_ISSUE, issue.title);
            i.putExtra(NewTicketActivity.EXTRA_CATEGORY, DataSource.findCategory(catId).title);
            startActivity(i);
        });
        b.btnDoneSolved.setOnClickListener(v -> finish());
    }

    private void showLevel(int level) {
        currentLevel = level;
        Solution s = issue.solutions.get(level - 1);
        b.levelChip.setText("Level " + level);
        b.solutionTitle.setText(s.title);
        b.stepsContainer.removeAllViews();
        LayoutInflater inf = LayoutInflater.from(this);
        for (int i = 0; i < s.steps.size(); i++) {
            View row = inf.inflate(R.layout.item_step, b.stepsContainer, false);
            ((TextView) row.findViewById(R.id.stepNum)).setText(String.valueOf(i + 1));
            ((TextView) row.findViewById(R.id.stepText)).setText(s.steps.get(i));
            b.stepsContainer.addView(row);
        }
    }
}
