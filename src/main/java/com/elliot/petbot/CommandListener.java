package com.elliot.petbot;

import net.dv8tion.jda.api.entities.Message;
import net.dv8tion.jda.api.entities.User;
import net.dv8tion.jda.api.entities.channel.unions.MessageChannelUnion;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;

public class CommandListener extends ListenerAdapter {

    @Override
    public void onMessageReceived(MessageReceivedEvent event) {
        User author = event.getAuthor();
        if (author.isBot()) {
            return;
        }

        if (Main.myPet != null && Main.myPet.getIsAlive()){
            Main.myPet.play();
        }

        MessageChannelUnion channel = event.getChannel();
        Message message = event.getMessage();


        if (Main.setupState == 0 && message.getContentRaw().equals("!start")){
            channel.sendMessage("Welcome User").queue();
            channel.sendMessage("I am your personal pet, and assistant").queue();
            channel.sendMessage("Choose your daemon:\n1. Dog\n2. Cat\n3. Dragon \n4. Slime \nEnter the integer number of your pet.").queue();
            Main.setupState = 1;
            return;
        }else if (Main.setupState == 1){
            try {
                Main.pendingSpecies = Integer.parseInt(message.getContentRaw());

                if (Main.pendingSpecies >= 1 && Main.pendingSpecies <= 4) {
                    channel.sendMessage("Species selection successful. Enter the name of your pet !").queue();
                    Main.setupState = 2;
                } else {
                    channel.sendMessage("Species selection failed. Please type 1, 2, 3 or 4 !").queue();
                }

            }catch (NumberFormatException e){
                channel.sendMessage("Error: Input must be an integer!").queue();
                }
            return;
            }else if (Main.setupState == 2 ){
            if (Main.pendingSpecies == 1 ){
                Main.myPet =  new Dog(message.getContentRaw());
            }else if(Main.pendingSpecies == 2){
                Main.myPet =  new Cat(message.getContentRaw());
            }else if (Main.pendingSpecies == 3){
                Main.myPet =  new Dragon(message.getContentRaw());
            }else if (Main.pendingSpecies == 4){
                Main.myPet = new Slime(message.getContentRaw());
            }

            Main.myPet.startHeartbeat(channel);
            channel.sendMessage("Daemon '" + Main.myPet.getName() + "' is online and breathing.").queue();
            Main.setupState = 3;
            return;
        }else if (Main.setupState == 3){
            if (message.getContentRaw().equals("!ping")){
                channel.sendMessage("Pong!").queue();
            }else if (message.getContentRaw().equals("!feed")) {
                Main.myPet.feed();
                channel.sendMessage("You fed " + Main.myPet.getName()).queue();
            }else if  (message.getContentRaw().equals("!play")) {
                Main.myPet.play();
                channel.sendMessage("Your pet " + Main.myPet.getName() + " just got happier.").queue();
            }else if (message.getContentRaw().equals("!status")) {
                channel.sendMessage(Main.myPet.checkStatus()).queue();
            }else if (message.getContentRaw().equals("!sound")) {
                Main.myPet.makeSound(channel);
            }else if (message.getContentRaw().equals("!chat")) {
                OllamaClient.wipeMemory(Main.myPet.getIdentityPrompt());
                channel.sendMessage("You are now in chat!").queue();
                Main.setupState = 4;
            }else if (message.getContentRaw().equals("!stop")) {
                channel.sendMessage("Your chat with " + Main.myPet.getName() + " stopped").queue();
                OllamaClient.wipeMemory();
                Main.setupState = 3;
            }else if (message.getContentRaw().equals("!help")) {
                channel.sendMessage("**COMMANDS:**\n" +
                        "**!feed:** Increases the hunger status.\n" +
                        "**!play:** Increases the happiness status.\n" +
                        "**!sound:** Shows the sound every species is making.\n" +
                        "**!status:** Check your pet's current levels.\n" +
                        "**!chat:** Enables the chat with the LLM.\n" +
                        "**!stop:** Stops your chat with the LLM.\n" +
                        "**!ping**  Responds with Pong.").queue();
            }
        }else if (Main.setupState == 4){
            String userInput  = message.getContentRaw();

            if (userInput.equals("!stop")){
                channel.sendMessage("Neural link severed. Returning to standard mode !").queue();
                Main.setupState = 3;
                return;
            }

            channel.sendTyping().queue();

            java.util.concurrent.CompletableFuture.supplyAsync(() -> {
                return OllamaClient.sendPrompt(userInput);
            }).thenAccept(response -> {
                channel.sendMessage(response).queue();
            });
        }
    }
}
