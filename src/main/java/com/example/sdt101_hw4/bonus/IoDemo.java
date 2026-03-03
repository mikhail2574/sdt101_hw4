package com.example.sdt101_hw4.bonus;

import com.example.sdt101_hw4.package_2.*;

import java.nio.file.Path;
import java.util.ArrayList;

// test cases to read chats and users from files,
// publish chats, add messages, save updated chat to file, etc.
public class IoDemo {
    public static void main(String[] args) throws Exception {
        Path usersFile = Path.of("data/users.txt");
        Path chatFile = Path.of("data/chat_study_group.txt");

        // 1) Create + save users
        ArrayList<User> users = new ArrayList<>();
        users.add(new User("Alice", "+49 000", "Ms."));
        users.add(new User("Bob", "+49 111", "Mr."));
        UserStore.saveUsers(usersFile, users);

        // 2) Load users back
        ArrayList<User> loadedUsers = UserStore.loadUsers(usersFile);
        System.out.println("Loaded users: " + loadedUsers);

        // 3) Create chat, add users and messages, save chat
        Chat chat = new Chat("Study Group");
        for (User u : loadedUsers) chat.addUser(u);

        chat.addMessage(new TextMessage("Alice", "Initial message"));
        chat.addMessage(new ImageMessage("Bob", "https://example.com/pic.png"));
        chat.addMessage(new FileMessage("Bob", "task.pdf", 12345));
        ChatStore.saveChat(chatFile, chat);

        // 4) Load chat from file
        Chat loadedChat = ChatStore.loadChat(chatFile);
        System.out.println("Loaded chat: " + loadedChat.getChatName());
        System.out.println("Users in chat: " + loadedChat.getUsers().size());
        System.out.println("Messages in chat: " + loadedChat.getMessages().size());

        // 5) Update chat, save again
        loadedChat.addMessage(new LocationMessage("Alice", 51.3397, 12.3731));
        ChatStore.saveChat(chatFile, loadedChat);

        System.out.println("Updated chat saved. Total messages now: " + loadedChat.getMessages().size());
    }
}