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

import com.fixit.app.ShortcutsActivity;
import com.fixit.app.adapters.FaqAdapter;
import com.fixit.app.data.DataSource;
import com.fixit.app.databinding.FragmentFaqBinding;

public class FaqFragment extends Fragment {
    private FragmentFaqBinding b;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        b = FragmentFaqBinding.inflate(inflater, container, false);
        b.recycler.setLayoutManager(new LinearLayoutManager(getContext()));
        b.recycler.setAdapter(new FaqAdapter(DataSource.FAQS));
        b.shortcutsBanner.setOnClickListener(v ->
                startActivity(new Intent(getContext(), ShortcutsActivity.class)));
        return b.getRoot();
    }
}
