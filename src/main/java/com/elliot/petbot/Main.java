package com.elliot.petbot;

import com.elliot.petbot.CommandListener;
import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.OnlineStatus;
import net.dv8tion.jda.api.requests.GatewayIntent;
import java.util.EnumSet;

public class Main {

	public static GeneralPet myPet;
	public static int setupState = 0;
	public static int pendingSpecies = 0;

	public static void main(String[] args) {
		String token = System.getenv("Discord_Token");
		if (token == null || token.isEmpty()) {
			System.err.println("FATAL: Discord_Token environment variable not found!");
			return;
		}
		EnumSet<GatewayIntent> intents = EnumSet.of(GatewayIntent.GUILD_MESSAGES, GatewayIntent.MESSAGE_CONTENT);
		JDABuilder builder = JDABuilder.createLight(token, intents);
		builder.addEventListeners(new CommandListener());
		builder.setStatus(OnlineStatus.ONLINE);
		try {
			JDA jda = builder.build();
			jda.awaitReady();

		} catch (InterruptedException e) {
			e.printStackTrace();
		}

	}
}