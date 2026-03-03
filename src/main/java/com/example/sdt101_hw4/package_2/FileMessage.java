package com.example.sdt101_hw4.package_2;

import java.time.LocalDateTime;

public class FileMessage extends BaseMessage {
    private final String filename;
    private final long sizeBytes;

    public FileMessage(String author, String filename, long sizeBytes) {
        super(author, "File");
        this.filename = filename;
        this.sizeBytes = sizeBytes;
    }

    public FileMessage(LocalDateTime date, String author, String filename, long sizeBytes) {
        super(date, author, "File");
        this.filename = filename;
        this.sizeBytes = sizeBytes;
    }

    public String getFilename() {
        return filename;
    }

    public long getSizeBytes() {
        return sizeBytes;
    }

    @Override
    public String render() {
        return header() + "\n" + "File: " + filename + " (" + sizeBytes + " bytes)";
    }
}