package dev.wap.utils.scoreboard;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.scoreboard.Team;
import org.jetbrains.annotations.NotNull;

public class PlayerList {

    private static final Scoreboard globalBoard = Bukkit.getScoreboardManager().getMainScoreboard();

    public static void initTeam(@NotNull String teamName, @NotNull Component prefix, @NotNull NamedTextColor color) {
        Team team = globalBoard.getTeam(teamName);
        if (team == null) {
            team = globalBoard.registerNewTeam(teamName);
        }
        team.prefix(prefix);
        team.color(color);
    }

    public static void setPlayerTeam(@NotNull Player p, @NotNull String teamName) {
        // 1. Im Master-Board setzen (für neue Spieler/Boards)
        Team masterTeam = globalBoard.getTeam(teamName);
        if (masterTeam != null) masterTeam.addEntry(p.getName());

        // 2. In den individuellen Boards ALLER Online-Spieler aktualisieren
        for (Player online : Bukkit.getOnlinePlayers()) {
            Scoreboard sb = online.getScoreboard();
            Team t = sb.getTeam(teamName);
            if (t != null) {
                t.addEntry(p.getName());
            }
        }
    }

    /**
     * Da du eigene PlayerScoreboards nutzt, müssen die globalen Teams dort hinein.
     * Diese Methode sollte einmalig aufgerufen werden, wenn ein Spieler dein PlayerScoreboard erhält.
     */
    public static void applyToScoreboard(Scoreboard target) {
        for (Team src : globalBoard.getTeams()) {
            Team t = target.getTeam(src.getName());
            if (t == null) {
                t = target.registerNewTeam(src.getName());
            }
            t.prefix(src.prefix());
            t.color(NamedTextColor.nearestTo(src.color()));
            // Alle aktuellen Spieler in das Team des neuen Boards kopieren
            for (String entry : src.getEntries()) {
                t.addEntry(entry);
            }
        }
    }





}