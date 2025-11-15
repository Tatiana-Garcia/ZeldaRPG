package com.zgamingstudios.zeldarpg.commands;

import net.dv8tion.jda.api.entities.Member;
import net.dv8tion.jda.api.entities.Message;
import net.dv8tion.jda.api.entities.Role;
import net.dv8tion.jda.api.entities.channel.ChannelType;
import net.dv8tion.jda.api.entities.channel.middleman.MessageChannel;
import net.dv8tion.jda.api.events.guild.GuildJoinEvent;
import net.dv8tion.jda.api.events.guild.GuildReadyEvent;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.events.session.ReadyEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import net.dv8tion.jda.api.interactions.commands.OptionMapping;
import net.dv8tion.jda.api.interactions.commands.OptionType;
import net.dv8tion.jda.api.interactions.commands.build.CommandData;
import net.dv8tion.jda.api.interactions.commands.build.Commands;
import net.dv8tion.jda.api.interactions.commands.build.OptionData;

import java.util.ArrayList;
import java.util.List;

public class CommandManager extends ListenerAdapter {
    @Override
    public void onSlashCommandInteraction(SlashCommandInteractionEvent event) {
        //super.onSlashCommandInteraction(event);
        String command = event.getName();
        if (command.equals("welcome")){
            //run the '/welcome' command
            String userTag = event.getUser().getAsTag();
            event.reply("Welcome to the server, **"+userTag+"**!").queue();//.setEphemeral(true) --> only user can see message
        }else if (command.equals("roles")){

            //Method for commands that take more than 3 sec to load
            event.deferReply().setEphemeral(true).queue();//.setEphemeral(true) --> only user can see message
            String message = "";
            for (Role role: event.getGuild().getRoles()) {
                message += role.getAsMention() + "\n";
            }
            event.getHook().sendMessage(message).queue();
        }else if (command.equals("say")){

            OptionMapping messageOption = event.getOption("message");
            OptionMapping channelOption = event.getOption("channel");

            MessageChannel channel = event.getChannel();
            if(messageOption!= null){
                String message = messageOption.getAsString();
                if (channelOption!=null){
                    channel = channelOption.getAsChannel().asGuildMessageChannel();
                }
                channel.sendMessage(message).queue();
                event.reply("Your message was sent!").setEphemeral(true).queue();
            }
        }else if (command.equals("emote")){
            OptionMapping typeOption = event.getOption("type");
            String type = typeOption.getAsString();
            String replyMessage = "";
            switch(type.toLowerCase()){
                case "hug"->{
                    replyMessage = "You hug the closest person to you";
                }
                case "laugh"->{
                    replyMessage = "You laugh hysterically at everyone around you";
                }
                case "cry"->{
                    replyMessage = "You can't stop crying";
                }
            }
            event.reply(replyMessage).setEphemeral(true).queue();
        }else if (command.equals("giverole")){
            Member member = event.getOption("user").getAsMember();
            Role role = event.getOption("role").getAsRole();
            event.getGuild().addRoleToMember(member,role).queue();
            event.reply("You have asigned the role "+role.getAsMention()+" to "+member.getAsMention()+"!").queue();//.setEphemeral(true) --> only user can see message
        }
    }

    //Global command
    /*@Override
    public void onReady(ReadyEvent event) {
        //super.onReady(event);
        List<CommandData> commandData = new ArrayList<>();
        commandData.add(Commands.slash("welcome","Get Welcomed by the bot."));
        event.getJDA().updateCommands().addCommands(commandData).queue();
    }*/

    //Guild command
    @Override
    public void onGuildReady(GuildReadyEvent event) {
        //super.onGuildReady(event);
        List<CommandData> commandData = new ArrayList<>();
        commandData.add(Commands.slash("welcome","Get Welcomed by the bot."));
        commandData.add(Commands.slash("roles","Display all server roles"));

        OptionData option1 = new OptionData(OptionType.STRING, "message","Message the bot would say",true);
        OptionData option2 = new OptionData(OptionType.CHANNEL, "channel","Channel you want to send message")
                .setChannelTypes(ChannelType.TEXT,ChannelType.NEWS,ChannelType.GUILD_PUBLIC_THREAD);

        commandData.add(Commands.slash("say","Make bot say a message").addOptions(option1,option2));//probably 25 options

        OptionData option3 = new OptionData(OptionType.STRING, "type","The type of emotion to express",true)
                .addChoice("Hug","hug")
                        .addChoice("Laugh", "laugh")
                                .addChoice("Cry","cry");
        commandData.add(Commands.slash("emote","Express emotions throw text").addOptions(option3));//probably 25 options

        OptionData option4 = new OptionData(OptionType.USER,"user","The user to give the role to",true);
        OptionData option5 = new OptionData(OptionType.ROLE,"role","The role to be given",true);
        commandData.add(Commands.slash("giverole","Give a role to user").addOptions(option4,option5));//probably 25 options

        event.getGuild().updateCommands().addCommands(commandData).queue();

        //if (event.getGuild().getIdLong()==1127424538733449246L){}
    }
    /*@Override
    public void onGuildJoin(GuildJoinEvent event) {
        //super.onGuildJoin(event);
        List<CommandData> commandData = new ArrayList<>();
        commandData.add(Commands.slash("welcome","Get Welcomed by the bot."));
        event.getGuild().updateCommands().addCommands(commandData).queue();
    }*/
}
