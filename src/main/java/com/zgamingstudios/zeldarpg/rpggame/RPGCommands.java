package com.zgamingstudios.zeldarpg.rpggame;

import net.dv8tion.jda.api.EmbedBuilder;
import net.dv8tion.jda.api.entities.Message;
import net.dv8tion.jda.api.entities.channel.concrete.TextChannel;
import net.dv8tion.jda.api.entities.emoji.Emoji;
import net.dv8tion.jda.api.events.interaction.component.ButtonInteractionEvent;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import net.dv8tion.jda.api.interactions.components.ActionRow;
import net.dv8tion.jda.api.interactions.components.ItemComponent;
import net.dv8tion.jda.api.interactions.components.buttons.Button;
import net.dv8tion.jda.api.utils.messages.MessageCreateBuilder;
import net.dv8tion.jda.api.utils.messages.MessageEditBuilder;

import java.awt.*;
import java.util.concurrent.TimeUnit;

public class RPGCommands extends ListenerAdapter {
    int num_page = 0;

    @Override
    public void onMessageReceived(MessageReceivedEvent event) {
        //super.onMessageReceived(event);

        //Embedded Builders
        num_page = 0;
        EmbedBuilder embedBuilder = PagesExplore(num_page);

        //Emojis
        Emoji arrow = event.getJDA().getEmojiById("1128493376405250190");//Aqui solo estoy probando//1128493376405250190
        Emoji arrow_back = event.getJDA().getEmojiById("1128895729386127420");

        //Buttons
        //Button next = Button.success("Next","▶");//🢚//➡️
        Button next = Button.success("Next",arrow);//🢚//➡️
        Button back = Button.success("Back",arrow_back);//"◀"
        Button home = Button.primary("Home","\uD83C\uDFE0");
        Button remove = Button.secondary("Remove", "❌");

        //Variables
        char prefix = '*';
        String textReceived = prefix+"explore zones";

        //Conditions
        if (event.getMessage().getContentRaw().equals(textReceived)){
            num_page = 0;
            event.getChannel().sendMessageEmbeds(embedBuilder.build())
                    .setActionRow(back,home,remove,next)
                    .queue();
        }

    }

    @Override
    public void onButtonInteraction(ButtonInteractionEvent event) {
        //super.onButtonInteraction(event);
        if (event.getButton().getId().equals("Next")){
            if(num_page<11)
                num_page++;
            else
                num_page = 0;
            EmbedBuilder embedBuilder = PagesExplore(num_page);

            event.getMessage().editMessageEmbeds(embedBuilder.build()).queue();
            event.deferEdit().queue();

        } else if (event.getButton().getId().equals("Back")) {
            if (num_page>0)
                num_page--;
            else
                num_page = 11;
            EmbedBuilder embedBuilder = PagesExplore(num_page);

            event.getMessage().editMessageEmbeds(embedBuilder.build()).queue();
            event.deferEdit().queue();

        } else if (event.getButton().getId().equals("Home")) {
            num_page = 0;
            EmbedBuilder embedBuilder = PagesExplore(num_page);

            event.getMessage().editMessageEmbeds(embedBuilder.build()).queue();
            event.deferEdit().queue();

        } else if (event.getButton().getId().equals("Remove")) {
            event.getMessage().delete().queue();
        }
    }

    public EmbedBuilder PagesExplore(int num_page){
        EmbedBuilder embedBuilder = new EmbedBuilder().setFooter("Page "+num_page+" of 11");
        switch (num_page){
            case 0:{
                //Embedded Builders
                embedBuilder.setTitle("ZeldaRPG")//ID del korok emoji -> <:korokhi:1128494620607795220>  flecha -> <:flecha:1128493376405250190>
                        .setAuthor("ZGamingStudios")
                        .setColor(new Color(13,140,93))
                        .setThumbnail("https://i.pinimg.com/originals/b9/71/d3/b971d38635b85b11a51915cfb9ead30b.png")
                        .setDescription("Here you can see all zones you can visit:\n" +
                                "- `ID: 1` - :cloud: Sky\n" +
                                "- `ID: 2` - <:sheikah:1129244792396718110> Kakariko Village\n" +
                                "- `ID: 3` - <:cascada:1129479584027529237> Faron\n" +
                                "- `ID: 4` - :volcano: Eldin\n" +
                                "- `ID: 5` - :sweat_drops: Lanayru\n" +
                                "- `ID: 6` - :sunny: Gerudo\n" +
                                "- `ID: 7` - :snowflake: Hebra\n" +
                                "- `ID: 8` - :leaves: Korok Forest\n" +
                                "- `ID: 9` - :hourglass: Temple of Time\n" +
                                "- `ID: 10` - <:gloomhand:1130217575012368476> Depths\n" +
                                "- `ID: 11` - :european_castle: Hyrule Castle\n")
                        .setImage("https://www.kotaku.com.au/wp-content/uploads/2014/10/29/jmnpvcd80w6h9guhvjjc.gif");
                break;
            }
            case 1:{
                embedBuilder
                        .setTitle("Zone: :cloud: Sky ")
                        .setAuthor("ZGamingStudios")
                        .setColor(new Color(56,182,241))
                        .setThumbnail("https://static.wikia.nocookie.net/zelda/images/5/52/Artwork_Link_Pel%C3%ADcaro_Rojo_SS.png/revision/latest?cb=20120115220019&path-prefix=es")
                        .setDescription("*Here players start there journey. Exploring the area and meeting new characters." +
                                "Keep exploring until you are ready to go to the Surface and bring peace to Hyrule*\n")
                        .addField("Requirements:", "**Level:** 1",false)
                        .addField("Loots: ", ":apple: Apple",true)
                        .addField("Characters: ","<:korokhi:1128494620607795220> Korok" ,true)
                        .setImage("https://media.tenor.com/9xByt1bJAIQAAAAC/skyward-sword-zelda.gif");
                break;
            }
            case 2:{//https://legendsofz.com/wp-content/uploads/2022/04/Kakariko-Village-Guide.png
                embedBuilder.setTitle("Zone: <:sheikah:1129244792396718110> Kakariko Village")
                        .setAuthor("ZGamingStudios")
                        .setColor(new Color(217,207,74))
                        .setThumbnail("https://cdn.wikimg.net/en/zeldawiki/images/c/ca/TotK_Impa_Artwork.png")
                        .setDescription("*After getting to Level 2 you can start your journey into Kakariko Village." +
                                "Now you have access to the* **Kakariko Shop** *and other features.*")
                        .addField("Requirements:","**Level:** 2",false)
                        .addField("Loots: ", ":apple: Apple",true)
                        .addField("Characters: ","<:korokhi:1128494620607795220> Korok" ,true)
                        .setImage("https://64.media.tumblr.com/210db6ed9076e127f5b66a8768dae607/1d66d864611ab5ac-f9/s540x810/01b9039310dccad47d8b6dc5755bb387018ce5ca.gifv");
                break;
            }
            case 3:{
                embedBuilder.setTitle("Zone: <:cascada:1129479584027529237> Faron")
                        .setAuthor("ZGamingStudios")
                        .setColor(new Color(2,96,18))
                        .setThumbnail("https://static.wikia.nocookie.net/zelda/images/0/05/Skull_Kid_%28Twilight_Princess%29.png")
                        .setDescription("*After reaching Level 5 and getting the materials needed for your adventure," +
                                "you now have access the Area of Faron. Where your mission will be fight the dungeons," +
                                "and get the materials to reach Eldin and Lanayru.*")
                        .addField("Requirements:","**Level:** 5\n**Mission:** Pot Mini-Game",false)
                        .addField("Loots: ", ":apple: Apple",true)
                        .addField("Characters: ","<:korokhi:1128494620607795220> Korok" ,true)
                        .setImage("https://i.imgur.com/RSWo0V8.jpg");
                //https://pa1.aminoapps.com/6376/8123eb37c0b6e269ba20ecdac5433061deff015c_00.gif
                break;
            }
            case 4:{//https://www.zeldadungeon.net/wiki/images/thumb/e/ef/Gor_Coron.png/300px-Gor_Coron.png
                embedBuilder.setTitle("Zone: :volcano: Eldin")
                        .setAuthor("ZGamingStudios")
                        .setColor(Color.RED)
                        .setThumbnail("https://static.wikia.nocookie.net/zelda/images/9/94/HWEC_-_Daruk_Artwork.png/revision/latest?cb=20200927042950&path-prefix=es")
                        .setDescription("*Uff, it's so hot here, I hope you have a good equipment for it." +
                                "After completing your tasks in Faron, you get the access to the Eldin Area. " +
                                "Here your mission is go to the Death Mountain and complete the dungeons." +
                                "For then, have access to Lanayru missions, " +
                                "where it is been rumored to be frozen the Zora Domain.*")
                        .addField("Requirements:","**Level:** 10\n**Mission:** Hidden Woods",false)
                        .addField("Loots: ", ":apple: Baked Apple",true)
                        .addField("Characters: ","<:korokhi:1128494620607795220> Korok\n" +
                                "<:goron:1129477790568304811> Goron" ,true)
                        .setImage("https://78.media.tumblr.com/f1c2988138efdf82bbeb5ff14bbe85af/tumblr_oon7g8C2SU1ulucluo1_500.gif");
                break;
            }
            case 5: {
                embedBuilder.setAuthor("ZGamingStudios")
                        .setTitle("Zone: :sweat_drops: Lanayru")
                        .setColor(Color.BLUE)
                        .setThumbnail("https://static.wikia.nocookie.net/zelda/images/3/3d/HWEC_-_Mipha_Artwork.png/revision/latest?cb=20200927042100&path-prefix=es")
                        .setDescription("*Welcome to Lanayru, here you can have access to the Zora's Domain. " +
                                "I hope you have your equipment to ascend through the waterfalls. " +
                                "Your mission is to find out what is to find out what have made the domain freeze, " +
                                "and help the Zora, and complete the dungeon.*")
                        .addField("Requirements:","**Level:** 15\n**Mission:** Death Mountain",false)
                        .addField("Loots: ", ":apple: Apple",true)
                        .addField("Characters: ","<:korokhi:1128494620607795220> Korok\n" +
                                "<:Zora:1129496828501557318> Zora" ,true)
                        .setImage("https://cdn.discordapp.com/attachments/1127661201975935028/1129495950528880831/opera_Tki02g5Yla.gif");
                break;
            }
            case 6:{//https://64.media.tumblr.com/84ba278b0c4516b4e4b5052ebd6bf430/tumblr_pjjhjdmG9t1y203eyo5_400.gifv
                embedBuilder.setAuthor("ZGamingStudios")
                        .setTitle("Zone: :sunny: Gerudo")
                        .setColor(new Color(165,162,2))
                        .setThumbnail("https://static.wikia.nocookie.net/p__/images/4/4c/HWAoC_Urbosa_Artwork.png/revision/latest?cb=20220821224342&path-prefix=protagonist")
                        .setDescription("*Damn this sun is too oppressive, if you don't want to faint, I hope you bring good clothes for this climate. " +
                                "In Gerudo, you got the mission to help Riju with a big problem in Gerudo City and complete the dungeon.*")
                        .addField("Requirements:","**Level:** 20\n**Mission:** Freezing Fish",false)
                        .addField("Loots: ", ":apple: Apple",true)
                        .addField("Characters: ","<:korokhi:1128494620607795220> Korok\n" +
                                "<:gerudo:1129500776574746694> Gerudo" ,true)
                        .setImage("https://static.wikia.nocookie.net/zelda_gamepedia_en/images/a/af/BotW_Gerudo_Desert.png/revision/latest?cb=20170113142044");
                break;
            }
            case 7:{
                embedBuilder.setAuthor("ZGamingStudios")
                        .setTitle("Zone: :snowflake: Hebra")
                        .setColor(Color.white)
                        .setThumbnail("https://static.wikia.nocookie.net/zelda/images/4/4f/HWEC_-_Revali_Artwork.png/revision/latest?cb=20200927043442&path-prefix=es")
                        .setDescription("*Ffff...it's so cold here. You'll good clothes to cover you and protect you from snow, and the low weather of this area." +
                                "In Hebra, were Rito live, you have the mission to help in the Rito Village, with a storm of snow, provoking a cold weather, " +
                                "that even Rito resist. Find Teba and complete the dungeon.*")
                        .addField("Requirements:","**Level:** 25\n**Mission:** Electric Damage",false)
                        .addField("Loots: ", ":apple: Frozen Apple",true)
                        .addField("Characters: ","<:korokhi:1128494620607795220> Korok\n" +
                                "<:rito:1129503834520162344> Rito" ,true)
                        .setImage("https://pa1.aminoapps.com/8677/e63b6234c30b578d1c4d55241e38e1ddc39bbf4dr1-609-338_hq.gif");
                break;
            }
            case 8:{//https://cdn.wikimg.net/en/zeldawiki/images/thumb/b/b9/OoT3D_Great_Deku_Tree_Model.png/320px-OoT3D_Great_Deku_Tree_Model.png
                embedBuilder.setAuthor("ZGamingStudios")
                        .setTitle("Zone: :leaves: Korok Forest")
                        .setColor(new Color(2,96,18))
                        .setThumbnail("https://cdn.wikimg.net/en/zeldawiki/images/thumb/9/98/TotK_Great_Deku_Tree_Artwork.png/970px-TotK_Great_Deku_Tree_Artwork.png?20230523143323")
                        .setDescription("*After showing to be prepared to be the Hero of Hyrule, " +
                                "Impa told you to talk with the Deku Tree in the Korok Forest, " +
                                "who would guide you to the Temple of Time, and get the Master Sword.*")
                        .addField("Requirements:","**Level:** 30\n**Mission:** ",false)
                        .addField("Loots: ", ":apple: Apple",true)
                        .addField("Characters: ","<:korokhi:1128494620607795220> Korok" ,true)
                        .setImage("https://64.media.tumblr.com/97abff7305c390eebaf5e0d6233ef642/731942ad3ec47c23-f7/s540x810/8b85984471d352ff2f4647f627735816ad4332bb.gif");
                        break;
            }
            case 9:{
                embedBuilder.setAuthor("ZGamingStudios")
                        .setTitle("Zone: :hourglass: Temple of Time")
                        .setColor(new Color(219,172,52))
                        .setThumbnail("https://cdn.wikimg.net/en/zeldawiki/images/thumb/d/df/TotK_Rauru_Artwork.png/240px-TotK_Rauru_Artwork.png")
                        .setDescription("*Now it's the time to show your skills, and complete the trials, and " +
                                "show you have the enough strength to posses the Master Sword.*")
                        .addField("Requirements:","**Level:** 35\n**Mission:** ",false)
                        .addField("Loots: ", ":apple: Frozen Apple",true)
                        .addField("Characters: ","<:korokhi:1128494620607795220> Korok" ,true)
                        .setImage("https://pa1.aminoapps.com/6603/f9680b7956d58dd21109d97f1c1c45abf73e1a5f_00.gif");
                break;
            }
            case 10:{
                embedBuilder.setAuthor("ZGamingStudios")
                        .setTitle("Zone: <:gloomhand:1130217575012368476> Depths")
                        .setColor(new Color(100,0,100))
                        .setThumbnail("https://www.zeldadungeon.net/wiki/images/thumb/5/51/Master_Kohga_-_HWAoC_key_art.png/400px-Master_Kohga_-_HWAoC_key_art.png")
                        .setDescription("*.*")
                        .addField("Requirements:","**Level:** 40\n**Mission:** ",false)
                        .addField("Loots: ", "",true)
                        .addField("Characters: ","<:korokhi:1128494620607795220> Korok" ,true)
                        .setImage("https://www.kotaku.com.au/wp-content/uploads/sites/3/2023/05/31/fe5d54a222017f4d8b800ed2a7b0204e.gif?q=65&w=1280");
                break;
            }
            case 11:{
                embedBuilder.setAuthor("ZGamingStudios")
                        .setTitle("Zone: :european_castle: Hyrule Castle")
                        .setColor(new Color(139,0,0))
                        .setThumbnail("https://static.wikia.nocookie.net/zelda_gamepedia_en/images/6/66/TotK_Ganondorf.png/revision/latest/scale-to-width-down/320?cb=20230513141802")
                        .setDescription("*.*")
                        .addField("Requirements:","**Level:** 60\n**Mission:** ",false)
                        .addField("Loots: ", "",true)
                        .addField("Characters: ","<:korokhi:1128494620607795220> Korok" ,true)
                        .setImage("https://pa1.aminoapps.com/6493/493d037b78f68b15921bbe96ce353208d98cb097_hq.gif");
                break;
            }
        }
        return embedBuilder;
    }
}
