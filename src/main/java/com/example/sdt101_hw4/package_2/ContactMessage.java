package com.example.sdt101_hw4.package_2;

import java.time.LocalDateTime;

public class ContactMessage extends BaseMessage {
    private final String contactName;
    private final String phone;

    public ContactMessage(String author, String contactName, String phone) {
        super(author, "Contact");
        this.contactName = contactName;
        this.phone = phone;
    }

    public ContactMessage(LocalDateTime date, String author, String contactName, String phone) {
        super(date, author, "Contact");
        this.contactName = contactName;
        this.phone = phone;
    }

    public String getContactName() {
        return contactName;
    }

    public String getPhone() {
        return phone;
    }

    @Override
    public String render() {
        return header() + "\n" + "Contact: " + contactName + " (" + phone + ")";
    }
}