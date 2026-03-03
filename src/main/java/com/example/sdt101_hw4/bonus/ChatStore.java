package com.example.sdt101_hw4.bonus;

import com.example.sdt101_hw4.package_2.BaseMessage;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

// save/read Chats from files.
public final class ChatStore {
    private ChatStore() {}

    public static void saveChat(Path file, Chat chat) throws IOException {
        List<String> lines = new ArrayList<>();

        // Header
        lines.add("CHAT|" + IoFormat.esc(chat.getChatName()));

        // Users section
        lines.add("USERS");
        for (User u : chat.getUsers()) {
            // nickname|phone|title
            lines.add(IoFormat.esc(u.getNickname()) + "|" + IoFormat.esc(u.getPhoneNumber()) + "|" + IoFormat.esc(u.getTitle()));
        }

        // Messages section
        lines.add("MESSAGES");
        for (BaseMessage m : chat.getMessages()) {
            lines.add(MessageCodec.encode(m));
        }

        Files.createDirectories(file.toAbsolutePath().getParent() == null ? Path.of(".") : file.toAbsolutePath().getParent());
        Files.write(file, lines, StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
    }

    public static Chat loadChat(Path file) throws IOException {
        if (!Files.exists(file)) return null;

        List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);
        if (lines.isEmpty()) return null;

        // Parse header
        String[] header = IoFormat.splitPipe(lines.get(0));
        if (header.length < 2 || !"CHAT".equals(header[0])) return null;

        Chat chat = new Chat(IoFormat.unesc(header[1]));

        int i = 1;
        // Expect USERS
        while (i < lines.size() && lines.get(i).isBlank()) i++;
        if (i >= lines.size() || !"USERS".equals(lines.get(i))) return chat;
        i++;

        // Read users until MESSAGES
        while (i < lines.size() && !"MESSAGES".equals(lines.get(i))) {
            String line = lines.get(i).trim();
            if (!line.isEmpty()) {
                String[] p = IoFormat.splitPipe(line);
                if (p.length == 3) {
                    chat.addUser(new User(
                            IoFormat.unesc(p[0]),
                            IoFormat.unesc(p[1]),
                            IoFormat.unesc(p[2])
                    ));
                }
            }
            i++;
        }

        if (i >= lines.size()) return chat;
        // Skip "MESSAGES"
        i++;

        while (i < lines.size()) {
            String line = lines.get(i).trim();
            if (!line.isEmpty()) {
                var msg = MessageCodec.decode(line);
                if (msg != null) chat.addMessage(msg);
            }
            i++;
        }

        return chat;
    }
}