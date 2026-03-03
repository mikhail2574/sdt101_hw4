package com.example.sdt101_hw4.bonus;

import com.example.sdt101_hw4.package_2.BaseMessage;
import com.example.sdt101_hw4.package_2.FileMessage;
import com.example.sdt101_hw4.package_2.ImageMessage;

import java.util.ArrayList;

public class Chat {
    private final String chatName;
    private final ArrayList<User> users = new ArrayList<>();
    private final ArrayList<BaseMessage> messages = new ArrayList<>();

    public Chat(String chatName) {
        this.chatName = chatName;
    }

    public String getChatName() {
        return chatName;
    }

    public ArrayList<User> getUsers() {
        return users;
    }

    public ArrayList<BaseMessage> getMessages() {
        return messages;
    }

    public void addUser(User user) {
        users.add(user);
    }

    public void addMessage(BaseMessage message) {
        messages.add(message);
    }

    public ArrayList<FileMessage> getAllFileMessages() {
        ArrayList<FileMessage> out = new ArrayList<>();
        for (BaseMessage m : messages) {
            if (m instanceof FileMessage fm) out.add(fm);
        }
        return out;
    }

    public ArrayList<ImageMessage> getAllImageMessages() {
        ArrayList<ImageMessage> out = new ArrayList<>();
        for (BaseMessage m : messages) {
            if (m instanceof ImageMessage im) out.add(im);
        }
        return out;
    }
}