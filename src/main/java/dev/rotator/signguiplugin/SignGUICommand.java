package dev.rotator.signguiplugin;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class SignGUICommand implements CommandExecutor {

    private final SignGUIPlugin plugin;

    public SignGUICommand(SignGUIPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player player)) return false;
        plugin.togglePlayer(player);
        return true;
    }
}