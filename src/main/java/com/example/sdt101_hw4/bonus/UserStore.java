package com.example.sdt101_hw4.bonus;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public final class UserStore {
    private UserStore() {}

    public static void saveUsers(Path file, List<User> users) throws IOException {
        List<String> lines = new ArrayList<>();
        // Format: nickname|phone|title
        for (User u : users) {
            String line = IoFormat.esc(u.getNickname()) + "|" + IoFormat.esc(u.getPhoneNumber()) + "|" + IoFormat.esc(u.getTitle());
            lines.add(line);
        }
        Files.createDirectories(file.toAbsolutePath().getParent() == null ? Path.of(".") : file.toAbsolutePath().getParent());
        Files.write(file, lines, StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
    }

    public static ArrayList<User> loadUsers(Path file) throws IOException {
        ArrayList<User> users = new ArrayList<>();
        if (!Files.exists(file)) return users;

        List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);
        for (String line : lines) {
            if (line.isBlank()) continue;
            String[] p = IoFormat.splitPipe(line);
            if (p.length != 3) continue; // minimal robustness
            String nickname = IoFormat.unesc(p[0]);
            String phone = IoFormat.unesc(p[1]);
            String title = IoFormat.unesc(p[2]);
            users.add(new User(nickname, phone, title));
        }
        return users;
    }
}