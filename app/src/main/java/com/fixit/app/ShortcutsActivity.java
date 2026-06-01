package com.fixit.app;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.fixit.app.adapters.ShortcutAdapter;
import com.fixit.app.data.DataSource;
import com.fixit.app.databinding.ActivityShortcutsBinding;

public class ShortcutsActivity extends AppCompatActivity {
    private ActivityShortcutsBinding b;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        b = ActivityShortcutsBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());
        b.toolbar.setNavigationOnClickListener(v -> finish());
        b.recycler.setLayoutManager(new LinearLayoutManager(this));
        b.recycler.setAdapter(new ShortcutAdapter(DataSource.SHORTCUTS));
    }
}
