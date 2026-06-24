package com.fixit.app;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.fixit.app.data.DataSource;
import com.fixit.app.databinding.ActivityNewTicketBinding;
import com.fixit.app.models.Category;
import com.fixit.app.models.Ticket;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class NewTicketActivity extends AppCompatActivity {
    public static final String EXTRA_ISSUE = "issue";
    public static final String EXTRA_CATEGORY = "category";

    private ActivityNewTicketBinding b;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        b = ActivityNewTicketBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());

        // Initialize Firestore
        db = FirebaseFirestore.getInstance();

        b.toolbar.setNavigationOnClickListener(v -> finish());

        List<String> categoryTitles = new ArrayList<>();
        for (Category c : DataSource.CATEGORIES) categoryTitles.add(c.title);
        b.spinnerCategory.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, categoryTitles));

        b.spinnerDevice.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item,
                Arrays.asList("Laptop", "Desktop", "Phone", "Tablet", "Printer", "Other")));

        String issue = getIntent().getStringExtra(EXTRA_ISSUE);
        String category = getIntent().getStringExtra(EXTRA_CATEGORY);
        if (issue != null) b.etIssue.setText(issue);
        if (category != null) {
            int idx = categoryTitles.indexOf(category);
            if (idx >= 0) b.spinnerCategory.setSelection(idx);
        }

        b.btnSubmit.setOnClickListener(v -> submit());
    }

    private void submit() {
        String issue = b.etIssue.getText().toString().trim();
        String desc = b.etDescription.getText().toString().trim();
        if (TextUtils.isEmpty(issue) || TextUtils.isEmpty(desc)) {
            Toast.makeText(this, "Please fill issue and description", Toast.LENGTH_SHORT).show();
            return;
        }
        String uid = FirebaseAuth.getInstance().getUid();
        if (uid == null) {
            Toast.makeText(this, "Sign in to submit a ticket", Toast.LENGTH_SHORT).show();
            return;
        }
        b.btnSubmit.setEnabled(false);

        // Create Ticket object
        Ticket t = new Ticket(uid,
                b.spinnerCategory.getSelectedItem().toString(),
                issue,
                desc,
                b.spinnerDevice.getSelectedItem().toString());

        // Save to Firestore
        // Save to Firestore
        db.collection("tickets")
                .add(t)
                .addOnSuccessListener(ref -> {
                    // Fix: save the auto-generated document ID back into the document
                    ref.update("id", ref.getId())
                            .addOnSuccessListener(unused -> {
                                Toast.makeText(this, "Ticket submitted", Toast.LENGTH_SHORT).show();
                                finish();
                            });
                })
                .addOnFailureListener(e -> {
                    b.btnSubmit.setEnabled(true);
                    Toast.makeText(this, "Failed: " + e.getMessage(), Toast.LENGTH_LONG).show();
                });
    }
}
