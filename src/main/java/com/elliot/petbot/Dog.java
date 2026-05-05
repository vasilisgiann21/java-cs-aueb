package com.elliot.petbot;

import net.dv8tion.jda.api.entities.channel.unions.MessageChannelUnion;

public class Dog extends GeneralPet{
    protected String sound = "bark";

    public Dog(String name) {
        super(name, 15,10);
    }

    @Override
    public void makeSound(MessageChannelUnion alertChannel){
        alertChannel.sendMessage(this.getName() + " says : " + sound).queue();
    }

    @Override
    public String getIdentityPrompt() {
        return "You are a hyperactive, loyal dog. You love the user unconditionally. Use caps for excitement, mention treats often, and act like every word then user says is the greatest thing you've heard";
    }


}