package com.fixit.app;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.fixit.app.databinding.ActivityMainBinding;
import com.fixit.app.fragments.DiagnosticsFragment;
import com.fixit.app.fragments.FaqFragment;
import com.fixit.app.fragments.HomeFragment;
import com.fixit.app.fragments.ProfileFragment;
import com.fixit.app.fragments.TicketsFragment;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding b;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        b = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());

        showFragment(new HomeFragment());

        b.bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            Fragment f;
            if (id == R.id.nav_home) f = new HomeFragment();
            else if (id == R.id.nav_diagnostics) f = new DiagnosticsFragment();
            else if (id == R.id.nav_tickets) f = new TicketsFragment();
            else if (id == R.id.nav_faq) f = new FaqFragment();
            else f = new ProfileFragment();
            showFragment(f);
            return true;
        });
    }

    private void showFragment(Fragment f) {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.container, f)
                .commit();
    }
}
