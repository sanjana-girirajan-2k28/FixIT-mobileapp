package com.fixit.app.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.fixit.app.NewTicketActivity;
import com.fixit.app.adapters.TicketAdapter;
import com.fixit.app.databinding.FragmentTicketsBinding;
import com.fixit.app.models.Ticket;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;

import java.util.ArrayList;
import java.util.List;

public class TicketsFragment extends Fragment {
    private FragmentTicketsBinding b;
    private TicketAdapter adapter;
    private final List<Ticket> tickets = new ArrayList<>();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        b = FragmentTicketsBinding.inflate(inflater, container, false);
        adapter = new TicketAdapter(tickets);
        b.recycler.setLayoutManager(new LinearLayoutManager(getContext()));
        b.recycler.setAdapter(adapter);
        b.btnNew.setOnClickListener(v -> startActivity(new Intent(getContext(), NewTicketActivity.class)));
        loadTickets();
        return b.getRoot();
    }

    private void loadTickets() {
        String uid = FirebaseAuth.getInstance().getUid();
        if (uid == null) {
            b.empty.setVisibility(View.VISIBLE);
            return;
        }
        FirebaseFirestore.getInstance()
                .collection("tickets")
                .whereEqualTo("userId", uid)
                .orderBy("createdAt", Query.Direction.DESCENDING)
                .addSnapshotListener((snap, e) -> {
                    if (snap == null) return;
                    tickets.clear();
                    snap.forEach(doc -> {
                        Ticket t = doc.toObject(Ticket.class);
                        t.id = doc.getId();
                        tickets.add(t);
                    });
                    adapter.notifyDataSetChanged();
                    b.empty.setVisibility(tickets.isEmpty() ? View.VISIBLE : View.GONE);
                });
    }
}
