package com.example.sdt101_hw4.bonus;

import com.example.sdt101_hw4.package_2.*;

public class BonusDemo {
    public static void main(String[] args) {
        Chat chat = new Chat("Study Group");

        User u1 = new User("Alice", "+49 000", "Ms.");
        User u2 = new User("Bob", "+49 111", "Mr.");
        chat.addUser(u1);
        chat.addUser(u2);

        chat.addMessage(new TextMessage("Alice", "Welcome to the chat"));
        chat.addMessage(new ImageMessage("Bob", "https://example.com/photo.png"));
        chat.addMessage(new FileMessage("Bob", "task.pdf", 12345));

        System.out.println("Chat: " + chat.getChatName());
        System.out.println("Users: " + chat.getUsers());
        System.out.println("All file messages count: " + chat.getAllFileMessages().size());
        System.out.println("All image messages count: " + chat.getAllImageMessages().size());
    }
}