package com.example.sdt101_hw4.package_2;

import java.time.LocalDateTime;

public abstract class BaseMessage {
    private final LocalDateTime date;
    protected final String author;
    public final String type;

    // set date = now
    protected BaseMessage(String author, String type) {
        this(LocalDateTime.now(), author, type);
    }

    // Needed for I/O restore: create message with a specific date from file.
    protected BaseMessage(LocalDateTime date, String author, String type) {
        this.date = date;
        this.author = author;
        this.type = type;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public String getAuthor() {
        return author;
    }

    public abstract String render();

    protected String header() {
        return "[" + type + "] " + author + " @ " + date;
    }
}