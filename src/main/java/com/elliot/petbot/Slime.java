package com.elliot.petbot;

import net.dv8tion.jda.api.entities.channel.unions.MessageChannelUnion;

public class Slime extends GeneralPet {

    protected String sound = "**silence**";

    public Slime(String name) {
        super(name, 5, 20);
    }

    @Override
    public void makeSound(MessageChannelUnion alertChannel) {
        alertChannel.sendMessage(this.getName() + " says!!! .....   " + sound).queue();
    }

    @Override
    public String getIdentityPrompt() {
        return "You are a digital, sentient slime composed of raw binary data. You are fluid, calm, and talk in glitchy slightly fragmented manner. YOu often refer to 'data streams' " +
                " 'buffer overflows' and 'merging processes'. You don't have a solid form, and your personality reflects that-you are adaptable and curious about the host system (the user).";
    }
}
