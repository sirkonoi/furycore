package it.FuryCore.plugin;

import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.event.events.player.*;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.Universe;
import com.hypixel.hytale.server.core.util.EventTitleUtil;

import java.awt.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class JoinMessage {

    public JoinMessage() {
    }

    public Message buildWelcomeMsg(String rawWelcomeMsg, String player) {
        rawWelcomeMsg = rawWelcomeMsg.replace("{player}", player);

        Pattern pattern = Pattern.compile("#([0-9A-Fa-f]{6})");
        Matcher matcher = pattern.matcher(rawWelcomeMsg);

        java.util.List<Message> messageParts = new java.util.ArrayList<>();
        int lastIndex = 0;

        while (matcher.find()) {
            if (matcher.start() > lastIndex) {
                String plainText = rawWelcomeMsg.substring(lastIndex, matcher.start());
                messageParts.add(Message.raw(plainText));
            }

            String hex = matcher.group(1);
            Color color;
            try {
                color = Color.decode("#" + hex);
            } catch (NumberFormatException e) {
                color = Color.WHITE;
            }

            int startText = matcher.end();
            int nextColorStart = rawWelcomeMsg.indexOf("#", startText);
            int endText = (nextColorStart == -1) ? rawWelcomeMsg.length() : nextColorStart;

            if (startText < endText) {
                String textWithColor = rawWelcomeMsg.substring(startText, endText);
                messageParts.add(Message.raw(textWithColor).color(color));
            }

            lastIndex = endText;
        }

        if (lastIndex < rawWelcomeMsg.length()) {
            messageParts.add(Message.raw(rawWelcomeMsg.substring(lastIndex)));
        }

        if (messageParts.isEmpty()) {
            return Message.raw(rawWelcomeMsg);
        }

        return Message.join(messageParts.toArray(new Message[0]));
    }

    public void sendJoinMessage(String welcomeMsg, PlayerRef player) {

        Universe.get().sendMessage(buildWelcomeMsg(welcomeMsg, player.getUsername()));

        EventTitleUtil.showEventTitleToPlayer(
                player,
                Message.raw("Benvenuto " + player.getUsername()),
                Message.raw("FURYTALE").color(Color.RED),
                true
        );
    }
    public void sendLeaveMessage(String leaveMsg, PlayerRef player) {
        Universe.get().sendMessage(buildWelcomeMsg(leaveMsg, player.getUsername()));
    }

    public void sendWelcomeMessage(String[] lines, PlayerRef player) {
        for (String line : lines) {
            line = line.replace("{player}", player.getUsername());
            player.sendMessage(buildWelcomeMsg(line, player.getUsername()));
        }
    }

}
