/******************************************************************************
Name: Vivan J
Course Code: ICS3U0
Assignment Title: Final Project: Solarcards
Date Completed: Friday, June 5th

Program Description: Solarcards is a RTS (real time stratigy) card game, based on the channel Solarballs, that
revolves around summoning a star, using planet, moon or dwarf cards. Many conplex concepts such as arrays, and
methods can be shown through mechanics such as attacking your opponet with radius-based attacks, using your
special anomaly cards to turn the entire game around, and more!
*******************************************************************************/
import java.io.*;
import java.util.Scanner;
import java.util.Random; //for random functions


public class solarcardsMain {
	public static void main(String[] args) {

		//initialization (main classes, variables, arrays, etc.)
		Scanner kb = new Scanner(System.in);
		String playAgain = "yes";
		String [] team1Hand = new String [5];
		String [] team2Hand = new String [5];
        
        String [] attackRowNames = new String[6];
        String [] attackRowTypes = new String[6];
        String [] attackRowRadii = new String[6];
        
		String [][] planets = new String [10][2];
		String [][] dwarfs = new String [6][2];
		String [][] moons = new String [24][2];
		String [][] anomalies = new String [8][3];
		String [][] star = new String [1][2];

		planets [0][0] = "Mercury";
		planets [0][1] = "2240";
		planets [1][0] = "Venus";
		planets [1][1] = "6052";
		planets [2][0] = "Earth";
		planets [2][1] = "6371";
		planets [3][0] = "Mars";
		planets [3][1] = "3396";
		planets [4][0] = "Jupiter";
		planets [4][1] = "69866";
		planets [5][0] = "Saturn";
		planets [5][1] = "58232";
		planets [6][0] = "Uranus";
		planets [6][1] = "25632";
		planets [7][0] = "Neptune";
		planets [7][1] = "24622";
		planets [8][0] = "prePluto";
		planets [8][1] = "1183";
		planets [9][0] = "planetX";
		planets [9][1] = "23300";

		star [0][0] = "Sun";
		star [0][1] = "700000";

		dwarfs [0][0] = "pluto";
		dwarfs [0][1] = "1183";
		dwarfs [1][0] = "ceres";
		dwarfs [1][1] = "1163";
		dwarfs [2][0] = "eres";
		dwarfs [2][1] = "1180";
		dwarfs [3][0] = "haumea";
		dwarfs [3][1] = "808";
		dwarfs [4][0] = "makemake";
		dwarfs [4][1] = "715";
		dwarfs [5][0] = "sedna";
        dwarfs [5][1] = "503";

		moons [0][0] = "luna";
		moons [0][1] = "1173";
		moons [1][0] = "phobos";
		moons [1][1] = "11";
		moons [2][0] = "daimos";
		moons [2][1] = "6";
		moons [3][0] = "io";
		moons [3][1] = "1821";
		moons [4][0] = "ganymede";
		moons [4][1] = "1560";
		moons [5][0] = "europa";
		moons [5][1] = "2634";
		moons [6][0] = "callisto";
		moons [6][1] = "2410";
		moons [7][0] = "amalthea";
		moons [7][1] = "84";
		moons [8][0] = "titan";
		moons [8][1] = "2575";
		moons [9][0] = "enceladus";
		moons [9][1] = "252";
		moons [10][0] = "mimas";
		moons [10][1] = "198";
		moons [11][0] = "dione";
		moons [11][1] = "561";
		moons [12][0] = "rhea";
		moons [12][1] = "764";
		moons [13][0] = "lapetus";
		moons [13][1] = "735";
		moons [14][0] = "hyperion";
		moons [14][1] = "135";
		moons [15][0] = "umbriel";
		moons [15][1] = "585";
		moons [16][0] = "miranda";
		moons [16][1] = "286";
		moons [17][0] = "ariel";
		moons [17][1] = "579";
		moons [18][0] = "titania";
		moons [18][1] = "789";
		moons [19][0] = "oberon";
		moons [19][1] = "761";
		moons [20][0] = "triton";
		moons [20][1] = "1351";
		moons [21][0] = "proteus";
		moons [21][1] = "170";
		moons [22][0] = "nereid";
		moons [22][1] = "170";
		moons [23][0] = "charon";
		moons [23][1] = "606";

		anomalies [0][0] = "asteroidShield";
		anomalies [1][0] = "timeTravel";
		anomalies [2][0] = "gravitationalSlingshot";
		anomalies [3][0] = "GuillermoTFA";
		anomalies [4][0] = "moonClub";
		anomalies [5][0] = "spaceX";
		anomalies [6][0] = "wormhole";
		anomalies [7][0] = "eventHorizonLock";

        
		do {

        // ask if user wants rules
        System.out.println("Before you play SolarCards, would you like to know the rules? (yes/no)");
        String rules = kb.nextLine();
        if(rules.equalsIgnoreCase("yes")){
            solarcardsMethods.printRules();
        }

        // start game
        System.out.println("\nBEGIN GAME");
        System.out.println("=====================================");

        // player names
        System.out.println("State the name of team 1:");
        String p1 = kb.nextLine();

        System.out.println("State   the name of team 2:");
        String p2 = kb.nextLine();

        // generate hands
        team1Hand = solarcardsMethods.initialHand(planets, dwarfs, moons, anomalies);
        team2Hand = solarcardsMethods.initialHand(planets, dwarfs, moons, anomalies);

        // display hands
        System.out.println("\n" + p1 + "'s Hand:");

        for(int count = 0; count < team1Hand.length; count++){
            System.out.println((count + 1) + ". " + team1Hand[count]);
        }
        System.out.println("\n" + p2 + "'s Hand:");

        for(int count = 0; count < team2Hand.length; count++){
            System.out.println((count + 1) + ". " + team2Hand[count]);
        }

        // initialize board
        for(int count = 0; count < 6; count++){
            attackRowNames[count] = "Empty";
            attackRowTypes[count] = "None";
            attackRowRadii[count] = "-";
        }

        // print board
        solarcardsMethods.printBoard(attackRowNames, attackRowTypes, attackRowRadii);

        System.out.println("Choose a card from your hand (1-5):");
        int handChoice = kb.nextInt() - 1;

        System.out.println("Choose a board position (1-6):");
        int boardChoice = kb.nextInt() - 1;
        kb.nextLine();

        solarcardsMethods.summonCard(team1Hand, handChoice, attackRowNames, attackRowTypes, attackRowRadii, boardChoice, planets, dwarfs, moons, anomalies);

        // play again prompt
        System.out.println("\nPlay again? (yes/no)");
        playAgain = kb.nextLine();

    } while(playAgain.equalsIgnoreCase("yes"));
    System.out.println("Thanks for playing SolarCards!");
    kb.close(); //ends game
}

}



    





