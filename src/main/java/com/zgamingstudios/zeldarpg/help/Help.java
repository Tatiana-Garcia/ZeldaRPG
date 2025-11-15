package com.zgamingstudios.zeldarpg.help;

import net.dv8tion.jda.api.EmbedBuilder;
import net.dv8tion.jda.api.entities.Member;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;

import java.awt.*;

public class Help extends ListenerAdapter {
    @Override
    public void onMessageReceived(MessageReceivedEvent event) {
        //super.onMessageReceived(event);

        //Embedded Builders
        EmbedBuilder embedBuilder = new EmbedBuilder()
                .setTitle("ZeldaRPG Helper")//ID del korok emoji -> <:korokhi:1128494620607795220>
                .setColor(Color.BLUE)
                .setThumbnail("https://i.pinimg.com/originals/b9/71/d3/b971d38635b85b11a51915cfb9ead30b.png")
                .setDescription("Here is a list of commands!\n" +
                        "`*explore` :: This commands let's you explore in the different zones of Hyrule\n" +
                        "`*server` :: This commands sends you the link to our server\n" +
                        "`*help` :: This commands tells you the commands you can use with the bot. You can also use the `*support` command")
                .setImage("https://sm.ign.com/t/ign_nordic/feature/t/the-legend/the-legend-of-zelda-face-off-the-best-game-revealed_ckkx.1200.jpg")
                .setFooter("You can join our server ZeldaRPG Support for more info!");
        EmbedBuilder embedBuilder2 = new EmbedBuilder()
                .setTitle("ZeldaRPG Server")
                .setColor(Color.BLUE)
                .setDescription("Here you can join our server [ZeldaRPG Support](https://discord.gg/qtcjMQGCW3), " +
                        "if you need help feel free to join in and ask questions, suggest features, " +
                        "or just chat with the community of Zelda Fans!\n");

        ///Comandos del ZeldaRPG
        if (event.getMessage().getContentRaw().equals("*help")||event.getMessage().getContentRaw().equals("*support")){
            event.getChannel().sendMessageEmbeds(embedBuilder.build()).queue();
        } else if (event.getMessage().getContentRaw().equals("*server")) {
            Member member = event.getMember();
            if (member!=null){
                member.getUser().openPrivateChannel().queue(privateChannel -> {
                    privateChannel.sendMessageEmbeds(embedBuilder2.build()).queue();
                });
            }
            event.getChannel().sendMessage("I just sent you a DM! ").queue();
        }

    }
}
