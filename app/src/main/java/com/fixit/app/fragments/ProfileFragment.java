package com.fixit.app.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.fixit.app.AdminActivity;
import com.fixit.app.Constants;
import com.fixit.app.LoginActivity;
import com.fixit.app.databinding.FragmentProfileBinding;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class ProfileFragment extends Fragment {
    private FragmentProfileBinding b;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        b = FragmentProfileBinding.inflate(inflater, container, false);
        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        boolean isAdmin = false;
        if (user != null) {
            b.tvEmail.setText(user.getEmail());
            b.tvName.setText(user.getDisplayName() != null ? user.getDisplayName() : "FixIT user");
            isAdmin = Constants.isAdmin(user.getEmail());
        } else {
            b.tvName.setText("Guest user");
            b.tvEmail.setText("Sign in to sync your tickets");
        }

        b.adminBadge.setVisibility(isAdmin ? View.VISIBLE : View.GONE);
        b.btnAdmin.setVisibility(isAdmin ? View.VISIBLE : View.GONE);
        b.btnAdmin.setOnClickListener(v ->
                startActivity(new Intent(getContext(), AdminActivity.class)));

        b.btnSignOut.setOnClickListener(v -> {
            FirebaseAuth.getInstance().signOut();
            Intent i = new Intent(getContext(), LoginActivity.class);
            i.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(i);
        });
        return b.getRoot();
    }
}
