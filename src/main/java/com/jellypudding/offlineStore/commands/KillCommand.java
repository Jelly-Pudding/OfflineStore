package com.jellypudding.offlineStore.commands;

import com.jellypudding.offlineStore.OfflineStore;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class KillCommand implements CommandExecutor {

    private final OfflineStore plugin;

    public KillCommand(OfflineStore plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        // This command took the name of the game's own. Staff and the console still reach that one.
        if (args.length > 0 && sender.hasPermission("minecraft.command.kill")) {
            return Bukkit.dispatchCommand(sender, "minecraft:kill " + String.join(" ", args));
        }

        if (!(sender instanceof Player player)) {
            sender.sendMessage(Component.text("This command can only be run by a player.").color(NamedTextColor.RED));
            return true;
        }

        // The server would run the whole death again for a player who has not respawned yet.
        if (player.isDead()) {
            return true;
        }

        player.setHealth(0.0);
        player.sendMessage(Component.text("You have killed yourself.").color(NamedTextColor.GRAY));

        return true;
    }
}
