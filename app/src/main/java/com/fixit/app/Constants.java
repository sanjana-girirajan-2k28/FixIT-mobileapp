package com.fixit.app;

import java.util.Arrays;
import java.util.List;

public class Constants {
    /**
     * Emails listed here get access to the Admin Console (view & manage all tickets).
     * Add or remove emails to control admin access. Emails are matched case-insensitively.
     */
    public static final List<String> ADMIN_EMAILS = Arrays.asList(
            "admin@fixit.com",
            "it-admin@fixit.com"
    );

    public static boolean isAdmin(String email) {
        if (email == null) return false;
        String e = email.trim().toLowerCase();
        for (String a : ADMIN_EMAILS) if (a.equalsIgnoreCase(e)) return true;
        return false;
    }
}
