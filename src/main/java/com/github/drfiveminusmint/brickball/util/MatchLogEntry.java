package com.github.drfiveminusmint.brickball.util;

import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;

public record MatchLogEntry(LocalDateTime time, EventType eventType, Player player1, @Nullable Player player2) {
    public enum EventType {
        KILL,
        RANGED_KILL,
        SCORE,
        TURNOVER,
        DEATH
    }

    public @NotNull String toString() {
        return String.format("%s\t%s\t%s\t%s", time.format(DateTimeFormatter.ofLocalizedTime(FormatStyle.MEDIUM)), eventType.name(), player1.getUniqueId(), (player2 == null ? "NULL" : player2.getUniqueId()));
    }
}
