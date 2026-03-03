package com.example.sdt101_hw4.package_2;

import java.time.LocalDateTime;

public class TextMessage extends BaseMessage {
    private final String text;

    public TextMessage(String author, String text) {
        super(author, "Text");
        this.text = text;
    }

    // I/O restore ctor
    public TextMessage(LocalDateTime date, String author, String text) {
        super(date, author, "Text");
        this.text = text;
    }

    public String getText() {
        return text;
    }

    // Overloading
    public String preview() {
        return preview(20);
    }

    public String preview(int maxLen) {
        if (text.length() <= maxLen) return text;
        return text.substring(0, maxLen) + "...";
    }

    @Override
    public String render() {
        return header() + "\n" + text;
    }
}