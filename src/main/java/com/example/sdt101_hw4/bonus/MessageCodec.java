package com.example.sdt101_hw4.bonus;

import com.example.sdt101_hw4.package_2.*;

import java.time.LocalDateTime;

// one line per message.
// Format: TYPE|DATE_ISO|AUTHOR|payload...
public final class MessageCodec {
    private MessageCodec() {}

    public static String encode(BaseMessage m) {
        String type = m.type;
        String date = m.getDate().toString();
        String author = IoFormat.esc(m.getAuthor());

        if (m instanceof TextMessage tm) {
            return "Text|" + date + "|" + author + "|" + IoFormat.esc(tm.getText());
        }
        if (m instanceof ImageMessage im) {
            return "Image|" + date + "|" + author + "|" + IoFormat.esc(im.getImageUrl());
        }
        if (m instanceof VoiceMessage vm) {
            return "Voice|" + date + "|" + author + "|" + vm.getDurationSec();
        }
        if (m instanceof FileMessage fm) {
            return "File|" + date + "|" + author + "|" + IoFormat.esc(fm.getFilename()) + "|" + fm.getSizeBytes();
        }
        if (m instanceof LocationMessage lm) {
            return "Location|" + date + "|" + author + "|" + lm.getLat() + "|" + lm.getLon();
        }
        if (m instanceof ContactMessage cm) {
            return "Contact|" + date + "|" + author + "|" + IoFormat.esc(cm.getContactName()) + "|" + IoFormat.esc(cm.getPhone());
        }

        // fallback (shouldn't happen)
        return type + "|" + date + "|" + author + "|" + IoFormat.esc(m.render());
    }

    public static BaseMessage decode(String line) {
        String[] p = IoFormat.splitPipe(line);
        if (p.length < 3) return null;

        String type = p[0];
        LocalDateTime date = LocalDateTime.parse(p[1]);
        String author = IoFormat.unesc(p[2]);

        switch (type) {
            case "Text" -> {
                if (p.length < 4) return null;
                String text = IoFormat.unesc(p[3]);
                return new TextMessage(date, author, text);
            }
            case "Image" -> {
                if (p.length < 4) return null;
                String url = IoFormat.unesc(p[3]);
                return new ImageMessage(date, author, url);
            }
            case "Voice" -> {
                if (p.length < 4) return null;
                int sec = Integer.parseInt(p[3]);
                return new VoiceMessage(date, author, sec);
            }
            case "File" -> {
                if (p.length < 5) return null;
                String filename = IoFormat.unesc(p[3]);
                long size = Long.parseLong(p[4]);
                return new FileMessage(date, author, filename, size);
            }
            case "Location" -> {
                if (p.length < 5) return null;
                double lat = Double.parseDouble(p[3]);
                double lon = Double.parseDouble(p[4]);
                return new LocationMessage(date, author, lat, lon);
            }
            case "Contact" -> {
                if (p.length < 5) return null;
                String name = IoFormat.unesc(p[3]);
                String phone = IoFormat.unesc(p[4]);
                return new ContactMessage(date, author, name, phone);
            }
            default -> {
                return null;
            }
        }
    }
}