package it.FuryCore.plugin;

import com.hypixel.hytale.logger.HytaleLogger;
import com.hypixel.hytale.server.core.event.events.player.AddPlayerToWorldEvent;
import com.hypixel.hytale.server.core.event.events.player.PlayerConnectEvent;
import com.hypixel.hytale.server.core.event.events.player.PlayerDisconnectEvent;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import com.hypixel.hytale.server.core.universe.Universe;
import com.hypixel.hytale.server.core.util.Config;

import javax.annotation.Nonnull;

public class FuryCore extends JavaPlugin {


    JoinMessage join;

    private final Config<ConfigFile> config;
    public static final HytaleLogger logger = HytaleLogger.forEnclosingClass();
        public FuryCore(@Nonnull JavaPluginInit init) {
            super(init);
            this.config = this.withConfig("config", ConfigFile.CODEC);
        }

        @Override
        protected void setup() {
            this.config.save();
            logger.atInfo().log("FuryCore enabled!");
            logger.atInfo().log(this.config.get().toString());

            //set the join/leave message
            join = new JoinMessage();

            if(!config.get().isJoinMessageDisabled()) {
                getEventRegistry().register(AddPlayerToWorldEvent.class, "default", event -> {
                    event.setBroadcastJoinMessage(false);
                });
                getEventRegistry().register(PlayerConnectEvent.class, event -> {
                    join.sendJoinMessage(this.config.get().getJoinMsg(), event.getPlayerRef());
                    if(!this.config.get().isWelcomeMessageDisabled()) {
                        join.sendWelcomeMessage(this.config.get().getWelcomeMsg(), event.getPlayerRef());
                    }
                });
                getEventRegistry().register(PlayerDisconnectEvent.class, event -> {
                    join.sendLeaveMessage(this.config.get().getLeaveMsg(), event.getPlayerRef());
                });
            }
        }
}
