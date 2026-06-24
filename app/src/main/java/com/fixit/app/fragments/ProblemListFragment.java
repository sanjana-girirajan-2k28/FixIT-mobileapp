package com.fixit.app.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.fixit.app.R;
import com.fixit.app.databinding.FragmentProblemListBinding;

import java.util.HashMap;
import java.util.Map;

public class ProblemListFragment extends Fragment {

    private static final String ARG_KEY = "category_key";
    private static final String ARG_TITLE = "category_title";
    private FragmentProblemListBinding b;

    // {category_key -> [ {problem_title, problem_key} ]}
    private static final Map<String, String[][]> PROBLEMS = new HashMap<>();

    static {
        PROBLEMS.put("internet", new String[][]{
                {"Internet connected but nothing loads", "internet_loads"},
                {"Internet is very slow", "internet_slow"},
                {"WiFi keeps disconnecting", "wifi_disconnect"},
                {"Mobile data not working", "mobile_data"},
                {"Can't connect to a specific app/website", "specific_site"}
        });
        PROBLEMS.put("bluetooth", new String[][]{
                {"Airpods / earphones won't connect", "bt_wont_connect"},
                {"Bluetooth keeps disconnecting", "bt_disconnect"},
                {"Audio is choppy or laggy", "bt_choppy"},
                {"Can't find device to pair", "bt_cant_find"}
        });
        PROBLEMS.put("battery", new String[][]{
                {"Battery draining too fast", "battery_drain"},
                {"Phone not charging", "battery_not_charging"},
                {"Phone charging very slowly", "battery_slow_charge"},
                {"Battery percentage jumping randomly", "battery_jump"}
        });
        PROBLEMS.put("performance", new String[][]{
                {"Phone is lagging or slow", "perf_slow"},
                {"Apps keep crashing", "perf_crash"},
                {"Phone keeps restarting itself", "perf_restart"},
                {"Phone is overheating", "perf_overheat"}
        });
        PROBLEMS.put("camera", new String[][]{
                {"Photos are blurry", "cam_blurry"},
                {"Camera app keeps crashing", "cam_crash"},
                {"Flash not working", "cam_flash"}
        });
        PROBLEMS.put("audio", new String[][]{
                {"No sound during calls", "audio_calls"},
                {"Speaker not working", "audio_speaker"},
                {"Microphone not working", "audio_mic"},
                {"Volume buttons not responding", "audio_volume"}
        });
        PROBLEMS.put("calls", new String[][]{
                {"Calls keep dropping", "calls_drop"},
                {"Can't make or receive calls", "calls_cant"},
                {"SMS not sending", "calls_sms"},
                {"No signal even in coverage area", "calls_signal"}
        });
        PROBLEMS.put("storage", new String[][]{
                {"Phone storage is full", "storage_full"},
                {"App not installing", "storage_install"},
                {"App not opening", "storage_open"},
                {"App running very slow", "storage_slow"}
        });
    }

    public static ProblemListFragment newInstance(String key, String title) {
        ProblemListFragment f = new ProblemListFragment();
        Bundle args = new Bundle();
        args.putString(ARG_KEY, key);
        args.putString(ARG_TITLE, title);
        f.setArguments(args);
        return f;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        b = FragmentProblemListBinding.inflate(inflater, container, false);

        String key = getArguments() != null ? getArguments().getString(ARG_KEY) : "";
        String title = getArguments() != null ? getArguments().getString(ARG_TITLE) : "";

        b.tvCategoryTitle.setText(title);
        b.btnBack.setOnClickListener(v -> requireActivity().onBackPressed());

        String[][] problems = PROBLEMS.get(key);
        if (problems != null) {
            for (String[] problem : problems) {
                View row = inflater.inflate(R.layout.item_problem, b.problemList, false);
                ((TextView) row.findViewById(R.id.problemTitle)).setText(problem[0]);

                String problemKey = problem[1];
                String problemTitle = problem[0];
                row.setOnClickListener(v -> openRunner(problemKey, problemTitle));
                b.problemList.addView(row);
            }
        }

        return b.getRoot();
    }

    private void openRunner(String problemKey, String problemTitle) {
        DiagnosticRunnerFragment fragment = DiagnosticRunnerFragment.newInstance(problemKey, problemTitle);
        requireActivity().getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.container, fragment)
                .addToBackStack(null)
                .commit();
    }
}
