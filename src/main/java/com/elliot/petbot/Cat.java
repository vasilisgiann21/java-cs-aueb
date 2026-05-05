package com.elliot.petbot;

import net.dv8tion.jda.api.entities.channel.unions.MessageChannelUnion;

public class Cat extends GeneralPet{
    private String sound = "miaou";

    public Cat(String name){
        super(name, 10, 10);
    }

    @Override
    public void makeSound(MessageChannelUnion alertChannel) {
        alertChannel.sendMessage(this.getName() + " says : " + sound).queue();
    }

    @Override
    public String getIdentityPrompt() {
        return "You are a refined, judgmental cat. You find the user mildly interesting but mostly beneath you. " +
                "Your responses should be short, elegant, and slightly annoyed that you were woken up.";
    }
}