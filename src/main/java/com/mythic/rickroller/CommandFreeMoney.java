package com.mythic.rickroller;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.List;

public class CommandFreeMoney implements CommandExecutor {

    private final RickRollerPlugin plugin;

    public CommandFreeMoney(RickRollerPlugin plugin) {
        this.plugin = plugin;
    }

    private final List<String[]> frames = List.of(
        new String[]{
            "  " + ChatColor.YELLOW + "🎩        ",
            "  " + ChatColor.WHITE + "(•_•)      ",
            "  " + ChatColor.AQUA + "/ >🎤       ",
            ChatColor.LIGHT_PURPLE + "Never gonna give you up..."
        },
        new String[]{
            "  " + ChatColor.YELLOW + "🎩        ",
            "  " + ChatColor.WHITE + "(•_•)>     ",
            "  " + ChatColor.AQUA + "  🎤        ",
            ChatColor.LIGHT_PURPLE + "Never gonna let you down..."
        },
        new String[]{
            "  " + ChatColor.YELLOW + "🎩        ",
            "  " + ChatColor.WHITE + "(•_•)>     ",
            "  " + ChatColor.AQUA + "  🎤        ",
            ChatColor.LIGHT_PURPLE + "Never gonna run around and desert you..."
        },
        new String[]{
            "  " + ChatColor.YELLOW + "🎩        ",
            "  " + ChatColor.WHITE + "(•_•)>     ",
            "  " + ChatColor.AQUA + "  🎤        ",
            ChatColor.LIGHT_PURPLE + "Never gonna make you cry..."
        },
        new String[]{
            "  " + ChatColor.YELLOW + "🎩        ",
            "  " + ChatColor.WHITE + "(•_•)>     ",
            "  " + ChatColor.AQUA + "  🎤        ",
            ChatColor.LIGHT_PURPLE + "Never gonna say goodbye..."
        },
        new String[]{
            "  " + ChatColor.YELLOW + "🎩        ",
            "  " + ChatColor.WHITE + "(•_•)>     ",
            "  " + ChatColor.AQUA + "  🎤        ",
            ChatColor.LIGHT_PURPLE + "Never gonna tell a lie and hurt you..."
        }
    );

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("Only players can claim free money!");
            return true;
        }

        player.sendMessage(ChatColor.GOLD + "💰 Claiming your free money...");

        new BukkitRunnable() {
            int frameIndex = 0;

            @Override
            public void run() {
                if (frameIndex >= frames.size()) {
                    cancel();
                    player.sendMessage(ChatColor.GREEN + "You've been Rickrolled!");
                    return;
                }

                for (String line : frames.get(frameIndex)) {
                    player.sendMessage(line);
                }

                frameIndex++;
            }
        }.runTaskTimer(plugin, 0L, 40L); // 2 seconds per frame

        return true;
    }
}