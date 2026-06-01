package com.fixit.app.fragments;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.fixit.app.databinding.FragmentDiagnosticsBinding;

public class DiagnosticsFragment extends Fragment {
    private FragmentDiagnosticsBinding b;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        b = FragmentDiagnosticsBinding.inflate(inflater, container, false);
        b.swipe.setOnRefreshListener(() -> {
            refresh();
            b.swipe.setRefreshing(false);
        });
        refresh();
        return b.getRoot();
    }

    private void refresh() {
        Context ctx = requireContext();

        ConnectivityManager cm = (ConnectivityManager) ctx.getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo info = cm != null ? cm.getActiveNetworkInfo() : null;
        boolean connected = info != null && info.isConnected();
        b.tvNetwork.setText(connected ? info.getTypeName() : "Not connected");

        IntentFilter ifilter = new IntentFilter(Intent.ACTION_BATTERY_CHANGED);
        Intent batteryStatus = ctx.registerReceiver(null, ifilter);
        if (batteryStatus != null) {
            int level = batteryStatus.getIntExtra(BatteryManager.EXTRA_LEVEL, -1);
            int scale = batteryStatus.getIntExtra(BatteryManager.EXTRA_SCALE, -1);
            int status = batteryStatus.getIntExtra(BatteryManager.EXTRA_STATUS, -1);
            boolean charging = status == BatteryManager.BATTERY_STATUS_CHARGING ||
                    status == BatteryManager.BATTERY_STATUS_FULL;
            int pct = (int) (level * 100 / (float) scale);
            b.tvBattery.setText(pct + "%" + (charging ? " - charging" : ""));
        } else {
            b.tvBattery.setText("Unavailable");
        }

        b.tvDevice.setText(Build.MANUFACTURER + " " + Build.MODEL);
        b.tvOs.setText("Android " + Build.VERSION.RELEASE + " (SDK " + Build.VERSION.SDK_INT + ")");
    }
}
