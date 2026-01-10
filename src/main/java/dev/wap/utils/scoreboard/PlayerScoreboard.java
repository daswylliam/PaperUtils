package dev.wap.utils.scoreboard;

import io.papermc.paper.scoreboard.numbers.NumberFormat;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.*;

import java.util.HashMap;
import java.util.Map;

public class PlayerScoreboard {

    private static final int MAX_LINES = 15;

    // Einzigartige, unsichtbare Entries
    private static final String[] ENTRIES = {
            "§0","§1","§2","§3","§4","§5","§6","§7",
            "§8","§9","§a","§b","§c","§d","§e"
    };

    private final Player player;
    private final Scoreboard board;
    private final Objective objective;
    private final Map<Integer, Team> teams = new HashMap<>();

    public PlayerScoreboard(Player player, Component title, NumberFormat numberFormat) {
        this.player = player;

        ScoreboardManager manager = Bukkit.getScoreboardManager();
        this.board = manager.getNewScoreboard();
        this.objective = board.registerNewObjective("sidebar", Criteria.DUMMY, title);
        this.objective.setDisplaySlot(DisplaySlot.SIDEBAR);
        this.objective.numberFormat(numberFormat);

        // Teams + Entries einmalig anlegen
        for (int i = 0; i < MAX_LINES; i++) {
            Team team = board.registerNewTeam("line_" + i);
            team.addEntry(ENTRIES[i]);
            teams.put(i, team);
        }
        player.setScoreboard(board);
    }

    /* =========================
       Öffentliche API
       ========================= */

    /** Setzt oder überschreibt eine Zeile (flackerfrei) */
    public void setLine(int line, Component text) {
        if (!valid(line)) return;

        Team team = teams.get(line);

        team.prefix(text);
        team.suffix(Component.empty());

        // Sicherstellen, dass der Score gesetzt ist (falls er vorher entfernt wurde)
        Score score = objective.getScore(ENTRIES[line]);
        if (!score.isScoreSet()) {
            score.setScore(MAX_LINES - line);
        }
    }

    /** Entfernt eine Zeile vollständig (keine Leerzeile!) */
    public void removeLine(int line) {
        if (!valid(line)) return;

        board.resetScores(ENTRIES[line]);
    }

    /** Entfernt alle Zeilen */
    public void clear() {
        for (int i = 0; i < MAX_LINES; i++) {
            removeLine(i);
        }
    }

    /** Setzt den Titel (kann minimal flackern, clientbedingt) */
    public void setTitle(Component title) {
        objective.displayName(title);
    }

    /** Board komplett entfernen */
    public void destroy() {
        player.setScoreboard(Bukkit.getScoreboardManager().getMainScoreboard());
    }

    /* =========================
       Hilfsmethoden
       ========================= */

    private boolean valid(int line) {
        return line >= 0 && line < MAX_LINES;
    }

}
