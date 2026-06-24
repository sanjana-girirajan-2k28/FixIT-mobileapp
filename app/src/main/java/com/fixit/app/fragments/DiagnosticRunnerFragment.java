package com.fixit.app.fragments;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.BatteryManager;
import android.os.Bundle;
import android.os.Environment;
import android.os.StatFs;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.fixit.app.R;
import com.fixit.app.databinding.FragmentDiagnosticRunnerBinding;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class DiagnosticRunnerFragment extends Fragment {

    private static final String ARG_KEY = "problem_key";
    private static final String ARG_TITLE = "problem_title";
    private FragmentDiagnosticRunnerBinding b;

    // Each result: {status, title, detail}
    // status: "pass", "fail", "warn", "info"
    private final List<String[]> results = new ArrayList<>();

    public static DiagnosticRunnerFragment newInstance(String key, String title) {
        DiagnosticRunnerFragment f = new DiagnosticRunnerFragment();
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
        b = FragmentDiagnosticRunnerBinding.inflate(inflater, container, false);

        String key = getArguments() != null ? getArguments().getString(ARG_KEY) : "";
        String title = getArguments() != null ? getArguments().getString(ARG_TITLE) : "";

        b.tvProblemTitle.setText(title);
        b.btnBack.setOnClickListener(v -> requireActivity().onBackPressed());
        b.btnRunAgain.setOnClickListener(v -> {
            b.resultList.removeAllViews();
            results.clear();
            b.tvSummary.setVisibility(View.GONE);
            b.btnRunAgain.setVisibility(View.GONE);
            b.progressBar.setVisibility(View.VISIBLE);
            b.tvChecking.setVisibility(View.VISIBLE);
            runDiagnostics(key);
        });

        b.progressBar.setVisibility(View.VISIBLE);
        b.tvChecking.setVisibility(View.VISIBLE);
        b.tvSummary.setVisibility(View.GONE);
        b.btnRunAgain.setVisibility(View.GONE);

        runDiagnostics(key);

        return b.getRoot();
    }

    private void runDiagnostics(String key) {
        new Thread(() -> {
            switch (key) {
                case "internet_loads": diagInternetLoads(); break;
                case "internet_slow":  diagInternetSlow();  break;
                case "wifi_disconnect": diagWifiDisconnect(); break;
                case "mobile_data":    diagMobileData();    break;
                case "specific_site":  diagSpecificSite();  break;
                case "bt_wont_connect": diagBtWontConnect(); break;
                case "bt_disconnect":  diagBtDisconnect();  break;
                case "bt_choppy":      diagBtChoppy();      break;
                case "bt_cant_find":   diagBtCantFind();    break;
                case "battery_drain":  diagBatteryDrain();  break;
                case "battery_not_charging": diagBatteryNotCharging(); break;
                case "battery_slow_charge":  diagBatterySlowCharge();  break;
                case "battery_jump":   diagBatteryJump();   break;
                case "perf_slow":      diagPerfSlow();      break;
                case "perf_crash":     diagPerfCrash();     break;
                case "perf_restart":   diagPerfRestart();   break;
                case "perf_overheat":  diagPerfOverheat();  break;
                case "cam_blurry":     diagCamBlurry();     break;
                case "cam_crash":      diagCamCrash();      break;
                case "cam_flash":      diagCamFlash();      break;
                case "audio_calls":    diagAudioCalls();    break;
                case "audio_speaker":  diagAudioSpeaker();  break;
                case "audio_mic":      diagAudioMic();      break;
                case "audio_volume":   diagAudioVolume();   break;
                case "calls_drop":     diagCallsDrop();     break;
                case "calls_cant":     diagCallsCant();     break;
                case "calls_sms":      diagCallsSms();      break;
                case "calls_signal":   diagCallsSignal();   break;
                case "storage_full":   diagStorageFull();   break;
                case "storage_install": diagStorageInstall(); break;
                case "storage_open":   diagStorageOpen();   break;
                case "storage_slow":   diagStorageSlow();   break;
            }
            showResults();
        }).start();
    }

    // ─── INTERNET ────────────────────────────────────────────────────────────

    private void diagInternetLoads() {
        boolean connected = isConnected();
        if (!connected) {
            addResult("fail", "No internet connection found",
                    "Your phone is not connected to WiFi or mobile data.\n\n" +
                            "👉 Fix: Go to Settings → WiFi and connect to your network, or enable Mobile Data.");
            return;
        }
        addResult("pass", "Your phone shows it's connected", "WiFi or mobile data is on.");

        boolean googleReachable = pingHost("google.com");
        if (!googleReachable) {
            addResult("fail", "Internet is connected but nothing is loading",
                    "Your phone is connected to WiFi but the internet isn't actually working. " +
                            "This usually means the router has a problem, not your phone.\n\n" +
                            "👉 Fix: Unplug your WiFi router, wait 30 seconds, plug it back in. " +
                            "If using mobile data, toggle airplane mode on and off.");
        } else {
            addResult("pass", "Internet is working", "Pages and services can be reached.");
        }

        boolean firebaseReachable = pingUrl("https://firestore.googleapis.com/v1/projects/fixit-mobileapp/databases/(default)/documents");
        if (!firebaseReachable) {
            addResult("warn", "App services are having trouble",
                    "The app's servers are not responding.\n\n" +
                            "👉 Fix: This is likely a temporary issue. Wait a few minutes and try again.");
        } else {
            addResult("pass", "App services are working fine", "The app can connect to its servers.");
        }
    }

    private void diagInternetSlow() {
        boolean connected = isConnected();
        if (!connected) {
            addResult("fail", "No internet connection found",
                    "👉 Fix: Turn on WiFi or Mobile Data first.");
            return;
        }
        addResult("pass", "Internet connection is active", "");

        long start = System.currentTimeMillis();
        boolean reached = pingHost("google.com");
        long ping = System.currentTimeMillis() - start;

        if (!reached) {
            addResult("fail", "Can't reach the internet at all",
                    "👉 Fix: Restart your router or toggle airplane mode on/off.");
            return;
        }

        if (ping < 200) {
            addResult("pass", "Your internet speed is good", "Response time: " + ping + "ms — that's fast.");
        } else if (ping < 600) {
            addResult("warn", "Your internet is a bit slow (Response: " + ping + "ms)",
                    "👉 Fix: Move closer to your WiFi router. Too many walls between you and the router slow things down.");
        } else {
            addResult("fail", "Your internet is very slow (Response: " + ping + "ms)",
                    "👉 Fix 1: Restart your WiFi router — unplug it, wait 30 seconds, plug back in.\n" +
                            "👉 Fix 2: Too many devices on the same WiFi? Ask others to disconnect temporarily.\n" +
                            "👉 Fix 3: Try switching to mobile data to see if that's faster.");
        }

        // Check RAM since low memory also causes slow browsing
        int ramPct = getRamPercent();
        if (ramPct > 85) {
            addResult("warn", "Your phone's memory is very full",
                    "A full memory can make everything including internet feel slow.\n\n" +
                            "👉 Fix: Restart your phone to free up memory.");
        }
    }

    private void diagWifiDisconnect() {
        boolean connected = isConnected();
        addResult(connected ? "pass" : "fail",
                connected ? "WiFi is currently connected" : "WiFi is currently disconnected", "");

        addResult("info", "Common reasons WiFi keeps disconnecting",
                "1. You are too far from the router — signal is weak.\n" +
                        "2. Too many devices connected to the same router.\n" +
                        "3. Router needs a restart.\n" +
                        "4. Phone's WiFi setting is set to turn off to save battery.");

        addResult("info", "👉 Try these fixes one by one",
                "Fix 1: Move closer to your WiFi router.\n\n" +
                        "Fix 2: Restart your router — unplug it, wait 30 seconds.\n\n" +
                        "Fix 3: Go to Settings → WiFi → Your Network → forget it, then reconnect.\n\n" +
                        "Fix 4: Go to Settings → Battery → turn off 'WiFi off during sleep' or similar option.");
    }

    private void diagMobileData() {
        boolean connected = isConnected();
        if (connected) {
            addResult("warn", "Your internet is currently working",
                    "Mobile data or WiFi seems to be on. If mobile data specifically isn't working, check below.");
        } else {
            addResult("fail", "No internet connection detected", "");
        }

        addResult("info", "👉 Try these fixes for mobile data",
                "Fix 1: Go to Settings → Mobile Network → make sure Mobile Data is ON.\n\n" +
                        "Fix 2: Toggle airplane mode ON for 10 seconds, then turn it OFF.\n\n" +
                        "Fix 3: Go to Settings → Mobile Network → APN settings — if it's empty, contact your network provider.\n\n" +
                        "Fix 4: Remove your SIM card, clean it gently, reinsert it and restart.");
    }

    private void diagSpecificSite() {
        boolean connected = isConnected();
        if (!connected) {
            addResult("fail", "No internet connection",
                    "👉 Fix: Connect to WiFi or turn on mobile data first.");
            return;
        }

        boolean googleOk = pingHost("google.com");
        if (!googleOk) {
            addResult("fail", "Your internet isn't working at all",
                    "👉 Fix: Restart your router or toggle airplane mode.");
            return;
        }

        addResult("pass", "Your internet is working fine overall",
                "The problem is specific to one app or website.");

        addResult("info", "👉 Why one app might not work while others do",
                "Fix 1: That specific app or website might be temporarily down. " +
                        "Check if others are facing the same issue.\n\n" +
                        "Fix 2: Clear the app's cache — go to Settings → Apps → [App Name] → Clear Cache.\n\n" +
                        "Fix 3: Uninstall and reinstall the app.\n\n" +
                        "Fix 4: The app might be blocked on your network (e.g. school/office WiFi blocks certain sites).");
    }

    // ─── BLUETOOTH ────────────────────────────────────────────────────────────

    private void diagBtWontConnect() {
        BluetoothAdapter bt = BluetoothAdapter.getDefaultAdapter();
        if (bt == null) {
            addResult("fail", "This phone does not support Bluetooth", "");
            return;
        }

        if (!bt.isEnabled()) {
            addResult("fail", "Bluetooth is turned OFF on your phone",
                    "👉 Fix: Go to Settings → Bluetooth and turn it ON.");
            return;
        }

        addResult("pass", "Bluetooth is turned on", "");
        addResult("info", "👉 Step by step fix for device not connecting",
                "Step 1: On your earphones/device, hold the button until you see a flashing light (pairing mode).\n\n" +
                        "Step 2: On your phone go to Settings → Bluetooth → find the device and tap it.\n\n" +
                        "Step 3: If it was connected before — tap the device name → Forget, then pair again fresh.\n\n" +
                        "Step 4: Restart both your phone and the Bluetooth device.\n\n" +
                        "Step 5: Make sure the device is charged — low battery can prevent pairing.");
    }

    private void diagBtDisconnect() {
        BluetoothAdapter bt = BluetoothAdapter.getDefaultAdapter();
        boolean btOn = bt != null && bt.isEnabled();
        addResult(btOn ? "pass" : "fail",
                btOn ? "Bluetooth is on" : "Bluetooth is turned off",
                btOn ? "" : "👉 Fix: Turn Bluetooth on in Settings.");

        addResult("info", "👉 Why Bluetooth keeps disconnecting",
                "Fix 1: Distance — keep your device within 5 meters of your phone.\n\n" +
                        "Fix 2: Obstacles — walls, microwaves, and other electronics interfere with Bluetooth.\n\n" +
                        "Fix 3: Low battery on your earphones — charge them fully.\n\n" +
                        "Fix 4: Forget the device and pair again fresh.\n\n" +
                        "Fix 5: Go to Settings → Apps → Bluetooth → Clear Cache.");
    }

    private void diagBtChoppy() {
        addResult("info", "Choppy Bluetooth audio is almost always caused by interference",
                "👉 Fix 1: Keep your phone and device closer together — within 2-3 meters.\n\n" +
                        "👉 Fix 2: Move away from WiFi routers and microwaves — they share the same frequency.\n\n" +
                        "👉 Fix 3: Disconnect other Bluetooth devices connected to your phone.\n\n" +
                        "👉 Fix 4: Charge your earphones — low battery causes audio quality to drop.\n\n" +
                        "👉 Fix 5: Go to Settings → Developer Options → Disable Absolute Volume (if available).");
    }

    private void diagBtCantFind() {
        BluetoothAdapter bt = BluetoothAdapter.getDefaultAdapter();
        if (bt == null || !bt.isEnabled()) {
            addResult("fail", "Bluetooth is off on your phone",
                    "👉 Fix: Turn on Bluetooth in Settings first.");
            return;
        }
        addResult("pass", "Bluetooth is on", "");
        addResult("info", "👉 Why your phone can't find the device",
                "Fix 1: Make sure your device is in PAIRING MODE — usually hold the button " +
                        "for 5-7 seconds until the light flashes rapidly.\n\n" +
                        "Fix 2: The device might already be connected to another phone nearby — disconnect it there first.\n\n" +
                        "Fix 3: Keep the device within 1 meter of your phone during pairing.\n\n" +
                        "Fix 4: Restart both the device and your phone, then try again.");
    }

    // ─── BATTERY ────────────────────────────────────────────────────────────

    private void diagBatteryDrain() {
        Context ctx = requireContext();
        IntentFilter ifilter = new IntentFilter(Intent.ACTION_BATTERY_CHANGED);
        Intent bs = ctx.registerReceiver(null, ifilter);
        if (bs != null) {
            int level = bs.getIntExtra(BatteryManager.EXTRA_LEVEL, -1);
            int scale = bs.getIntExtra(BatteryManager.EXTRA_SCALE, -1);
            int pct = (int)(level * 100 / (float) scale);
            addResult(pct > 20 ? "pass" : "fail",
                    "Current battery: " + pct + "%",
                    pct <= 20 ? "Battery is low right now." : "");
        }

        int ram = getRamPercent();
        if (ram > 80) {
            addResult("warn", "Many apps are running in the background",
                    "Background apps drain battery faster.\n\n" +
                            "👉 Fix: Restart your phone to close all background apps at once.");
        } else {
            addResult("pass", "Background app usage looks normal", "");
        }

        addResult("info", "👉 How to stop fast battery drain",
                "Fix 1: Lower screen brightness — the screen uses the most battery.\n\n" +
                        "Fix 2: Go to Settings → Battery → Battery Usage — check which app is using the most.\n\n" +
                        "Fix 3: Turn off WiFi, Bluetooth, and GPS when you're not using them.\n\n" +
                        "Fix 4: Enable Battery Saver mode in Settings → Battery.\n\n" +
                        "Fix 5: If battery drains even when phone is off, the battery may need replacement.");
    }

    private void diagBatteryNotCharging() {
        Context ctx = requireContext();
        IntentFilter ifilter = new IntentFilter(Intent.ACTION_BATTERY_CHANGED);
        Intent bs = ctx.registerReceiver(null, ifilter);
        boolean charging = false;
        if (bs != null) {
            int status = bs.getIntExtra(BatteryManager.EXTRA_STATUS, -1);
            charging = status == BatteryManager.BATTERY_STATUS_CHARGING ||
                    status == BatteryManager.BATTERY_STATUS_FULL;
        }

        if (charging) {
            addResult("pass", "Your phone IS charging right now",
                    "The phone detects it is connected to a charger. If it feels slow, see slow charging tips.");
        } else {
            addResult("fail", "Phone is not detecting a charger",
                    "👉 Fix 1: Try a different charging cable — cables break internally even if they look fine.\n\n" +
                            "👉 Fix 2: Clean the charging port gently with a dry toothbrush — dust and lint block the connection.\n\n" +
                            "👉 Fix 3: Try a different charger/adapter.\n\n" +
                            "👉 Fix 4: Restart your phone and plug in again.\n\n" +
                            "👉 Fix 5: If nothing works, the charging port may be physically damaged — visit a repair shop.");
        }
    }

    private void diagBatterySlowCharge() {
        addResult("info", "👉 Why your phone charges slowly",
                "Fix 1: Use the original charger that came with your phone — cheap chargers provide less power.\n\n" +
                        "Fix 2: Use a wall socket, not a laptop USB port — laptop ports give very low power.\n\n" +
                        "Fix 3: Turn on Airplane Mode while charging — it charges up to 30% faster.\n\n" +
                        "Fix 4: Turn the phone OFF completely while charging for fastest speed.\n\n" +
                        "Fix 5: Check your charging cable for bends or damage near the connector.");
    }

    private void diagBatteryJump() {
        addResult("info", "👉 Why battery percentage jumps randomly",
                "This almost always means the battery is old or damaged.\n\n" +
                        "Fix 1: Drain your phone completely to 0% and charge to 100% in one go — do this once to recalibrate.\n\n" +
                        "Fix 2: Go to Settings → Battery and check battery health if your phone supports it.\n\n" +
                        "Fix 3: If the phone is more than 2 years old, the battery likely needs replacement — visit a repair shop.");
    }

    // ─── PERFORMANCE ────────────────────────────────────────────────────────

    private void diagPerfSlow() {
        int ram = getRamPercent();
        if (ram >= 85) {
            addResult("fail", "Your phone's memory is almost full (" + ram + "% used)",
                    "This is the most likely reason your phone is slow.\n\n" +
                            "👉 Fix: Restart your phone right now — this clears memory and usually fixes slowness immediately.");
        } else if (ram >= 65) {
            addResult("warn", "Memory usage is high (" + ram + "% used)",
                    "👉 Fix: Close apps you are not using — press the recent apps button and swipe them away.");
        } else {
            addResult("pass", "Memory is not the issue (" + ram + "% used)", "");
        }

        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        double freeGb = (statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong()) / 1e9;
        if (freeGb < 1.0) {
            addResult("fail", "Storage is almost full (" + String.format("%.1f", freeGb) + " GB left)",
                    "A full storage makes your phone very slow.\n\n" +
                            "👉 Fix: Delete photos and videos you don't need, or move them to Google Photos.");
        } else {
            addResult("pass", "Storage is fine (" + String.format("%.1f", freeGb) + " GB free)", "");
        }

        addResult("info", "👉 Other ways to speed up your phone",
                "Tip 1: Go to Settings → Apps → see which apps you haven't used in months and uninstall them.\n\n" +
                        "Tip 2: Clear cache — Settings → Storage → Cached Data → Clear.\n\n" +
                        "Tip 3: Turn off animations — Settings → Developer Options → Window Animation Scale → Off.\n\n" +
                        "Tip 4: If phone is old (3+ years), a factory reset may help — but back up your data first.");
    }

    private void diagPerfCrash() {
        int ram = getRamPercent();
        if (ram >= 80) {
            addResult("warn", "Memory is very high — this causes app crashes",
                    "👉 Fix: Restart your phone to free up memory.");
        }

        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        double freeGb = (statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong()) / 1e9;
        if (freeGb < 0.5) {
            addResult("fail", "Storage is critically full",
                    "Apps crash when there is no storage left.\n\n" +
                            "👉 Fix: Delete files or apps immediately to free up space.");
        }

        addResult("info", "👉 How to fix apps that keep crashing",
                "Fix 1: Go to Settings → Apps → [App Name] → Clear Cache — try this first.\n\n" +
                        "Fix 2: Go to Settings → Apps → [App Name] → Clear Data (warning: resets the app).\n\n" +
                        "Fix 3: Uninstall and reinstall the app fresh from the Play Store.\n\n" +
                        "Fix 4: Check if there's an update for the app in Play Store.\n\n" +
                        "Fix 5: Restart your phone and try again.");
    }

    private void diagPerfRestart() {
        addResult("info", "👉 Why your phone restarts on its own",
                "Fix 1: Battery issue — if the battery is old or swollen, it causes random restarts. " +
                        "Check if your phone's back is slightly raised/bulging.\n\n" +
                        "Fix 2: Overheating — if the phone gets very hot, it restarts to protect itself. " +
                        "Let it cool down and avoid using it while charging.\n\n" +
                        "Fix 3: A specific app is causing it — go to Settings → Battery → Battery Usage " +
                        "and check if one app is using unusually high power.\n\n" +
                        "Fix 4: Software issue — go to Settings → System → Software Update and install any updates.\n\n" +
                        "Fix 5: If it happens very often, consider a factory reset as a last resort.");
    }

    private void diagPerfOverheat() {
        addResult("info", "👉 Why your phone is overheating and how to cool it down",
                "Fix 1: Stop using the phone and let it rest for 10-15 minutes.\n\n" +
                        "Fix 2: Remove the phone case temporarily — cases trap heat.\n\n" +
                        "Fix 3: Close all apps — press recent apps button and close everything.\n\n" +
                        "Fix 4: Turn off WiFi, Bluetooth, and GPS if not needed.\n\n" +
                        "Fix 5: Don't use the phone while it's charging — that combination generates the most heat.\n\n" +
                        "Fix 6: Check Settings → Battery → Battery Usage for any app using too much power.");
    }

    // ─── CAMERA ────────────────────────────────────────────────────────────

    private void diagCamBlurry() {
        addResult("info", "👉 Why your photos are blurry",
                "Fix 1: Clean the camera lens with a soft cloth — fingerprints and dust are the most common cause.\n\n" +
                        "Fix 2: Tap on the subject in the camera app to focus on it before taking the photo.\n\n" +
                        "Fix 3: Hold your phone steady — blurry photos are often caused by movement.\n\n" +
                        "Fix 4: In low light, photos get blurry. Use the torch or move to a brighter area.\n\n" +
                        "Fix 5: Go to Settings → Apps → Camera → Clear Cache.");
    }

    private void diagCamCrash() {
        int ram = getRamPercent();
        if (ram >= 80) {
            addResult("warn", "Memory is very high — this can cause the camera to crash",
                    "👉 Fix: Restart your phone first, then try the camera.");
        }

        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        double freeGb = (statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong()) / 1e9;
        if (freeGb < 0.5) {
            addResult("fail", "Storage is critically full",
                    "The camera cannot save photos when storage is full — so it crashes.\n\n" +
                            "👉 Fix: Free up storage space first.");
        } else {
            addResult("pass", "Storage has enough space for photos", "");
        }

        addResult("info", "👉 Other fixes for camera crashing",
                "Fix 1: Go to Settings → Apps → Camera → Clear Cache.\n\n" +
                        "Fix 2: Restart your phone.\n\n" +
                        "Fix 3: Check if your phone has a software update — Settings → System → Updates.");
    }

    private void diagCamFlash() {
        addResult("info", "👉 Why your flash might not be working",
                "Fix 1: Check if the torch/flashlight works from the notification panel. " +
                        "If torch works but camera flash doesn't — it's a camera app issue.\n\n" +
                        "Fix 2: Go to Settings → Apps → Camera → Clear Cache and try again.\n\n" +
                        "Fix 3: Make sure the camera is not in a mode that disables flash (like panorama or front camera).\n\n" +
                        "Fix 4: If torch also doesn't work — restart your phone.\n\n" +
                        "Fix 5: If nothing works after restart, the flash hardware may be damaged — visit a repair shop.");
    }

    // ─── AUDIO ────────────────────────────────────────────────────────────

    private void diagAudioCalls() {
        addResult("info", "👉 Why there's no sound during calls",
                "Fix 1: Check if the call volume is turned up — press the volume UP button during a call.\n\n" +
                        "Fix 2: Make sure earphones are not plugged in — if they are, sound goes to earphones not speaker.\n\n" +
                        "Fix 3: During a call, tap the speaker icon to switch to speakerphone and test.\n\n" +
                        "Fix 4: Go to Settings → Sound → check that call volume is not muted.\n\n" +
                        "Fix 5: Restart your phone and try a test call.");
    }

    private void diagAudioSpeaker() {
        addResult("info", "👉 Why your speaker is not working",
                "Fix 1: Make sure the volume is turned up — press volume UP button.\n\n" +
                        "Fix 2: Check if phone is in silent or vibrate mode — look for the silent switch.\n\n" +
                        "Fix 3: Make sure no earphones/Bluetooth device is connected — sound might be going there.\n\n" +
                        "Fix 4: Clean the speaker grill gently with a dry brush — dust blocks sound.\n\n" +
                        "Fix 5: Go to Settings → Apps → Clear cache of your music or video app.\n\n" +
                        "Fix 6: Restart your phone.\n\n" +
                        "Fix 7: If speaker makes crackling sound or no sound at all after restart — hardware damage, visit repair shop.");
    }

    private void diagAudioMic() {
        addResult("info", "👉 Why your microphone is not working",
                "Fix 1: Clean the microphone hole (small hole at the bottom of your phone) with a dry brush.\n\n" +
                        "Fix 2: Remove your phone case — some cases accidentally cover the microphone.\n\n" +
                        "Fix 3: Check app permissions — Settings → Apps → [App] → Permissions → make sure Microphone is allowed.\n\n" +
                        "Fix 4: Test with a different app (e.g. try voice recorder if problem is in calls).\n\n" +
                        "Fix 5: Restart your phone.\n\n" +
                        "Fix 6: If microphone works in some apps but not others — it's a permission issue. " +
                        "If it doesn't work anywhere — hardware damage, visit repair shop.");
    }

    private void diagAudioVolume() {
        addResult("info", "👉 Why volume buttons are not responding",
                "Fix 1: Restart your phone — this fixes most button issues caused by software.\n\n" +
                        "Fix 2: Check if your phone case is pressing the button accidentally.\n\n" +
                        "Fix 3: Go to Settings → Accessibility → check if any setting is controlling volume.\n\n" +
                        "Fix 4: Try using the on-screen volume slider in Settings → Sound.\n\n" +
                        "Fix 5: If the button is physically stuck or damaged — visit a repair shop.");
    }

    // ─── CALLS ────────────────────────────────────────────────────────────

    private void diagCallsDrop() {
        boolean connected = isConnected();
        addResult(connected ? "pass" : "warn",
                connected ? "Internet/data is active" : "No data connection detected", "");

        addResult("info", "👉 Why calls keep dropping",
                "Fix 1: You are likely in a weak signal area. Move to an open area or near a window.\n\n" +
                        "Fix 2: Toggle airplane mode ON for 10 seconds, then OFF — this refreshes your network connection.\n\n" +
                        "Fix 3: Go to Settings → Mobile Network → Network Mode — try switching between 4G and 3G.\n\n" +
                        "Fix 4: Remove and reinsert your SIM card after restarting.\n\n" +
                        "Fix 5: Contact your network provider — there might be a tower issue in your area.");
    }

    private void diagCallsCant() {
        addResult("info", "👉 Why you can't make or receive calls",
                "Fix 1: Check if you have signal bars at the top of your screen — if no bars, no coverage.\n\n" +
                        "Fix 2: Toggle airplane mode ON then OFF to refresh network.\n\n" +
                        "Fix 3: Make sure Do Not Disturb mode is not ON — Settings → Sound → Do Not Disturb.\n\n" +
                        "Fix 4: Check call barring — Settings → Phone/Calls → Call Barring — make sure it's off.\n\n" +
                        "Fix 5: Remove and reinsert SIM card.\n\n" +
                        "Fix 6: If your SIM shows but still no calls — contact your network provider, your SIM may need replacement.");
    }

    private void diagCallsSms() {
        addResult("info", "👉 Why SMS is not sending",
                "Fix 1: Check if you have mobile network signal — SMS needs signal even without data.\n\n" +
                        "Fix 2: Go to Settings → Apps → Messages → Clear Cache.\n\n" +
                        "Fix 3: Check your SMS centre number — Settings → Messages → More → SMS Centre. " +
                        "Contact your network provider for the correct number.\n\n" +
                        "Fix 4: Make sure the recipient's number is saved with country code (e.g. +91...).\n\n" +
                        "Fix 5: Try sending from a different messaging app.");
    }

    private void diagCallsSignal() {
        addResult("info", "👉 Why there's no signal in a coverage area",
                "Fix 1: Toggle airplane mode ON for 30 seconds, then OFF — forces phone to reconnect to towers.\n\n" +
                        "Fix 2: Restart your phone completely.\n\n" +
                        "Fix 3: Remove and reinsert your SIM card.\n\n" +
                        "Fix 4: Go to Settings → Mobile Network → Network Operators → Search manually and select your provider.\n\n" +
                        "Fix 5: If others on the same network have signal but you don't — your SIM may be faulty. Visit a store.");
    }

    // ─── STORAGE & APPS ────────────────────────────────────────────────────

    private void diagStorageFull() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        double freeGb = (statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong()) / 1e9;

        if (freeGb < 0.5) {
            addResult("fail", "Storage is critically full (" + String.format("%.1f", freeGb) + " GB left)",
                    "This will cause your phone to slow down and apps to crash.\n\n" +
                            "👉 Fix immediately: Delete photos/videos you don't need.");
        } else if (freeGb < 2.0) {
            addResult("warn", "Storage is getting low (" + String.format("%.1f", freeGb) + " GB left)",
                    "👉 Fix soon: Free up space before it causes problems.");
        } else {
            addResult("pass", "Storage is fine (" + String.format("%.1f", freeGb) + " GB free)", "");
        }

        addResult("info", "👉 How to free up storage quickly",
                "Tip 1: Go to Settings → Storage → to see what's taking the most space.\n\n" +
                        "Tip 2: Back up photos to Google Photos and delete them from the phone.\n\n" +
                        "Tip 3: Go to Settings → Apps → sort by size — uninstall apps you haven't used in months.\n\n" +
                        "Tip 4: Clear app caches — Settings → Storage → Cached Data → Clear All.");
    }

    private void diagStorageInstall() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        double freeGb = (statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong()) / 1e9;

        if (freeGb < 0.5) {
            addResult("fail", "Not enough storage to install apps (" + String.format("%.1f", freeGb) + " GB left)",
                    "👉 Fix: Free up storage first — delete photos, videos, or unused apps.");
        } else {
            addResult("pass", "Storage is not the issue", "There is enough space.");
        }

        boolean connected = isConnected();
        if (!connected) {
            addResult("fail", "No internet connection",
                    "👉 Fix: Connect to WiFi or mobile data to download from Play Store.");
        } else {
            addResult("pass", "Internet is connected", "");
        }

        addResult("info", "👉 Other reasons an app won't install",
                "Fix 1: Open Play Store → tap your profile photo → Manage Apps → check for pending updates.\n\n" +
                        "Fix 2: Go to Settings → Apps → Google Play Store → Clear Cache.\n\n" +
                        "Fix 3: Restart your phone and try again.\n\n" +
                        "Fix 4: Check if your Android version is compatible with the app.");
    }

    private void diagStorageOpen() {
        int ram = getRamPercent();
        if (ram >= 85) {
            addResult("warn", "Memory is very full — app may not open due to this",
                    "👉 Fix: Restart your phone first.");
        }

        addResult("info", "👉 Why an app won't open",
                "Fix 1: Go to Settings → Apps → [App Name] → Clear Cache — try opening again.\n\n" +
                        "Fix 2: Go to Settings → Apps → [App Name] → Force Stop — then open the app.\n\n" +
                        "Fix 3: Check if the app has an update in Play Store.\n\n" +
                        "Fix 4: Uninstall and reinstall the app.\n\n" +
                        "Fix 5: Restart your phone.");
    }

    private void diagStorageSlow() {
        int ram = getRamPercent();
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        double freeGb = (statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong()) / 1e9;

        if (ram >= 75) {
            addResult("warn", "Memory is high — this slows all apps",
                    "👉 Fix: Close other apps or restart your phone.");
        }
        if (freeGb < 1.0) {
            addResult("warn", "Low storage also slows apps",
                    "👉 Fix: Free up space on your phone.");
        }

        addResult("info", "👉 How to speed up a slow app",
                "Fix 1: Go to Settings → Apps → [App Name] → Clear Cache.\n\n" +
                        "Fix 2: Uninstall and reinstall for a fresh start.\n\n" +
                        "Fix 3: Check if there's an update in Play Store — updates often fix slowness.\n\n" +
                        "Fix 4: Avoid using the app while charging if your phone gets hot — heat slows everything down.");
    }

    // ─── HELPERS ────────────────────────────────────────────────────────────

    private boolean isConnected() {
        ConnectivityManager cm = (ConnectivityManager) requireContext()
                .getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo info = cm != null ? cm.getActiveNetworkInfo() : null;
        return info != null && info.isConnected();
    }

    private boolean pingHost(String host) {
        try {
            InetAddress addr = InetAddress.getByName(host);
            return addr.isReachable(3000);
        } catch (Exception e) {
            return false;
        }
    }

    private boolean pingUrl(String urlStr) {
        try {
            HttpURLConnection conn = (HttpURLConnection) new URL(urlStr).openConnection();
            conn.setConnectTimeout(4000);
            conn.setReadTimeout(4000);
            conn.setRequestMethod("GET");
            int code = conn.getResponseCode();
            conn.disconnect();
            return code == 200 || code == 401 || code == 403;
        } catch (IOException e) {
            return false;
        }
    }

    private int getRamPercent() {
        long max = Runtime.getRuntime().maxMemory();
        long used = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
        return (int)((used * 100) / max);
    }

    private void addResult(String status, String title, String detail) {
        results.add(new String[]{status, title, detail});
    }

    private void showResults() {
        if (getActivity() == null) return;
        getActivity().runOnUiThread(() -> {
            b.progressBar.setVisibility(View.GONE);
            b.tvChecking.setVisibility(View.GONE);

            LayoutInflater inflater = LayoutInflater.from(requireContext());
            boolean hasIssue = false;

            for (String[] r : results) {
                String status = r[0];
                String title  = r[1];
                String detail = r[2];

                if (status.equals("fail") || status.equals("warn")) hasIssue = true;

                View row = inflater.inflate(R.layout.item_result, b.resultList, false);
                TextView tvIcon   = row.findViewById(R.id.resultIcon);
                TextView tvTitle  = row.findViewById(R.id.resultTitle);
                TextView tvDetail = row.findViewById(R.id.resultDetail);

                switch (status) {
                    case "pass": tvIcon.setText("✅"); break;
                    case "fail": tvIcon.setText("❌"); break;
                    case "warn": tvIcon.setText("⚠️"); break;
                    default:     tvIcon.setText("💡"); break;
                }

                tvTitle.setText(title);
                if (detail != null && !detail.isEmpty()) {
                    tvDetail.setText(detail);
                    tvDetail.setVisibility(View.VISIBLE);
                } else {
                    tvDetail.setVisibility(View.GONE);
                }

                b.resultList.addView(row);
            }

            b.tvSummary.setText(hasIssue
                    ? "We found some issues. Follow the steps above to fix them."
                    : "✅ Everything looks fine! If the problem continues, try raising a support ticket.");
            b.tvSummary.setVisibility(View.VISIBLE);
            b.btnRunAgain.setVisibility(View.VISIBLE);
        });
    }
}
