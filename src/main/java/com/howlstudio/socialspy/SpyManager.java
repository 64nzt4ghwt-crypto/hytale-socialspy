package com.howlstudio.socialspy;
import com.hypixel.hytale.component.Ref; import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.basecommands.AbstractPlayerCommand;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.Universe;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
public class SpyManager {
    private final Set<UUID> spyMode=ConcurrentHashMap.newKeySet();
    private final List<String> recentMessages=new ArrayList<>();
    private static final int MAX_LOG=50;
    public void logMessage(String from, String to, String msg){
        String entry="[SPY] §7"+from+"§r → §7"+to+"§r: "+msg;
        synchronized(recentMessages){recentMessages.add(entry);if(recentMessages.size()>MAX_LOG)recentMessages.remove(0);}
        // Broadcast to all spies
        for(PlayerRef p:Universe.get().getPlayers()){if(spyMode.contains(p.getUuid()))p.sendMessage(Message.raw(entry));}
        System.out.println(entry);
    }
    public AbstractPlayerCommand getSocialSpyCommand(){
        return new AbstractPlayerCommand("socialspy","[Staff] Monitor private messages. /socialspy [on|off|log]"){
            @Override protected void execute(CommandContext ctx,Store<EntityStore> store,Ref<EntityStore> ref,PlayerRef playerRef,World world){
                String arg=ctx.getInputString().trim().toLowerCase();
                switch(arg){
                    case"on"->{spyMode.add(playerRef.getUuid());playerRef.sendMessage(Message.raw("[SocialSpy] §aSpy mode ON§r — you will see all /msg traffic."));}
                    case"off"->{spyMode.remove(playerRef.getUuid());playerRef.sendMessage(Message.raw("[SocialSpy] §cSpy mode OFF§r."));}
                    case"log"->{synchronized(recentMessages){if(recentMessages.isEmpty()){playerRef.sendMessage(Message.raw("[SocialSpy] No recent messages."));break;}playerRef.sendMessage(Message.raw("[SocialSpy] Recent messages:"));int start=Math.max(0,recentMessages.size()-10);for(String m:recentMessages.subList(start,recentMessages.size()))playerRef.sendMessage(Message.raw("  "+m));}}
                    default->{boolean on=spyMode.contains(playerRef.getUuid());if(on){spyMode.remove(playerRef.getUuid());playerRef.sendMessage(Message.raw("[SocialSpy] Disabled."));}else{spyMode.add(playerRef.getUuid());playerRef.sendMessage(Message.raw("[SocialSpy] §aEnabled§r."));}}
                }
            }
        };
    }
}
