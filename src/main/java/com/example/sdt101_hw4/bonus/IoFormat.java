package com.example.sdt101_hw4.bonus;

public final class IoFormat {
    private IoFormat() {}

    // Minimal escaping for safely storing '|' and '\' in text files.
    public static String esc(String s) {
        return s.replace("\\", "\\\\").replace("|", "\\|");
    }

    public static String unesc(String s) {
        StringBuilder out = new StringBuilder();
        boolean escaping = false;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (escaping) {
                out.append(c);
                escaping = false;
            } else if (c == '\\') {
                escaping = true;
            } else {
                out.append(c);
            }
        }
        return out.toString();
    }

    // Split by '|' but respecting escaping "\|"
    public static String[] splitPipe(String line) {
        java.util.ArrayList<String> parts = new java.util.ArrayList<>();
        StringBuilder cur = new StringBuilder();
        boolean escaping = false;

        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (escaping) {
                cur.append(c);
                escaping = false;
            } else if (c == '\\') {
                escaping = true;
                cur.append(c); // keep backslash for unesc(), easier
            } else if (c == '|') {
                parts.add(cur.toString());
                cur.setLength(0);
            } else {
                cur.append(c);
            }
        }
        parts.add(cur.toString());
        return parts.toArray(new String[0]);
    }
}