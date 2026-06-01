package com.fixit.app;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.fixit.app.adapters.AdminTicketAdapter;
import com.fixit.app.databinding.ActivityAdminBinding;
import com.fixit.app.models.Ticket;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;

import java.util.ArrayList;
import java.util.List;

public class AdminActivity extends AppCompatActivity {
    private ActivityAdminBinding b;
    private AdminTicketAdapter adapter;
    private final List<Ticket> tickets = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        b = ActivityAdminBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());

        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        if (user == null || !Constants.isAdmin(user.getEmail())) {
            Toast.makeText(this, "Admin access required", Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        b.toolbar.setNavigationOnClickListener(v -> finish());
        b.tvAdminEmail.setText("Signed in as " + user.getEmail());

        adapter = new AdminTicketAdapter(tickets, this::updateStatus);
        b.recycler.setLayoutManager(new LinearLayoutManager(this));
        b.recycler.setAdapter(adapter);

        loadAllTickets();
    }

    private void loadAllTickets() {
        FirebaseFirestore.getInstance()
                .collection("tickets")
                .orderBy("createdAt", Query.Direction.DESCENDING)
                .addSnapshotListener((snap, e) -> {
                    if (e != null || snap == null) return;
                    tickets.clear();
                    snap.forEach(doc -> {
                        Ticket t = doc.toObject(Ticket.class);
                        t.id = doc.getId();
                        tickets.add(t);
                    });
                    adapter.notifyDataSetChanged();
                    b.empty.setVisibility(tickets.isEmpty() ? View.VISIBLE : View.GONE);
                    b.tvCount.setText(tickets.size() + " ticket" + (tickets.size() == 1 ? "" : "s"));
                });
    }

    private void updateStatus(Ticket t, String newStatus) {
        if (t.id == null) return;
        FirebaseFirestore.getInstance()
                .collection("tickets")
                .document(t.id)
                .update("status", newStatus)
                .addOnSuccessListener(x ->
                        Toast.makeText(this, "Status updated", Toast.LENGTH_SHORT).show())
                .addOnFailureListener(err ->
                        Toast.makeText(this, "Failed: " + err.getMessage(), Toast.LENGTH_LONG).show());
    }
}
