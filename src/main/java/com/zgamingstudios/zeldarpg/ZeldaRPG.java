package com.zgamingstudios.zeldarpg;
//Libraries
import com.zgamingstudios.zeldarpg.commands.CommandManager;
import com.zgamingstudios.zeldarpg.help.Help;
import com.zgamingstudios.zeldarpg.listeners.EventListener;
import com.zgamingstudios.zeldarpg.rpggame.RPGCommands;
import io.github.cdimascio.dotenv.Dotenv;
import net.dv8tion.jda.api.OnlineStatus;
import net.dv8tion.jda.api.entities.Activity;
import net.dv8tion.jda.api.requests.GatewayIntent;
import net.dv8tion.jda.api.sharding.DefaultShardManagerBuilder;
import net.dv8tion.jda.api.sharding.ShardManager;
import net.dv8tion.jda.api.utils.ChunkingFilter;
import net.dv8tion.jda.api.utils.MemberCachePolicy;
import net.dv8tion.jda.api.utils.cache.CacheFlag;

import javax.security.auth.login.LoginException;

public class ZeldaRPG {

    private final Dotenv config;
    private final ShardManager shardManager;
    public ZeldaRPG() throws LoginException {
        config = Dotenv.configure().load();
        String token = config.get("TOKEN");

        DefaultShardManagerBuilder builder = DefaultShardManagerBuilder.createDefault(token);
        builder.setStatus(OnlineStatus.ONLINE);
        builder.setActivity(Activity.playing("Tears of the Kingdom"));

        builder.enableIntents(GatewayIntent.GUILD_MEMBERS, GatewayIntent.MESSAGE_CONTENT, GatewayIntent.GUILD_PRESENCES);

        builder.setMemberCachePolicy(MemberCachePolicy.ALL);//maybe change
        builder.setChunkingFilter(ChunkingFilter.ALL);
        builder.enableCache(CacheFlag.ONLINE_STATUS);

        shardManager = builder.build();

        //Register Listeners
        shardManager.addEventListener(new EventListener(), new CommandManager(), new Help(), new RPGCommands());


    }
    public Dotenv getConfig(){
        return config;    }
    public ShardManager getShardManager(){
        return shardManager;
    }
    public static void main (String[] args){
        try {
            ZeldaRPG bot = new ZeldaRPG();
        }catch (LoginException e){
            System.out.println("ERROR: Provided bot token is invalid!");
        }
    }
}
