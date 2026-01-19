package it.FuryCore.plugin;

import com.hypixel.hytale.codec.Codec;
import com.hypixel.hytale.codec.KeyedCodec;
import com.hypixel.hytale.codec.builder.BuilderCodec;
import com.hypixel.hytale.server.core.universe.PlayerRef;

public class ConfigFile {

    public ConfigFile() {
    }

    public static final BuilderCodec<ConfigFile> CODEC =
            BuilderCodec.builder(ConfigFile.class, ConfigFile::new)
                    .append(new KeyedCodec<Boolean>("DisableJoinMessage", Codec.BOOLEAN),
                            (config, value, info) -> config.disableJoinMessage = value,
                            (config, info) -> config.disableJoinMessage)
                    .add()
                    .append(new KeyedCodec<String>("JoinMsg", Codec.STRING),
                            (config, value, info) -> config.joinMsg = value,
                            (config, info) -> config.joinMsg)
                    .add()
                    .append(new KeyedCodec<String>("LeaveMsg", Codec.STRING),
                            (config, value, info) -> config.leaveMsg = value,
                            (config, info) -> config.leaveMsg)
                    .add()
                    .append(new KeyedCodec<Boolean>("DisableWelcomeMessage", Codec.BOOLEAN),
                            (config, value, info) -> config.disableWelcomeMessage = value,
                            (config, info) -> config.disableWelcomeMessage)
                    .add()
                    .append(new KeyedCodec<String[]>("WelcomeMsg", Codec.STRING_ARRAY),
                            (config, value, info) -> config.welcomeMsg = value,
                            (config, info) -> config.welcomeMsg)
                    .add()
                    .build();

    //default values
    private String joinMsg = "#575757[#42f56c+#575757] {player} joined";
    private String leaveMsg = "#575757[#FF0000-#575757] {player} left";
    private String[] welcomeMsg = {"#808080-------------------------", "#FFFFFFWelcome on {serverName}", "#808080-------------------------"};
    private boolean disableJoinMessage = false;
    private boolean disableWelcomeMessage = false;

    //getters
    public String getJoinMsg() {return joinMsg;}
    public String getLeaveMsg() {return leaveMsg;}
    public boolean isJoinMessageDisabled() {return disableJoinMessage;}
    public boolean isWelcomeMessageDisabled() {return disableWelcomeMessage;}
    public String[] getWelcomeMsg() {return welcomeMsg;}


}

