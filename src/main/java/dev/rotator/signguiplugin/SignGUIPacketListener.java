package dev.rotator.signguiplugin;

import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.events.PacketAdapter;
import com.comphenix.protocol.events.PacketEvent;
import com.comphenix.protocol.ProtocolLibrary;
import com.comphenix.protocol.ProtocolManager;
public class SignGUIPacketListener {

    private final ProtocolManager protocolManager;
    private final SignGUIPlugin guiPlugin;

    public SignGUIPacketListener(SignGUIPlugin plugin, ProtocolManager protocolManager) {
        this.guiPlugin = plugin;
        this.protocolManager = protocolManager;

        protocolManager.addPacketListener(new PacketAdapter(plugin, PacketType.Play.Server.OPEN_SIGN_EDITOR) {
            @Override
            public void onPacketSending(PacketEvent event) {
                // If the player has toggled GUI off, cancel the packet
                if (guiPlugin.isPlayerDisabled(event.getPlayer())) {
                    event.setCancelled(true);
                }
            }
        });
    }

    public void unregister() {
        protocolManager.removePacketListeners(guiPlugin);
    }
}