package game;

import java.io.IOException;
import java.util.Scanner;

public class GameTracker {
		
	//TTS for winning 
	public static void winMessage(String playerName) {
		    int random = (int)(Math.random() * 5) + 1;

		    switch (random) {
		        case 1: speak(playerName + ", nice work you played well this round.", "Microsoft Zira Desktop"); break;
		        case 2: speak("Good job " + playerName + ", you’re improving steadily.", "Microsoft Zira Desktop"); break;
		        case 3: speak("Hey " + playerName + ", that was solid keep it up!", "Microsoft Zira Desktop"); break;
		        case 4: speak("Well done " + playerName + ", your aim is looking sharper.", "Microsoft Zira Desktop"); break;
		        case 5: speak("Great job " + playerName + ", you made a real impact on this match.", "Microsoft Zira Desktop"); break;
		   
		    }
		}
	//TTS for losing 
		public static void loseMessage(String playerName) {
		    int random = (int)(Math.random() * 5) + 1;

		    switch (random) {
		        case 1: speak(playerName + ", everyone loses sometimes. Youll get it next time.", "Microsoft Zira Desktop"); break;
		        case 2: speak("Not bad " + playerName + ", but dont get too comfortable yet.", "Microsoft Zira Desktop"); break;
		        case 3: speak(playerName + ", you could do better but at least you tried.", "Microsoft Zira Desktop"); break;
		        case 4: speak(playerName + ", that was sloppy. Step it up.", "Microsoft Zira Desktop"); break;
		     
		    }
		}
		// command for speaking 
		public static void speak(String text, String voicenames) {
	        // Escape single quotes in text
	        String escapedText = text.replace("'", "''");

	        // PowerShell
	        String cmd = "PowerShell -Command \"Add-Type -AssemblyName System.Speech; " +
	                     "$speak = New-Object System.Speech.Synthesis.SpeechSynthesizer; " +
	                     "$speak.SelectVoice('" + voicenames + "'); " +
	                     "$speak.Speak('" + escapedText + "');\"";

	        try {
	            Runtime.getRuntime().exec(cmd);
	        } catch (IOException e) {
	            e.printStackTrace();

	        }
		}
public static void main(String[] args) {
	Scanner user = new Scanner(System.in);
  	
	// Stuff that needs to be declared before loop 
	int playerCount;
	int cont ;
	int userInput = 99;
	boolean loop = true;
	int total = 0;
	int game = 0; // valorant is one ovewrwatch is 2
	// Array name
	String[] playerNames = new String[10];
  	//array to hold player stats
	// How the array works is by working in 10s to get info stored. Stored info will be of the following. 0 = kills, 1 = deaths, 2 = assist, 3 = dmg, 4 = healing, 5 = mitagation. Each player will have 10 values that can be
	//used at a time it starts at 10 and goes up to 20 and then 30 and so on. Using a 2d array it allows for more stats to be tracked that can be used later on
	double[] playerStats = new double[110];
	
	System.out.println("Welcome to the game tracker.");
	System.out.print("How many players are playing today (max of five):");
	playerCount = user.nextInt();
	user.nextLine();

	System.out.println("Who is playing today?");
	for (int i = 0; i < playerCount; i++) {
		System.out.print("Player " + (i + 1) + " name:");
		playerNames[i] = user.nextLine();
	
		
	}	
		
	System.out.print("Welcome " + playerNames[0] + " if you are playing valorant type 1 if you are playing Overwatch press 2:" );
	game = user.nextInt();
	System.out.print("Welcome " + playerNames[0] + ", to use the stat tracker use 1 to increase win and 2 to count a loss.:");

	while(loop) {
		userInput = user.nextInt();
		if (userInput == 0) { 
			loop = false; }
		if (userInput == 1) {
			total++;
	
		}
		// loss
		if (userInput == 2) {
    	 total++;
    
		}
		
		//gathering STATS
		if (userInput == 1 || userInput == 2) {
			
			for (int i = 0; i < playerCount; i++) { 
    		//kills
				System.out.print(playerNames[i] + " Kills:");
    		playerStats[(i + 1) * 10] = user.nextDouble() + playerStats[(i + 1) * 10] ;
    		// deaths
    		System.out.print(playerNames[i] + " deaths:");
    		playerStats[((i + 1) * 10) + 1] = user.nextDouble() + playerStats[((i + 1) * 10) + 1];
    		//assist
    		System.out.print(playerNames[i] + " assist:");
    		playerStats[((i + 1) * 10) + 2] = user.nextDouble() + playerStats[((i + 1) * 10) + 2];
    		//dmg
    	if (game == 2) {
    		System.out.print(playerNames[i] + " damage:");
    		 playerStats[((i + 1) * 10) + 3] = user.nextDouble() + playerStats[((i + 1) * 10) + 3];
    		// healing
    		 System.out.print(playerNames[i] + " healing:");
    		 playerStats[((i + 1) * 10) + 4] = user.nextDouble() + playerStats[((i + 1) * 10) + 4];
    		// mitigation
    		 System.out.print(playerNames[i] + " mitigation:");
    		 playerStats[((i + 1) * 10) + 5] = user.nextDouble() + playerStats[((i + 1) * 10) + 5] ;
    	}
    		if (userInput == 1) {
    			winMessage(playerNames[i]);
    		} else { loseMessage(playerNames[i]);}
			}
		//Outputting stats
		for (int i = 0; i < playerCount; i++) { 
			System.out.println("\n========================================");
			System.out.println("Player: " + playerNames[i]);
			System.out.println("========================================");

			System.out.printf("%-15s %10s %12s%n", "Stat", "Total", "Average");
			System.out.println("----------------------------------------");

			// kills
			System.out.printf("%-15s %10.0f %12.2f%n", 
			    "Kills", 
			    playerStats[(i + 1) * 10], 
			    (total > 0 ? playerStats[(i + 1) * 10] / total : 0)
			);

			// deaths
			System.out.printf("%-15s %10.0f %12.2f%n", 
			    "Deaths", 
			    playerStats[((i + 1) * 10) + 1], 
			    (total > 0 ? playerStats[((i + 1) * 10) + 1] / total : 0)
			);

			// assists
			System.out.printf("%-15s %10.0f %12.2f%n", 
			    "Assists", 
			    playerStats[((i + 1) * 10) + 2], 
			    (total > 0 ? playerStats[((i + 1) * 10) + 2] / total : 0)
			);

			if (game == 2) {
			    // damage
			    System.out.printf("%-15s %10.0f %12.2f%n", 
			        "Damage", 
			        playerStats[((i + 1) * 10) + 3], 
			        (total > 0 ? playerStats[((i + 1) * 10) + 3] / total : 0)
			    );

			    // healing
			    System.out.printf("%-15s %10.0f %12.2f%n", 
			        "Healing", 
			        playerStats[((i + 1) * 10) + 4], 
			        (total > 0 ? playerStats[((i + 1) * 10) + 4] / total : 0)
			    );

			    // mitigation
			    System.out.printf("%-15s %10.0f %12.2f%n", 
			        "Mitigation", 
			        playerStats[((i + 1) * 10) + 5], 
			        (total > 0 ? playerStats[((i + 1) * 10) + 5] / total : 0)
			    );
			}
			
			System.out.println("========================================\n");
			if (i != playerCount - 1) {
				System.out.println("press 1 for the next player");
			cont = user.nextInt();
			}

		}
		}
				
		// points leaderboard 
		if (userInput == 3) {
		if (game == 1) {
			Score scores = new Score(playerNames, playerStats, playerCount);
			scores.printLeaderboard();}
				
				
		if (game == 2) {
			ScoreOverwatch scores = new ScoreOverwatch(playerNames, playerStats, playerCount);
		scores.printLeaderboard(); }
		}
		System.out.println("Controls 1 = win, 2 = loss, 3 = Leaderboard, or 0 to end the program.");
		
			
		}
	}
}

