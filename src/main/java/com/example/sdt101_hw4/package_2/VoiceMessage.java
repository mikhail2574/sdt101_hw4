package com.example.sdt101_hw4.package_2;

import java.time.LocalDateTime;

public class VoiceMessage extends BaseMessage {
    private final int durationSec;

    public VoiceMessage(String author, int durationSec) {
        super(author, "Voice");
        this.durationSec = durationSec;
    }

    public VoiceMessage(LocalDateTime date, String author, int durationSec) {
        super(date, author, "Voice");
        this.durationSec = durationSec;
    }

    public int getDurationSec() {
        return durationSec;
    }

    @Override
    public String render() {
        return header() + "\n" + "Voice duration: " + durationSec + "s";
    }
}