package com.howlstudio.socialspy;
import com.hypixel.hytale.server.core.command.system.CommandManager;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
/** SocialSpy — Staff tool to monitor private messages between players. Toggle on/off per staff member. */
public final class SocialSpyPlugin extends JavaPlugin {
    public SocialSpyPlugin(JavaPluginInit init){super(init);}
    @Override protected void setup(){
        System.out.println("[SocialSpy] Loading...");
        SpyManager mgr=new SpyManager();
        CommandManager.get().register(mgr.getSocialSpyCommand());
        System.out.println("[SocialSpy] Ready.");
    }
    @Override protected void shutdown(){System.out.println("[SocialSpy] Stopped.");}
}
