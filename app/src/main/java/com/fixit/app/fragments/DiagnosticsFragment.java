package com.fixit.app.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.fixit.app.R;
import com.fixit.app.databinding.FragmentDiagnosticsBinding;

public class DiagnosticsFragment extends Fragment {
    private FragmentDiagnosticsBinding b;

    // {icon_drawable, title, desc, problem_count, category_key}
    private static final Object[][] CATEGORIES = {
            {R.drawable.ic_wifi,    "Internet & Network",  "Slow internet, WiFi issues, can't load pages",     "5", "internet"},
            {R.drawable.ic_keyboard,     "Bluetooth",           "Earphones won't connect, choppy audio, can't pair","4", "bluetooth"},
            {R.drawable.ic_cloud,   "Battery",             "Draining fast, not charging, overheating",         "4", "battery"},
            {R.drawable.ic_phone,   "Phone Performance",   "Phone lagging, apps crashing, phone restarting",   "4", "performance"},
            {R.drawable.ic_inbox,   "Camera",              "Blurry photos, camera crashing, flash not working","3", "camera"},
            {R.drawable.ic_mail,    "Audio & Sound",       "No sound, microphone not working, speaker issues", "4", "audio"},
            {R.drawable.ic_activity,"Calls & SMS",         "Calls dropping, can't send SMS, no signal",        "4", "calls"},
            {R.drawable.ic_shield,  "Storage & Apps",      "Storage full, app not installing, app not opening","4", "storage"},
    };

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        b = FragmentDiagnosticsBinding.inflate(inflater, container, false);

        for (Object[] cat : CATEGORIES) {
            View card = inflater.inflate(R.layout.item_category, b.categoryList, false);

            ((ImageView) card.findViewById(R.id.icon)).setImageResource((int) cat[0]);
            ((TextView)  card.findViewById(R.id.title)).setText((String) cat[1]);
            ((TextView)  card.findViewById(R.id.desc)).setText((String) cat[2]);
            ((TextView)  card.findViewById(R.id.count)).setText((String) cat[3] + " checks");

            String key   = (String) cat[4];
            String title = (String) cat[1];
            card.setOnClickListener(v -> openCategory(key, title));
            b.categoryList.addView(card);
        }

        return b.getRoot();
    }

    private void openCategory(String key, String title) {
        ProblemListFragment fragment = ProblemListFragment.newInstance(key, title);
        requireActivity().getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.container, fragment)
                .addToBackStack(null)
                .commit();
    }
}