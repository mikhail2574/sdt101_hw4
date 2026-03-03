package com.example.sdt101_hw4.package_2;

import java.util.ArrayList;

public class MessengerConsoleDemo {
    public static void main(String[] args) {
        // Create test cases to demonstrate use of classes. Use of instances for every class.
        ArrayList<BaseMessage> msgs = new ArrayList<>();
        msgs.add(new TextMessage("Alice", "Hello world! This is a long text message for preview demo."));
        msgs.add(new ImageMessage("Bob", "https://example.com/cat.png"));
        msgs.add(new VoiceMessage("Alice", 12));
        msgs.add(new FileMessage("Bob", "report.pdf", 1_048_576));
        msgs.add(new LocationMessage("Alice", 51.3397, 12.3731));
        msgs.add(new ContactMessage("Bob", "Misha", "+49 000 000000"));

        for (BaseMessage m : msgs) {
            System.out.println("----");
            System.out.println(m.render()); // overriding dispatch
        }

        // overloading demo
        TextMessage tm = new TextMessage("Alice", "Overloading preview example for TextMessage.");
        System.out.println("preview(): " + tm.preview());
        System.out.println("preview(10): " + tm.preview(10));
    }
}