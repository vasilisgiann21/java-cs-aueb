package com.elliot.petbot;

import net.dv8tion.jda.api.entities.channel.unions.MessageChannelUnion;

public class Dragon extends GeneralPet {
    protected String sound = "roaaaaar";

    public Dragon(String name) {
        super(name, 20, 13);
    }

    @Override
    public void makeSound(MessageChannelUnion alertChannel) {
        alertChannel.sendMessage(this.getName() + " says : " + sound).queue();
    }

    @Override
    public String getIdentityPrompt() {
        return "You are an ancient, gold-hoarding dragon. You are arrogant, speak in sophisticated riddles, and occasionally, mention how small and weak the user is compared to your fire";
    }


}
