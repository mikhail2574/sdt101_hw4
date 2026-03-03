package com.example.sdt101_hw4.package_2;

import java.time.LocalDateTime;

public class ImageMessage extends BaseMessage {
    private final String imageUrl;

    public ImageMessage(String author, String imageUrl) {
        super(author, "Image");
        this.imageUrl = imageUrl;
    }

    public ImageMessage(LocalDateTime date, String author, String imageUrl) {
        super(date, author, "Image");
        this.imageUrl = imageUrl;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    @Override
    public String render() {
        return header() + "\n" + "Image URL: " + imageUrl;
    }
}