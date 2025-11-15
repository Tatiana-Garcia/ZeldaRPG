package com.zgamingstudios.zeldarpg.listeners;

import net.dv8tion.jda.api.OnlineStatus;
import net.dv8tion.jda.api.entities.Member;
import net.dv8tion.jda.api.entities.User;
import net.dv8tion.jda.api.events.guild.member.GuildMemberJoinEvent;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
import net.dv8tion.jda.api.events.message.react.MessageReactionAddEvent;
import net.dv8tion.jda.api.events.user.update.UserUpdateOnlineStatusEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;

import java.util.List;

public class EventListener extends ListenerAdapter {
    @Override
    public void onMessageReactionAdd(MessageReactionAddEvent event) {
        //super.onMessageReactionAdd(event);
        User usuario = event.getUser();
        String emoji = event.getReaction().getEmoji().getAsReactionCode();
        String channelMention = event.getChannel().getAsMention();
        String jumpLink = event.getJumpUrl();

        String message = usuario.getAsTag() + " reacted to a message with "+ emoji + " in the "+channelMention+" channel!";
        event.getGuild().getDefaultChannel().asTextChannel().sendMessage(message).queue();
    }

    /*@Override
    public void onUserUpdateOnlineStatus(UserUpdateOnlineStatusEvent event) {
        //super.onUserUpdateOnlineStatus(event);
        List<Member> members = event.getGuild().getMembers();
        int onlineMember = 0;
        for (Member member: members){
            if (member.getOnlineStatus() == OnlineStatus.ONLINE){
                onlineMember++;
            }
        }
        //Cache
        //User user = event.getJDA().getUserById(429457053791158281L);
        //event.getGuild().getMemberById(429457053791158281L);

        //Retrieval
        //event.getJDA().retrieveUserById(429457053791158281L).queue(user -> {});
        //event.getGuild().retrieveMemberById(429457053791158281L).queue();

        User user = event.getUser();
        //String message = "**"+user.getAsTag() + "** updated their status to "+event.getNewOnlineStatus().getKey()+"!";
        String message = "**"+user.getAsTag() + "** updated their status! There are now "+onlineMember+" users online!";
        event.getGuild().getDefaultChannel().asTextChannel().sendMessage(message).queue();
    }*/

    @Override
    public void onMessageReceived(MessageReceivedEvent event) {
        //super.onMessageReceived(event);
        String message = event.getMessage().getContentRaw();
        if (message.equals("que")||message.equals("q")||message.equals("Q")||message.equals("Que")){
            event.getChannel().sendMessage("so").queue();
        }else if (message.equals("rra")||message.equals("Rra")){
            event.getChannel().sendMessage("que sos").queue();
        }
    }

    @Override
    public void onGuildMemberJoin(GuildMemberJoinEvent event) {
        //super.onGuildMemberJoin(event);
        String avatar = event.getUser().getEffectiveAvatarUrl();
        System.out.println(avatar);
    }
}
