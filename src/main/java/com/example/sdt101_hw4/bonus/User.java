package com.example.sdt101_hw4.bonus;

public class User {
    private final String nickname;
    private final String phoneNumber;
    private final String title;

    public User(String nickname, String phoneNumber, String title) {
        this.nickname = nickname;
        this.phoneNumber = phoneNumber;
        this.title = title;
    }

    public String getNickname() {
        return nickname;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getTitle() {
        return title;
    }

    @Override
    public String toString() {
        return title + " " + nickname + " (" + phoneNumber + ")";
    }
}