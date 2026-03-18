package dev.rotator.signguiplugin;

import com.comphenix.protocol.ProtocolLibrary;
import com.comphenix.protocol.ProtocolManager;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextColor;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public final class SignGUIPlugin extends JavaPlugin {

    private final Set<UUID> disabledPlayers = new HashSet<>();
    private SignGUIPacketListener packetListener;

    @Override
    @SuppressWarnings("ConstantConditions")
    public void onEnable() {
        ProtocolManager protocolManager = ProtocolLibrary.getProtocolManager();
        packetListener = new SignGUIPacketListener(this, protocolManager);

        getCommand("togglesigngui").setExecutor(new SignGUICommand(this));
    }

    @Override
    public void onDisable() {
        // Clean up ProtocolLib listeners
        if (packetListener != null) {
            packetListener.unregister();
        }
    }

    public void togglePlayer(Player player) {
        UUID uuid = player.getUniqueId();
        if (disabledPlayers.contains(uuid)) {
            disabledPlayers.remove(uuid);
            player.sendActionBar(Component.text("Sign GUI re-enabled.").color(TextColor.color(85, 255, 85)));
        } else {
            disabledPlayers.add(uuid);
            player.sendActionBar(Component.text("Sign GUI disabled.").color(TextColor.color(255, 85, 85)));
        }
    }

    public boolean isPlayerDisabled(Player player) {
        return disabledPlayers.contains(player.getUniqueId());
    }
}