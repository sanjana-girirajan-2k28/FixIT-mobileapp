package com.fixit.app.data;

import android.graphics.Color;

import com.fixit.app.R;
import com.fixit.app.models.Category;
import com.fixit.app.models.Faq;
import com.fixit.app.models.Issue;
import com.fixit.app.models.Shortcut;
import com.fixit.app.models.Solution;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DataSource {

    public static final List<Category> CATEGORIES = new ArrayList<>();
    public static final List<Faq> FAQS = new ArrayList<>();
    public static final List<Shortcut> SHORTCUTS = new ArrayList<>();

    private static Issue iss(String id, String title, String desc,
                             String l1Title, String[] l1,
                             String l2Title, String[] l2,
                             String l3Title, String[] l3) {
        return new Issue(id, title, desc, Arrays.asList(
                new Solution(1, l1Title, Arrays.asList(l1)),
                new Solution(2, l2Title, Arrays.asList(l2)),
                new Solution(3, l3Title, Arrays.asList(l3))));
    }

    static {
        // ============================ NETWORK & INTERNET ============================
        CATEGORIES.add(new Category("network", "Network & Internet",
                "WiFi, VPN, DNS and connectivity issues",
                R.drawable.ic_wifi, Color.parseColor("#0EA5E9"),
                Arrays.asList(
                        iss("wifi", "WiFi not connecting", "Cannot connect to a wireless network",
                                "Basic checks", new String[]{
                                        "Toggle WiFi off and back on",
                                        "Forget the network and reconnect",
                                        "Move closer to the router"},
                                "Reset network", new String[]{
                                        "Restart device and router",
                                        "Renew IP address",
                                        "Update wireless adapter drivers"},
                                "Advanced fix", new String[]{
                                        "Reset network settings",
                                        "Flush DNS cache",
                                        "Try static IP and Cloudflare DNS (1.1.1.1)"}),
                        iss("slow", "Slow internet", "Browsing is slower than expected",
                                "Quick speed test", new String[]{
                                        "Run a speed test",
                                        "Close bandwidth-heavy apps",
                                        "Switch to 5 GHz WiFi if available"},
                                "Router tuning", new String[]{
                                        "Reboot modem and router",
                                        "Reposition router centrally",
                                        "Update router firmware"},
                                "Deep diagnostics", new String[]{
                                        "Run traceroute to find bottlenecks",
                                        "Contact your ISP",
                                        "Consider mesh WiFi or wired Ethernet"}),
                        iss("vpn", "VPN won't connect", "VPN client fails to connect",
                                "Reconnect", new String[]{
                                        "Disconnect and reconnect",
                                        "Check username and password",
                                        "Try a different server"},
                                "Network compatibility", new String[]{
                                        "Disable other VPNs",
                                        "Switch network",
                                        "Reinstall the VPN client"},
                                "Protocol changes", new String[]{
                                        "Change protocol (IKEv2/OpenVPN/WireGuard)",
                                        "Allow VPN ports through firewall",
                                        "Contact IT for updated config"}),
                        iss("eth", "Ethernet not working", "Wired connection has no link",
                                "Cable check", new String[]{
                                        "Reseat both ends of the cable",
                                        "Try a different cable",
                                        "Check the port LED is lit"},
                                "Adapter reset", new String[]{
                                        "Disable and re-enable the adapter",
                                        "Restart the computer",
                                        "Update Ethernet drivers"},
                                "Switch / port issue", new String[]{
                                        "Try a different switch port",
                                        "Test on another computer",
                                        "Contact IT to check the network port"}),
                        iss("dns", "DNS resolution errors", "Sites won't load by name",
                                "Quick fix", new String[]{
                                        "Try the site by IP if known",
                                        "Restart the browser",
                                        "Disable browser DNS-over-HTTPS"},
                                "Flush and switch DNS", new String[]{
                                        "Flush the DNS cache",
                                        "Set DNS to 1.1.1.1 or 8.8.8.8",
                                        "Restart networking"},
                                "Deeper checks", new String[]{
                                        "Run nslookup against multiple servers",
                                        "Check hosts file for stale entries",
                                        "Contact IT to check internal DNS"}),
                        iss("dropping", "WiFi keeps dropping", "Connection drops randomly",
                                "Position and band", new String[]{
                                        "Move closer to the router",
                                        "Switch between 2.4 and 5 GHz",
                                        "Forget and rejoin the network"},
                                "Driver and power", new String[]{
                                        "Update wireless driver",
                                        "Disable adapter power saving",
                                        "Disable Bluetooth temporarily"},
                                "Router-side", new String[]{
                                        "Update router firmware",
                                        "Change WiFi channel",
                                        "Replace aging router or AP"}),
                        iss("limited", "Limited connectivity", "Connected but no internet",
                                "Quick reset", new String[]{
                                        "Disconnect and reconnect",
                                        "Restart device and router",
                                        "Toggle airplane mode on/off"},
                                "IP and DNS", new String[]{
                                        "Renew IP address",
                                        "Reset DNS to automatic",
                                        "Disable any active VPN"},
                                "Network stack reset", new String[]{
                                        "Reset Winsock / network stack",
                                        "Check captive portal sign-in",
                                        "Contact IT to verify DHCP scope"}),
                        iss("proxy", "Proxy authentication failing", "Proxy keeps asking for credentials",
                                "Re-enter credentials", new String[]{
                                        "Sign out and sign back in",
                                        "Re-enter proxy username and password",
                                        "Confirm with IT the proxy URL"},
                                "Browser settings", new String[]{
                                        "Clear saved proxy credentials",
                                        "Reset browser network settings",
                                        "Try a different browser"},
                                "System and certificates", new String[]{
                                        "Reinstall company root certificate",
                                        "Verify system clock is correct",
                                        "Reapply proxy auto-config (PAC) URL"}),
                        iss("calls", "Video calls drop", "Calls in Teams/Zoom keep dropping",
                                "Bandwidth", new String[]{
                                        "Close other heavy apps",
                                        "Disable HD video",
                                        "Switch to wired or 5 GHz WiFi"},
                                "App and audio", new String[]{
                                        "Update the meeting app",
                                        "Restart the audio / video device",
                                        "Try the web client as a test"},
                                "Network quality", new String[]{
                                        "Check ping and jitter to the server",
                                        "Disable VPN if not needed",
                                        "Contact IT to whitelist meeting URLs"}),
                        iss("firewall", "Site or app blocked", "Firewall is blocking access",
                                "Confirm the block", new String[]{
                                        "Try the URL on another network",
                                        "Note exact error message",
                                        "Check if blocked by category"},
                                "Local checks", new String[]{
                                        "Pause local antivirus briefly",
                                        "Check Windows / macOS firewall rules",
                                        "Disable browser extensions"},
                                "Request access", new String[]{
                                        "File a request with IT for an exception",
                                        "Provide business justification",
                                        "Use approved alternative if available"}))));

        // ============================ LOGIN & AUTHENTICATION ============================
        CATEGORIES.add(new Category("auth", "Login & Authentication",
                "Passwords, accounts and 2FA",
                R.drawable.ic_lock, Color.parseColor("#6366F1"),
                Arrays.asList(
                        iss("forgot", "Forgot password", "Cannot remember password",
                                "Self-reset", new String[]{
                                        "Use 'Forgot password' link",
                                        "Check spam folder for reset email",
                                        "Confirm correct account email"},
                                "Recovery options", new String[]{
                                        "Use backup email or recovery phone",
                                        "Use 2FA recovery codes",
                                        "Clear browser cache and cookies"},
                                "Manual reset", new String[]{
                                        "Verify identity with IT",
                                        "Request a temporary password",
                                        "Set up a password manager"}),
                        iss("locked", "Account locked", "Too many failed attempts",
                                "Wait it out", new String[]{
                                        "Wait 15-30 minutes",
                                        "Do not retry passwords",
                                        "Try from a trusted device"},
                                "Verify identity", new String[]{
                                        "Use 'Unlock account' link",
                                        "Confirm via SMS or email",
                                        "Reset password before next sign-in"},
                                "Admin unlock", new String[]{
                                        "Contact IT to unlock account",
                                        "Review for suspicious activity",
                                        "Enable 2FA after restoring access"}),
                        iss("2fa", "2FA not working", "Codes are not accepted",
                                "Re-sync code", new String[]{
                                        "Set phone time to automatic",
                                        "Wait for a fresh code",
                                        "Try backup SMS code"},
                                "Restore authenticator", new String[]{
                                        "Use backup recovery code",
                                        "Re-add account from backup",
                                        "Update authenticator app"},
                                "Reset 2FA", new String[]{
                                        "Contact IT to reset 2FA",
                                        "Move to hardware key (YubiKey)",
                                        "Save new recovery codes securely"}),
                        iss("mfa_lost", "Lost MFA device", "Authenticator phone is missing",
                                "Use backups", new String[]{
                                        "Use a printed recovery code",
                                        "Try alternate sign-in method (SMS/email)",
                                        "Sign in from a previously trusted device"},
                                "Reset method", new String[]{
                                        "Open security settings on a trusted device",
                                        "Remove the lost authenticator",
                                        "Add a new authenticator on the new phone"},
                                "Identity verification", new String[]{
                                        "Open a ticket with IT",
                                        "Be ready to verify identity (ID/manager)",
                                        "Re-enroll MFA from a clean device"}),
                        iss("sso", "SSO not redirecting", "Single sign-on hangs or fails",
                                "Browser hygiene", new String[]{
                                        "Clear cookies for the SSO domain",
                                        "Try a private / incognito window",
                                        "Disable browser extensions"},
                                "Account state", new String[]{
                                        "Sign out of all sessions",
                                        "Check for region or tenant mismatch",
                                        "Try a different browser"},
                                "Federation issue", new String[]{
                                        "Verify identity provider is up",
                                        "Check certificate expiry",
                                        "Contact IT for SSO trust check"}),
                        iss("expired", "Password expired", "Forced to change password",
                                "Set new password", new String[]{
                                        "Sign in via web portal to be prompted",
                                        "Pick a strong unique password",
                                        "Save it in a password manager"},
                                "Sync everywhere", new String[]{
                                        "Update password on phone mail apps",
                                        "Update VPN saved password",
                                        "Re-sign-in to all desktop apps"},
                                "Recover stuck account", new String[]{
                                        "Use self-service reset",
                                        "Confirm via 2FA",
                                        "Contact IT if account is locked again"}),
                        iss("mismatch", "Username or password doesn't match", "Login rejected",
                                "Slow down", new String[]{
                                        "Verify caps lock and keyboard layout",
                                        "Type password into a notepad to confirm",
                                        "Make sure you're using work, not personal email"},
                                "Reset", new String[]{
                                        "Use 'Forgot password' to reset",
                                        "Check 2FA prompt isn't being missed",
                                        "Wait if recently changed (replication delay)"},
                                "Account state", new String[]{
                                        "Confirm account isn't disabled",
                                        "Check from a different device",
                                        "Open IT ticket to inspect login logs"}),
                        iss("session", "Constantly logged out", "Session keeps expiring quickly",
                                "Browser fix", new String[]{
                                        "Allow cookies for the site",
                                        "Clear cache and cookies",
                                        "Disable aggressive privacy extensions"},
                                "Time and trust", new String[]{
                                        "Set system clock to automatic",
                                        "Mark the device as trusted",
                                        "Re-enroll MFA if older than 90 days"},
                                "Policy review", new String[]{
                                        "Check session timeout policy with IT",
                                        "Confirm conditional access rules",
                                        "Switch to desktop app if web is unstable"}),
                        iss("pin", "PIN / Hello not working", "Windows Hello rejects PIN",
                                "Quick retry", new String[]{
                                        "Restart the computer",
                                        "Re-enter the PIN slowly",
                                        "Use password sign-in as fallback"},
                                "Repair PIN", new String[]{
                                        "Use 'I forgot my PIN' to reset",
                                        "Sign in with Microsoft password to verify",
                                        "Set a new PIN"},
                                "Reset Hello", new String[]{
                                        "Remove fingerprint / face data",
                                        "Re-enroll biometrics",
                                        "Contact IT if TPM errors persist"}),
                        iss("cert", "Certificate / smart card error", "Smart card or cert sign-in fails",
                                "Re-insert", new String[]{
                                        "Remove and reinsert the smart card",
                                        "Try a different USB port",
                                        "Reboot the computer"},
                                "Driver and middleware", new String[]{
                                        "Reinstall smart card driver",
                                        "Update smart card middleware",
                                        "Check certificate is not expired"},
                                "Reissue certificate", new String[]{
                                        "Contact IT to reissue the certificate",
                                        "Confirm AD account is enabled",
                                        "Test on another machine"}))));

        // ============================ HARDWARE & PERIPHERALS ============================
        CATEGORIES.add(new Category("hardware", "Hardware & Peripherals",
                "Printers, monitors, keyboards",
                R.drawable.ic_printer, Color.parseColor("#F59E0B"),
                Arrays.asList(
                        iss("printer", "Printer not detected", "Computer cannot see the printer",
                                "Power and cables", new String[]{
                                        "Verify printer is on",
                                        "Check USB or network cable",
                                        "Restart printer and computer"},
                                "Driver fix", new String[]{
                                        "Reinstall latest driver",
                                        "Set as default printer",
                                        "Clear print queue"},
                                "Network printers", new String[]{
                                        "Confirm same subnet",
                                        "Add printer by IP address",
                                        "Check firewall and SNMP settings"}),
                        iss("monitor", "External monitor not detected", "Second screen not recognized",
                                "Quick reseat", new String[]{
                                        "Reseat the cable",
                                        "Switch input source",
                                        "Press detect-displays"},
                                "Drivers and ports", new String[]{
                                        "Update graphics drivers",
                                        "Try a different cable",
                                        "Test on another machine"},
                                "Dock / adapter", new String[]{
                                        "Update dock firmware",
                                        "Bypass the dock",
                                        "Check resolution compatibility"}),
                        iss("input", "Keyboard or mouse not responding", "Input device stops working",
                                "Reconnect", new String[]{
                                        "Unplug and re-plug",
                                        "Replace batteries",
                                        "Try a different USB port"},
                                "Bluetooth pairing", new String[]{
                                        "Toggle Bluetooth off/on",
                                        "Forget and re-pair",
                                        "Avoid 2.4 GHz interference"},
                                "Driver reset", new String[]{
                                        "Uninstall device and reboot",
                                        "Install latest firmware",
                                        "Test on another machine"}),
                        iss("audio", "No audio or mic not working", "Sound or microphone failing",
                                "Output / input check", new String[]{
                                        "Confirm correct output device",
                                        "Unmute and raise volume",
                                        "Try wired headphones to isolate"},
                                "Drivers and permissions", new String[]{
                                        "Update audio driver",
                                        "Allow mic permission for the app",
                                        "Run audio troubleshooter"},
                                "Reset audio service", new String[]{
                                        "Restart Windows Audio service",
                                        "Reinstall audio driver",
                                        "Test on another user account"}),
                        iss("webcam", "Webcam not detected", "Camera unavailable in calls",
                                "Quick fix", new String[]{
                                        "Close other apps using the camera",
                                        "Toggle the privacy switch / shutter",
                                        "Restart the computer"},
                                "Permissions", new String[]{
                                        "Allow camera in OS privacy settings",
                                        "Allow camera permission for the app",
                                        "Update camera driver"},
                                "Hardware test", new String[]{
                                        "Test with the system camera app",
                                        "Try an external USB webcam",
                                        "Open IT ticket for repair"}),
                        iss("usb", "USB device not recognized", "USB device fails to mount",
                                "Reconnect", new String[]{
                                        "Try a different USB port",
                                        "Avoid USB hubs for the test",
                                        "Restart the computer"},
                                "Power and drivers", new String[]{
                                        "Disable USB selective suspend",
                                        "Update or reinstall USB drivers",
                                        "Check Device Manager for errors"},
                                "Hardware fault", new String[]{
                                        "Test the device on another machine",
                                        "Try another known-good USB cable",
                                        "Replace device if confirmed faulty"}),
                        iss("battery_hw", "Laptop won't charge", "Battery does not charge",
                                "Cable and outlet", new String[]{
                                        "Try a different outlet",
                                        "Check charger LED indicator",
                                        "Inspect cable for damage"},
                                "Reset and update", new String[]{
                                        "Reseat battery if removable",
                                        "Update battery / chipset drivers",
                                        "Run battery health report"},
                                "Service options", new String[]{
                                        "Reset BIOS / SMC",
                                        "Test with another known-good charger",
                                        "Open IT ticket for battery replacement"}),
                        iss("overheat", "Device overheating", "Laptop too hot or fan loud",
                                "Airflow", new String[]{
                                        "Use on a hard, flat surface",
                                        "Don't block intake vents",
                                        "Take a short cooldown break"},
                                "Cleanup", new String[]{
                                        "Close CPU-heavy apps",
                                        "Update graphics drivers",
                                        "Run vendor diagnostics"},
                                "Maintenance", new String[]{
                                        "Have vents cleaned of dust",
                                        "Replace thermal paste (IT)",
                                        "Replace failing fan if needed"}),
                        iss("dock", "Docking station issues", "Dock peripherals don't work",
                                "Reseat", new String[]{
                                        "Unplug dock from laptop, replug firmly",
                                        "Power-cycle the dock",
                                        "Try the laptop's other USB-C / TB port"},
                                "Firmware and drivers", new String[]{
                                        "Update dock firmware",
                                        "Update USB-C / Thunderbolt drivers",
                                        "Authorize Thunderbolt device if prompted"},
                                "Isolate", new String[]{
                                        "Test peripherals directly on laptop",
                                        "Try dock with another laptop",
                                        "Replace dock if confirmed faulty"}),
                        iss("bluetooth", "Bluetooth pairing fails", "Cannot pair a Bluetooth device",
                                "Re-pair", new String[]{
                                        "Put device in pairing mode",
                                        "Forget and re-add the device",
                                        "Move within 1 m of the computer"},
                                "Stack reset", new String[]{
                                        "Toggle Bluetooth off and on",
                                        "Restart the Bluetooth service",
                                        "Update Bluetooth drivers"},
                                "Interference", new String[]{
                                        "Disconnect other paired devices",
                                        "Move away from USB 3 hubs",
                                        "Replace Bluetooth dongle if external"}))));

        // ============================ SYSTEM & SECURITY ============================
        CATEGORIES.add(new Category("system", "System & Security",
                "Performance, viruses, updates",
                R.drawable.ic_shield, Color.parseColor("#10B981"),
                Arrays.asList(
                        iss("slow_pc", "Slow system", "Computer is sluggish",
                                "Free resources", new String[]{
                                        "Close unused apps",
                                        "Restart your computer",
                                        "Check Task Manager for hogs"},
                                "Cleanup", new String[]{
                                        "Free 15% disk space",
                                        "Disable startup programs",
                                        "Run system updates"},
                                "Deep maintenance", new String[]{
                                        "Run full antivirus scan",
                                        "Run sfc /scannow",
                                        "Consider RAM/SSD upgrade"}),
                        iss("av", "Antivirus warning", "Threat detected",
                                "Quarantine", new String[]{
                                        "Quarantine the threat",
                                        "Disconnect from internet",
                                        "Note file path and threat name"},
                                "Full scan", new String[]{
                                        "Run a full system scan",
                                        "Update definitions",
                                        "Boot Safe Mode and scan"},
                                "Escalate", new String[]{
                                        "Report to IT/security team",
                                        "Change passwords from clean device",
                                        "Reimage if threat persists"}),
                        iss("phish", "Suspicious email", "Possible phishing message",
                                "Do not interact", new String[]{
                                        "Do not click links",
                                        "Hover to verify URLs",
                                        "Verify sender carefully"},
                                "Report", new String[]{
                                        "Use 'Report phishing'",
                                        "Forward to security team",
                                        "Delete the email after reporting"},
                                "If you clicked", new String[]{
                                        "Disconnect from network",
                                        "Change passwords elsewhere",
                                        "Notify IT immediately"}),
                        iss("update", "OS update fails", "Windows / macOS update keeps erroring",
                                "Retry clean", new String[]{
                                        "Reboot and retry the update",
                                        "Free up disk space",
                                        "Plug in to power"},
                                "Repair", new String[]{
                                        "Run Windows Update troubleshooter",
                                        "Reset the update components",
                                        "Pause and resume updates"},
                                "Manual route", new String[]{
                                        "Download installer from vendor",
                                        "Run setup as administrator",
                                        "Capture error code for IT"}),
                        iss("bsod", "Blue screen / kernel panic", "System crashes with stop error",
                                "Note the code", new String[]{
                                        "Photograph the stop code",
                                        "Note last installed software",
                                        "Reboot in Safe Mode"},
                                "Recent changes", new String[]{
                                        "Roll back the last driver",
                                        "Uninstall the last app installed",
                                        "Run system file checker"},
                                "Hardware checks", new String[]{
                                        "Run memory diagnostic",
                                        "Run disk health check",
                                        "Open IT ticket with crash dump"}),
                        iss("disk", "Disk full warning", "Out of storage space",
                                "Quick wins", new String[]{
                                        "Empty the recycle bin / trash",
                                        "Clear browser cache",
                                        "Delete old downloads"},
                                "Cleanup tools", new String[]{
                                        "Run Storage Sense / Disk Cleanup",
                                        "Uninstall unused apps",
                                        "Move large files to cloud / external drive"},
                                "Plan upgrade", new String[]{
                                        "Identify largest folders with WizTree / DaisyDisk",
                                        "Archive old projects",
                                        "Request larger drive from IT"}),
                        iss("cert_warn", "Certificate warning in browser", "Site shows 'not secure'",
                                "Sanity check", new String[]{
                                        "Check the URL is correct",
                                        "Set system clock to automatic",
                                        "Try another browser"},
                                "Cert chain", new String[]{
                                        "Reinstall company root certificate",
                                        "Update browser to latest",
                                        "Clear SSL state"},
                                "When unsafe", new String[]{
                                        "Don't bypass on banking / login pages",
                                        "Report to security team",
                                        "Use approved alternative URL"}),
                        iss("ransomware", "Ransomware suspected", "Files renamed or ransom note shown",
                                "Stop the spread", new String[]{
                                        "Disconnect from network immediately",
                                        "Do not pay or interact",
                                        "Power off if instructed"},
                                "Notify", new String[]{
                                        "Call IT / security right away",
                                        "Preserve the device for analysis",
                                        "Note when symptoms started"},
                                "Recovery", new String[]{
                                        "IT will isolate and reimage",
                                        "Restore data from clean backup",
                                        "Reset all credentials from a clean device"}),
                        iss("encrypt", "BitLocker / FileVault issue", "Asked for recovery key",
                                "Find the key", new String[]{
                                        "Sign in to your work account portal",
                                        "Check key escrowed with IT",
                                        "Look in your account's BitLocker keys page"},
                                "Enter and unlock", new String[]{
                                        "Type the 48-digit key carefully",
                                        "Use on-screen keyboard if needed",
                                        "Pause BitLocker before BIOS updates"},
                                "If lost", new String[]{
                                        "Open IT ticket urgently",
                                        "Be prepared to reimage if no key",
                                        "Re-enable encryption afterwards"}),
                        iss("backup", "Backup not running", "OneDrive / backup not syncing",
                                "Check status", new String[]{
                                        "Open the backup app and view status",
                                        "Sign in if signed out",
                                        "Check disk has free space"},
                                "Restart sync", new String[]{
                                        "Pause and resume sync",
                                        "Quit and relaunch the backup client",
                                        "Reset the sync client"},
                                "Policy / quota", new String[]{
                                        "Confirm not over quota",
                                        "Check files aren't blocked by policy",
                                        "Open IT ticket if errors persist"}))));

        // ============================ OTHER COMMON ISSUES ============================
        CATEGORIES.add(new Category("other", "Other Common Issues",
                "Apps, files and miscellaneous",
                R.drawable.ic_help, Color.parseColor("#EC4899"),
                Arrays.asList(
                        iss("install", "Software install fails", "Installer crashes or errors",
                                "Retry clean", new String[]{
                                        "Re-download the installer",
                                        "Run as administrator",
                                        "Disable antivirus temporarily"},
                                "Free space", new String[]{
                                        "Check disk space and rights",
                                        "Use Compatibility Mode",
                                        "Clear temp folder"},
                                "Logs", new String[]{
                                        "Capture installer logs",
                                        "Use vendor uninstaller",
                                        "Try clean user account"}),
                        iss("file", "File won't open", "File fails to launch",
                                "Default app", new String[]{
                                        "Open with the right app",
                                        "Check format support",
                                        "Re-download in case corrupt"},
                                "Repair", new String[]{
                                        "Open from inside the app",
                                        "Use Office or PDF repair tool",
                                        "Recover previous version"},
                                "Convert", new String[]{
                                        "Convert to another format",
                                        "Open on another machine",
                                        "Restore from backup"}),
                        iss("crash", "Application keeps crashing", "App closes unexpectedly",
                                "Restart", new String[]{
                                        "Force quit and reopen",
                                        "Restart your device",
                                        "Check for app updates"},
                                "Clean state", new String[]{
                                        "Sign out and back in",
                                        "Clear app cache",
                                        "Disable plugins/extensions"},
                                "Reinstall", new String[]{
                                        "Uninstall completely",
                                        "Reinstall latest version",
                                        "Capture crash logs for vendor"}),
                        iss("email_send", "Email won't send", "Outgoing message stuck in outbox",
                                "Quick checks", new String[]{
                                        "Verify recipient address",
                                        "Check internet connectivity",
                                        "Reduce attachment size"},
                                "Account state", new String[]{
                                        "Resend after 5 minutes",
                                        "Check sent folder for duplicates",
                                        "Verify mailbox isn't full"},
                                "Server-side", new String[]{
                                        "Re-enter mail account password",
                                        "Check server status page",
                                        "Open IT ticket with the bounce message"}),
                        iss("cal_sync", "Calendar not syncing", "New events don't appear",
                                "Refresh", new String[]{
                                        "Pull-to-refresh in the app",
                                        "Toggle calendar sync off and on",
                                        "Restart the calendar app"},
                                "Account fix", new String[]{
                                        "Sign out and back in",
                                        "Check correct calendar is selected",
                                        "Confirm time zone is right"},
                                "Re-add account", new String[]{
                                        "Remove and re-add the account",
                                        "Update the calendar app",
                                        "Open IT ticket if mailbox migration recent"}),
                        iss("office", "Office activation failed", "Microsoft 365 won't activate",
                                "Sign in fresh", new String[]{
                                        "Sign out of Office",
                                        "Sign in with work account",
                                        "Restart any Office app"},
                                "Repair", new String[]{
                                        "Run Quick Repair from Apps & Features",
                                        "If still failing, run Online Repair",
                                        "Check internet connectivity"},
                                "License check", new String[]{
                                        "Confirm license is assigned in admin portal",
                                        "Remove old licenses with sign-in tool",
                                        "Reinstall Office latest version"}),
                        iss("cloud", "Cloud sync error", "OneDrive / Drive won't sync",
                                "Account and space", new String[]{
                                        "Sign out and sign back in",
                                        "Free up local disk space",
                                        "Check if you're over storage quota"},
                                "Restart sync", new String[]{
                                        "Pause and resume syncing",
                                        "Reset the sync client",
                                        "Update the client to latest version"},
                                "File-specific", new String[]{
                                        "Check for invalid characters in file names",
                                        "Shorten path length",
                                        "Move file out and back into the folder"}),
                        iss("browser_slow", "Browser is sluggish", "Pages load slowly or hang",
                                "Trim it down", new String[]{
                                        "Close unused tabs",
                                        "Disable heavy extensions",
                                        "Clear cache and cookies"},
                                "Reset state", new String[]{
                                        "Restart the browser",
                                        "Update to latest version",
                                        "Try a guest profile"},
                                "Reinstall", new String[]{
                                        "Reset browser settings",
                                        "Reinstall the browser",
                                        "Test with another browser to compare"}),
                        iss("screen_share", "Screen sharing not working", "Can't share screen in call",
                                "Permissions", new String[]{
                                        "Allow screen recording in OS privacy settings",
                                        "Restart the meeting app",
                                        "Sign out and back in"},
                                "App update", new String[]{
                                        "Update Teams / Zoom / Meet to latest",
                                        "Try sharing a single window vs full screen",
                                        "Disable hardware acceleration"},
                                "Driver / GPU", new String[]{
                                        "Update graphics driver",
                                        "Reboot the computer",
                                        "Test on the web client to isolate"}),
                        iss("mobile_sync", "Phone won't sync to PC", "Phone files / photos not transferring",
                                "Cable and mode", new String[]{
                                        "Try a different USB cable",
                                        "Set phone to 'File transfer' mode",
                                        "Unlock the phone screen"},
                                "Drivers and trust", new String[]{
                                        "Tap 'Trust this computer' on phone",
                                        "Update phone manufacturer drivers",
                                        "Try a different USB port"},
                                "Alternate transfer", new String[]{
                                        "Use cloud (OneDrive / Drive / iCloud)",
                                        "Use vendor app (Phone Link / iTunes)",
                                        "Open IT ticket if device unrecognized"}))));

        // ============================ MOBILE DEVICES ============================
        CATEGORIES.add(new Category("mobile", "Mobile Devices",
                "Phones, tablets, MDM and mobile apps",
                R.drawable.ic_phone, Color.parseColor("#14B8A6"),
                Arrays.asList(
                        iss("m_wifi", "Phone won't join corp WiFi", "Work WiFi rejects the phone",
                                "Quick checks", new String[]{
                                        "Toggle WiFi off and back on",
                                        "Forget the network and rejoin",
                                        "Move closer to the AP"},
                                "Credentials", new String[]{
                                        "Re-enter work username and password",
                                        "Confirm latest password is in use",
                                        "Check certificate is installed"},
                                "Profile reset", new String[]{
                                        "Remove company WiFi profile",
                                        "Re-enroll via company portal",
                                        "Open IT ticket if cert is expired"}),
                        iss("m_mdm", "MDM enrollment failing", "Device won't enroll in management",
                                "Network and time", new String[]{
                                        "Connect to a stable network",
                                        "Set time and date to automatic",
                                        "Restart the device"},
                                "Re-attempt", new String[]{
                                        "Sign out of personal Apple/Google ID first",
                                        "Reinstall the company portal app",
                                        "Try enrollment URL again"},
                                "Reset path", new String[]{
                                        "Factory reset (after backup)",
                                        "Use IT-provided enrollment token",
                                        "Open IT ticket if it still fails"}),
                        iss("m_lost", "Lost or stolen phone", "Phone is missing",
                                "Locate", new String[]{
                                        "Use Find My iPhone / Find My Device",
                                        "Mark as lost / play sound",
                                        "Check 'last seen' location"},
                                "Lock and notify", new String[]{
                                        "Remote lock the device",
                                        "Notify IT immediately",
                                        "Change passwords from another device"},
                                "Wipe", new String[]{
                                        "Remote wipe if not recoverable",
                                        "File a police report if stolen",
                                        "Get replacement enrolled with IT"}),
                        iss("m_mail", "Mobile email not syncing", "New mail doesn't arrive on phone",
                                "Refresh", new String[]{
                                        "Pull-to-refresh the inbox",
                                        "Toggle airplane mode briefly",
                                        "Check connectivity"},
                                "Account", new String[]{
                                        "Sign out and sign back in",
                                        "Re-enter password if recently changed",
                                        "Check sync settings for mail"},
                                "Reinstall", new String[]{
                                        "Remove and re-add the account",
                                        "Update the mail app",
                                        "Open IT ticket if mailbox migrated"}),
                        iss("m_apps", "Company app store won't load", "Cannot install required apps",
                                "Sign in", new String[]{
                                        "Sign out and sign back in to portal",
                                        "Confirm device is enrolled",
                                        "Update the company portal app"},
                                "Cache fix", new String[]{
                                        "Clear app cache and data",
                                        "Restart the device",
                                        "Free up storage space"},
                                "Re-sync", new String[]{
                                        "Trigger device sync from portal",
                                        "Reinstall the company portal app",
                                        "Open IT ticket with screenshot"}),
                        iss("m_hot", "Phone overheating", "Device gets very hot",
                                "Cool it down", new String[]{
                                        "Stop using charging while gaming",
                                        "Close intensive apps",
                                        "Remove the case temporarily"},
                                "Update and clean", new String[]{
                                        "Install the latest OS update",
                                        "Uninstall recently added apps",
                                        "Disable background app refresh"},
                                "Check hardware", new String[]{
                                        "Check battery health stats",
                                        "Replace charger / cable if old",
                                        "Open IT ticket for service"}),
                        iss("m_batt", "Phone battery drains fast", "Battery dies through the day",
                                "Tweak settings", new String[]{
                                        "Lower screen brightness",
                                        "Enable battery saver",
                                        "Turn off always-on display"},
                                "Find culprits", new String[]{
                                        "Check battery usage by app",
                                        "Disable background refresh",
                                        "Disable unused location services"},
                                "Battery health", new String[]{
                                        "Check battery health percentage",
                                        "Calibrate battery (full charge cycle)",
                                        "Open IT ticket for replacement"}),
                        iss("m_tether", "Hotspot / tethering broken", "Other devices can't share connection",
                                "Re-enable", new String[]{
                                        "Turn hotspot off and on",
                                        "Reset hotspot password",
                                        "Reboot the phone"},
                                "Carrier and APN", new String[]{
                                        "Confirm carrier allows tethering",
                                        "Reset APN to default",
                                        "Switch between 2.4 GHz and 5 GHz hotspot"},
                                "Plan check", new String[]{
                                        "Check data plan tethering quota",
                                        "Update carrier settings",
                                        "Contact carrier or IT"}),
                        iss("m_screen", "Touchscreen unresponsive", "Screen ignores taps",
                                "Quick fixes", new String[]{
                                        "Wipe screen with dry cloth",
                                        "Remove screen protector if bubbling",
                                        "Force restart the phone"},
                                "Software", new String[]{
                                        "Update the OS",
                                        "Boot in Safe Mode (Android)",
                                        "Uninstall recent apps"},
                                "Hardware", new String[]{
                                        "Check for screen damage",
                                        "Test in cool environment (overheated screens lag)",
                                        "Open IT ticket for repair"}),
                        iss("m_passcode", "Forgot phone passcode", "Locked out of the phone",
                                "Try recovery", new String[]{
                                        "Use fingerprint / face if enabled",
                                        "Wait the lockout timer",
                                        "Try connected smartwatch unlock"},
                                "Use account", new String[]{
                                        "Find My to remote unlock (limited)",
                                        "Sign in with Google / Apple ID",
                                        "Use IT-provided unlock from MDM"},
                                "Reset device", new String[]{
                                        "Backup via cloud if possible",
                                        "Factory reset via recovery",
                                        "Re-enroll with IT after reset"}))));

        // ============================ EMAIL & PRODUCTIVITY ============================
        CATEGORIES.add(new Category("email", "Email & Productivity",
                "Outlook, calendar and Office apps",
                R.drawable.ic_mail, Color.parseColor("#8B5CF6"),
                Arrays.asList(
                        iss("e_loading", "Outlook stuck loading profile", "Outlook hangs at startup",
                                "Restart", new String[]{
                                        "Close Outlook from Task Manager",
                                        "Reopen Outlook",
                                        "Start in Safe Mode (outlook.exe /safe)"},
                                "Profile repair", new String[]{
                                        "Disable startup add-ins",
                                        "Run Outlook in /resetnavpane",
                                        "Repair the data file via Mail control panel"},
                                "Recreate profile", new String[]{
                                        "Create a new Outlook profile",
                                        "Set new profile as default",
                                        "Open IT ticket if Exchange issue"}),
                        iss("e_external", "Cannot send to external recipients", "External mail bounces",
                                "Check the address", new String[]{
                                        "Verify spelling of recipient",
                                        "Check for typos in the domain",
                                        "Read the bounce message"},
                                "Policy", new String[]{
                                        "Confirm external mail isn't blocked",
                                        "Check attachment size limits",
                                        "Try without attachments"},
                                "Open ticket", new String[]{
                                        "Capture full bounce headers",
                                        "Open IT ticket with the bounce",
                                        "Use approved alternative if blocked"}),
                        iss("e_signature", "Signature missing", "Email signature doesn't appear",
                                "Re-set it", new String[]{
                                        "Open Outlook signatures dialog",
                                        "Re-create signature for new mail and replies",
                                        "Set as default for the account"},
                                "Sync issue", new String[]{
                                        "Sign out and back in",
                                        "Restart Outlook",
                                        "Try OWA / web Outlook to compare"},
                                "Central template", new String[]{
                                        "Request the corporate signature template",
                                        "Apply via the company tool if available",
                                        "Open IT ticket for global rollout"}),
                        iss("e_shared", "Shared mailbox not visible", "Team mailbox is missing",
                                "Re-add", new String[]{
                                        "Restart Outlook",
                                        "Re-add shared mailbox via account settings",
                                        "Wait 15 minutes for sync"},
                                "Permissions", new String[]{
                                        "Confirm you have access in admin portal",
                                        "Have owner re-grant Full Access",
                                        "Sign out and back in"},
                                "Cache rebuild", new String[]{
                                        "Disable cached Exchange mode",
                                        "Recreate Outlook profile",
                                        "Open IT ticket if still missing"}),
                        iss("e_invites", "Calendar invites not arriving", "Invites never reach inbox",
                                "Check folders", new String[]{
                                        "Search Junk and Other folders",
                                        "Check inbox rules",
                                        "Have sender resend"},
                                "Calendar processing", new String[]{
                                        "Re-enable auto-process invites",
                                        "Repair Outlook data file",
                                        "Try OWA to confirm"},
                                "Mail flow", new String[]{
                                        "Check mailbox isn't full",
                                        "Confirm not blocked by transport rule",
                                        "Open IT ticket"}),
                        iss("e_ooo", "Out-of-office not working", "Auto-reply not sending",
                                "Re-enable", new String[]{
                                        "Turn off and on automatic replies",
                                        "Set explicit start and end times",
                                        "Enable for both internal and external"},
                                "Server vs client", new String[]{
                                        "Set OOO via OWA / web Outlook",
                                        "Restart Outlook desktop",
                                        "Wait a few minutes for sync"},
                                "Rules and policy", new String[]{
                                        "Disable conflicting inbox rules",
                                        "Check transport rules with IT",
                                        "Open ticket if external replies still blocked"}),
                        iss("e_spam", "Emails going to spam", "Recipients say messages land in junk",
                                "Sender hygiene", new String[]{
                                        "Avoid spammy words and ALL CAPS",
                                        "Send from your real account, not aliases",
                                        "Use professional formatting"},
                                "Domain reputation", new String[]{
                                        "Ask IT to check SPF / DKIM / DMARC",
                                        "Avoid sending bulk from your account",
                                        "Warm up new domains"},
                                "Recipient side", new String[]{
                                        "Ask recipient to mark 'Not junk'",
                                        "Ask them to add you to safe senders",
                                        "Use approved bulk-send tool for large lists"}),
                        iss("e_meet", "Cannot accept meeting invite", "Accept button does nothing",
                                "Restart", new String[]{
                                        "Restart Outlook",
                                        "Try accepting via OWA",
                                        "Try from mobile mail app"},
                                "Calendar repair", new String[]{
                                        "Repair Outlook data file",
                                        "Check for delegate conflicts",
                                        "Disable add-ins"},
                                "Re-invite", new String[]{
                                        "Ask organizer to resend",
                                        "Decline and ask for fresh invite",
                                        "Open IT ticket if persistent"}),
                        iss("e_search", "Outlook search broken", "Search returns no results",
                                "Rebuild index", new String[]{
                                        "Wait for indexing to finish",
                                        "Check indexing status in Outlook",
                                        "Restart the computer"},
                                "Repair", new String[]{
                                        "Rebuild search index in Indexing Options",
                                        "Repair Office install",
                                        "Switch to server-side search"},
                                "Profile rebuild", new String[]{
                                        "Recreate Outlook profile",
                                        "Use OWA in the meantime",
                                        "Open IT ticket"}),
                        iss("e_dl", "Distribution list issue", "Members missing or mail not delivered",
                                "Verify membership", new String[]{
                                        "Open the DL in address book",
                                        "Check member list",
                                        "Have owner add missing members"},
                                "Permissions", new String[]{
                                        "Confirm DL allows external senders if needed",
                                        "Check moderator approval setting",
                                        "Verify DL is mail-enabled"},
                                "Mail flow", new String[]{
                                        "Check transport rules blocking it",
                                        "Test from another sender",
                                        "Open IT ticket with NDR text"}))));

        // ============================ COLLABORATION & CLOUD ============================
        CATEGORIES.add(new Category("cloud_apps", "Collaboration & Cloud",
                "Teams, SharePoint, OneDrive, Slack, Zoom",
                R.drawable.ic_cloud, Color.parseColor("#F97316"),
                Arrays.asList(
                        iss("c_teamschat", "Teams chat history missing", "Old messages aren't loading",
                                "Re-sync", new String[]{
                                        "Sign out and back in to Teams",
                                        "Restart Teams",
                                        "Update to latest version"},
                                "Cache clear", new String[]{
                                        "Clear Teams cache folder",
                                        "Sign in fresh",
                                        "Try Teams web client to compare"},
                                "Account check", new String[]{
                                        "Confirm not on a different tenant",
                                        "Check retention policy with IT",
                                        "Open IT ticket if still missing"}),
                        iss("c_sp", "SharePoint site won't open", "Permission denied or 404",
                                "Sanity check", new String[]{
                                        "Confirm correct URL",
                                        "Try in private window",
                                        "Sign out and back in"},
                                "Permissions", new String[]{
                                        "Ask site owner to grant access",
                                        "Check group membership",
                                        "Wait 15 minutes for permission sync"},
                                "Browser fix", new String[]{
                                        "Clear cookies for the site",
                                        "Try a different browser",
                                        "Reset trusted sites in IE / Edge"}),
                        iss("c_lock", "File locked by another user", "Cannot edit shared document",
                                "Find the lock", new String[]{
                                        "Check who has it open",
                                        "Ask them to close the file",
                                        "Wait a few minutes after they close"},
                                "Recover edit rights", new String[]{
                                        "Open in browser instead of desktop",
                                        "Use 'Check in' if checked out",
                                        "Save your copy locally"},
                                "Force unlock", new String[]{
                                        "Owner can release the lock",
                                        "Restore previous version if needed",
                                        "Open IT ticket if lock persists"}),
                        iss("c_edit", "Cannot edit shared doc", "Document opens read-only",
                                "Permission check", new String[]{
                                        "Confirm you have edit rights",
                                        "Ask owner to grant edit access",
                                        "Reload the document"},
                                "App or browser", new String[]{
                                        "Open in desktop app",
                                        "Try a different browser",
                                        "Disable extensions that intercept saves"},
                                "Check out", new String[]{
                                        "Check the file out before editing",
                                        "Save and check it back in",
                                        "Open IT ticket if blocked"}),
                        iss("c_one_sel", "OneDrive selective sync issue", "Some folders not syncing",
                                "Settings", new String[]{
                                        "Open OneDrive settings → Account",
                                        "Choose folders to sync",
                                        "Re-tick missing folders"},
                                "Reset sync", new String[]{
                                        "Pause and resume sync",
                                        "Restart OneDrive",
                                        "Reset OneDrive client"},
                                "Reauth", new String[]{
                                        "Unlink and relink the account",
                                        "Re-select sync folders",
                                        "Open IT ticket if quota issue"}),
                        iss("c_audio", "Teams call has no audio", "No sound during calls",
                                "Device pick", new String[]{
                                        "Pick correct mic and speaker in call",
                                        "Increase volume",
                                        "Try wired headphones"},
                                "Permissions", new String[]{
                                        "Allow Teams microphone in OS settings",
                                        "Restart Teams",
                                        "Update audio drivers"},
                                "Test path", new String[]{
                                        "Run Teams 'Make a test call'",
                                        "Try Teams web client",
                                        "Open IT ticket if persistent"}),
                        iss("c_slack", "Slack login expired", "Repeatedly asked to sign in",
                                "Re-sign", new String[]{
                                        "Sign in via the workspace URL",
                                        "Approve any MFA prompts",
                                        "Trust the device if asked"},
                                "App refresh", new String[]{
                                        "Quit and relaunch Slack",
                                        "Update Slack app",
                                        "Clear Slack cache"},
                                "SSO and policy", new String[]{
                                        "Test SSO via web",
                                        "Confirm session length with IT",
                                        "Open IT ticket if SSO loop"}),
                        iss("c_zoom_rec", "Zoom recording missing", "Cannot find a recorded meeting",
                                "Local recordings", new String[]{
                                        "Open Zoom → Recorded → Local",
                                        "Browse to documents → Zoom folder",
                                        "Check that recording finished converting"},
                                "Cloud recordings", new String[]{
                                        "Sign in to zoom.us → Recordings",
                                        "Wait up to 1 hour for processing",
                                        "Check expiry / retention settings"},
                                "Recovery", new String[]{
                                        "Ask co-host who may have it",
                                        "Check trash on zoom.us",
                                        "Open IT ticket / Zoom support"}),
                        iss("c_link", "Shared link not working", "Recipient gets access denied",
                                "Re-share", new String[]{
                                        "Generate a new share link",
                                        "Ensure right scope (anyone / org / specific people)",
                                        "Set new expiry date"},
                                "Identity", new String[]{
                                        "Have recipient sign in with the right account",
                                        "Confirm they're in your org if scoped",
                                        "Send the link directly via chat"},
                                "Policy", new String[]{
                                        "Check sharing policy with IT",
                                        "Use approved external sharing tool",
                                        "Open IT ticket if blocked"}),
                        iss("c_perm", "Permissions denied on cloud file", "Cloud file is read-only",
                                "Owner action", new String[]{
                                        "Ask owner to grant edit",
                                        "Confirm correct group",
                                        "Reload file after permission change"},
                                "Account match", new String[]{
                                        "Sign in with the right account",
                                        "Check tenant guest invite status",
                                        "Accept the original sharing invite"},
                                "Workaround", new String[]{
                                        "Save a copy and edit",
                                        "Re-upload and re-share",
                                        "Open IT ticket if recurring"}))));

        // ============================ FAQ ============================
        FAQS.add(new Faq("How do I reset my work password?",
                "Use the 'Forgot password' link, verify your identity, and set a strong new password. Contact IT if your account is locked."));
        FAQS.add(new Faq("How do I connect to the company VPN?",
                "Install the IT-provided VPN client, sign in with your work credentials, and approve MFA if prompted."));
        FAQS.add(new Faq("How do I report a phishing email?",
                "Do not click links. Use 'Report phishing' in your email client or forward the message to your security team."));
        FAQS.add(new Faq("Why is my computer running slow?",
                "Too many open apps, low disk space, pending updates, or background scans. Restart, free space, disable startup apps."));
        FAQS.add(new Faq("How can I extend my laptop battery life?",
                "Lower brightness, enable battery saver, close unused apps, and unplug peripherals."));
        FAQS.add(new Faq("What should I do if I lose my laptop?",
                "Tell IT immediately so they can lock or wipe the device. Change passwords from another trusted device."));
        FAQS.add(new Faq("How do I install software on my work computer?",
                "Use the company software portal or request approval from IT. Avoid untrusted sources."));
        FAQS.add(new Faq("How do I share large files securely?",
                "Use approved cloud storage. Set expiry on share links and avoid emailing sensitive attachments."));
        FAQS.add(new Faq("How do I enable two-factor authentication?",
                "Open security settings in your work account, choose Authenticator app, and scan the QR code with Microsoft / Google Authenticator. Save the recovery codes."));
        FAQS.add(new Faq("How do I clear my browser cache?",
                "Press Ctrl+Shift+Delete (Cmd+Shift+Delete on Mac), pick 'Cached images and files', then click Clear."));
        FAQS.add(new Faq("How do I take a screenshot?",
                "Windows: Win+Shift+S to snip a region. macOS: Cmd+Shift+4 to capture a region, Cmd+Shift+3 for the full screen."));
        FAQS.add(new Faq("Why is my microphone not working in meetings?",
                "Check that the right mic is selected in the meeting app, that the OS has granted mic permission, and that no other app is using it."));
        FAQS.add(new Faq("How do I free up disk space?",
                "Empty trash, clear browser cache, delete old downloads, uninstall unused apps, and move large files to cloud storage."));
        FAQS.add(new Faq("How do I rotate my external monitor?",
                "Open Display settings, pick the monitor, and change Orientation to Portrait or Landscape."));
        FAQS.add(new Faq("How do I set up a new printer at the office?",
                "Use the company print portal or Printers settings → Add printer. If networked, add by IP address. Contact IT for the printer driver."));
        FAQS.add(new Faq("Why does my computer ask for BitLocker recovery key?",
                "Hardware or boot changes triggered it. Sign in to your work account portal to retrieve your 48-digit recovery key, or contact IT."));
        FAQS.add(new Faq("How do I securely dispose of an old work device?",
                "Hand it back to IT — never sell or donate it. IT will wipe and remove company data per policy."));

        // ============================ SHORTCUTS ============================
        SHORTCUTS.add(new Shortcut("General", Arrays.asList(
                new String[]{"Ctrl + C", "Copy"},
                new String[]{"Ctrl + V", "Paste"},
                new String[]{"Ctrl + X", "Cut"},
                new String[]{"Ctrl + Z", "Undo"},
                new String[]{"Ctrl + Y", "Redo"},
                new String[]{"Ctrl + A", "Select all"},
                new String[]{"Ctrl + S", "Save"},
                new String[]{"Ctrl + P", "Print"})));
        SHORTCUTS.add(new Shortcut("Windows", Arrays.asList(
                new String[]{"Win + L", "Lock screen"},
                new String[]{"Win + D", "Show desktop"},
                new String[]{"Win + E", "Open File Explorer"},
                new String[]{"Win + I", "Open Settings"},
                new String[]{"Alt + Tab", "Switch apps"},
                new String[]{"Win + Shift + S", "Screenshot snip"},
                new String[]{"Ctrl + Shift + Esc", "Open Task Manager"})));
        SHORTCUTS.add(new Shortcut("macOS", Arrays.asList(
                new String[]{"Cmd + Space", "Spotlight search"},
                new String[]{"Cmd + Tab", "Switch apps"},
                new String[]{"Cmd + Q", "Quit app"},
                new String[]{"Cmd + W", "Close window"},
                new String[]{"Cmd + Shift + 4", "Screenshot selection"},
                new String[]{"Cmd + Option + Esc", "Force quit"})));
        SHORTCUTS.add(new Shortcut("Browser", Arrays.asList(
                new String[]{"Ctrl + T", "New tab"},
                new String[]{"Ctrl + W", "Close tab"},
                new String[]{"Ctrl + Shift + T", "Reopen closed tab"},
                new String[]{"Ctrl + L", "Focus address bar"},
                new String[]{"Ctrl + R", "Reload page"},
                new String[]{"F11", "Full screen"})));
    }

    public static Category findCategory(String id) {
        for (Category c : CATEGORIES) if (c.id.equals(id)) return c;
        return null;
    }

    public static Issue findIssue(String catId, String issueId) {
        Category c = findCategory(catId);
        if (c == null) return null;
        for (Issue i : c.issues) if (i.id.equals(issueId)) return i;
        return null;
    }
}
