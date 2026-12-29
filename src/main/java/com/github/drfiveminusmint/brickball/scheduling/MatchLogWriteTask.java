package com.github.drfiveminusmint.brickball.scheduling;

import com.github.drfiveminusmint.brickball.Brickball;
import com.github.drfiveminusmint.brickball.arena.ArenaTemplate;
import com.github.drfiveminusmint.brickball.lobby.BrickballFormat;
import com.github.drfiveminusmint.brickball.match.MatchResult;
import com.github.drfiveminusmint.brickball.util.MatchLogEntry;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.util.List;
import java.util.logging.Level;

public class MatchLogWriteTask implements IOTask {
    private final List<MatchLogEntry> log;
    private final BrickballFormat format;
    private final ArenaTemplate map;
    private final List<Player> winningTeam, losingTeam;
    private final int priority, winningScore, losingScore;

    public MatchLogWriteTask(MatchResult result, int priority) {
        this.log = result.matchLog;
        this.format = result.format;
        this.map = result.map;
        this.priority = priority;
        this.winningTeam = result.winningTeam;
        this.losingTeam = result.losingTeam;
        this.winningScore = result.winningScore;
        this.losingScore = result.losingScore;
    }


    @Override
    public int getPriority() {
        return priority;
    }

    @Override
    public int getCount() {
        return 0;
    }

    @Override
    public int compareTo(@NotNull PriorityTask o) {
        return priority-o.getPriority();
    }

    @Override
    public void run() {
        File outDir = new File(Brickball.getLogsFolder(), "match/"+format.getName());
        if (!outDir.exists()) outDir.mkdirs();
        LocalDateTime endTime = log.getLast().time();
        File outFile = new File(outDir, String.format("%s-%d-%02d-%02d-%02d-%02d-%02d.txt",
                map.getID(),
                endTime.getYear(),
                endTime.getMonthValue(),
                endTime.getDayOfMonth(),
                endTime.getHour(),
                endTime.getMinute(),
                endTime.getSecond()));
        try {
            if (outFile.exists()) outFile.delete();
            outFile.createNewFile();
            PrintWriter writer = new PrintWriter(outFile);
            // Print header
            writer.println(String.format("Played on: %s", map.getID()));
            writer.println(String.format("Final Score: %d-%d", winningScore, losingScore));
            writer.print("\nWinning Team: " );
            for (Player p : winningTeam) writer.println(p.getUniqueId());
            writer.print("\nLosing Team: ");
            for (Player p : losingTeam) writer.println(p.getUniqueId());
            writer.println("\nGame Log:");
            // Write full game log
            for (MatchLogEntry event : log)
                writer.println(event);
            writer.close();
        } catch (IOException ex) {
            Brickball.getInstance().getLogger().log(Level.SEVERE, "ERROR: Could not write match log. This usually indicates a bug in the plugin, report it.");
        }
    }
}
