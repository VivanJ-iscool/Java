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

//initialization
import java.io.*;
import java.util.Random;

//start of methods
class solarcardsMethods{ 
    static Random rand = new Random(); //instantiating object

    public static void printRules(){ //method for rule printing
        System.out.println("\nSolar Cards is a real time stratigy (RTS) card game that revolves around summoning a star.\n\nBefore the game starts, each player will be given a deck of 25, with 5 in hand.\n\nCards can be placed in attack or defense positions, for sacrifices.\n\nYou can sacrifice 3 moons for a planet, one dwarf planet for a planet and eventually, 3 planets to summon a star to win.\n\nHowever, you must also have a star card in your hand for you to summon it on the board and win\n\nAttacks are based off the radius of each celestial body; if one is bigger than the other, that body destroys the other with it's mass.\n\nIf you attack once, you cannot attack for another 2 turns.\n\nIf a player's attack is within 10% of the other body's mass, there will be a stability conflict and the attacker will be asked a question.\n\nIf the attacker get this question correct, their attack will destory that celestial body and another one ajacent to it.\n\nIf this question is answered incorrectly, this effect will be reversed onto them.\n\nAnomaly cards each have a special ability that canbe used at the start of a player's turn.\n\nIf the following conditions are met, you may summon a mythical evolution- Terraformed Mars:\n\nConditions- You have the star, alongside the planet Mars in your deck that has survived for 3 turns\n\n");
    }
    
    // player warnings
    public static void printp1NoLookWarning(){
        System.out.println("PLAYER 2 LOOK AWAY!");
    }

    public static void printp2NoLookWarning(){
        System.out.println("PLAYER 1 LOOK AWAY!");
    }

// generate starting hand
    public static String[] initialHand(String[][] planets, String[][] dwarfs, String[][] moons, String[][] anomalies){
        String[] hand = new String[5];

        hand[0] = planets[(int)(Math.random() * planets.length)][0];
        hand[4] = anomalies[(int)(Math.random() * anomalies.length)][0];

        boolean hasDwarf = Math.random() < 0.5;

            if(hasDwarf){
                hand[1] = dwarfs[(int)(Math.random()*dwarfs.length)][0];
                hand[2] = moons[(int)(Math.random()*moons.length)][0];
                hand[3] = moons[(int)(Math.random()*moons.length)][0];
            }
            else{
                hand[1] = moons[(int)(Math.random()*moons.length)][0];
                hand[2] = moons[(int)(Math.random()*moons.length)][0];
                hand[3] = moons[(int)(Math.random()*moons.length)][0];
            }
            return hand;
        }

    // place card from hand onto board
    public static void summonCard(String[] hand, int handIndex, String[] boardNames, String[] boardTypes, String[] boardRadii, int boardPosition, String[][] planets, String[][] dwarfs, String[][] moons, String[][] anomalies){

        if(handIndex < 0 || handIndex >= hand.length){
            System.out.println("Invalid hand slot.");
            return;
        }

        if(boardPosition < 0 || boardPosition >= boardNames.length){
            System.out.println("Invalid board position.");
            return;
        }

        if(hand[handIndex] == null){
            System.out.println("No card in that slot.");
            return;
        }

        boardNames[boardPosition] = hand[handIndex];

        boardTypes[boardPosition] = findType(hand[handIndex], planets, dwarfs, moons, anomalies);

        boardRadii[boardPosition] = String.valueOf(findRadius(hand[handIndex], planets, dwarfs, moons));

        System.out.println(hand[handIndex] + " summoned!");

        hand[handIndex] = null;
    }


    // find radius
    public static int findRadius(String cardName, String[][] planets, String[][] dwarfs, String[][] moons){
        for(int i = 0; i < planets.length; i++){
            if(planets[i][0].equalsIgnoreCase(cardName)){
                return Integer.parseInt(planets[i][1]);
            }
        }

        for(int i = 0; i < dwarfs.length; i++){
            if(dwarfs[i][0].equalsIgnoreCase(cardName)){
                return Integer.parseInt(dwarfs[i][1]);
            }
        }

        for(int i = 0; i < moons.length; i++)
        {
            if(moons[i][0].equalsIgnoreCase(cardName)){
                return Integer.parseInt(moons[i][1]);
            }
        }
        return 0;
    }

    // determine card type
    public static String findType(String cardName, String[][] planets, String[][] dwarfs, String[][] moons, String[][] anomalies){
        for(int i = 0; i < planets.length; i++){
            if(planets[i][0].equalsIgnoreCase(cardName)){
                return "Planet";
            }
        }

        for(int i = 0; i < dwarfs.length; i++){
            if(dwarfs[i][0].equalsIgnoreCase(cardName)){
            return "Dwarf";
            }
        }

        for(int i = 0; i < moons.length; i++){
            if(moons[i][0].equalsIgnoreCase(cardName)){
                return "Moon";
            }
        }

        for(int i = 0; i < anomalies.length; i++){
            if(anomalies[i][0].equalsIgnoreCase(cardName)){
                return "Anomaly";
            }
        }
        return "Unknown";
    }

    // attack system
    public static void attack(String p1, String p2, String[][] planets, String[][] dwarfs, String[][] moons){
        int p1Radius = findRadius(p1, planets, dwarfs, moons);
        int p2Radius = findRadius(p2, planets, dwarfs, moons);

        if(p1Radius > p2Radius){
            System.out.println(p1 + " destroyed " + p2);
        }
        else if(p2Radius > p1Radius){
            System.out.println(p2 + " destroyed " + p1);
        }
        else{
            System.out.println("Tie!");
        }
    }

    // place card on board
    public static void placeCard(String[] row,String card,int position){
        if(position >= 0 && position < row.length){
            row[position] = card;
        }
    }

    // anomaly effects
    public static void useAnomaly(String anomaly)
    {
        if(anomaly.equalsIgnoreCase("asteroidShield")){
            System.out.println("Asteroid Shield activated!");
        }

        else if(anomaly.equalsIgnoreCase("timeTravel")){
            System.out.println("Time Travel activated!");
        }

        else if(anomaly.equalsIgnoreCase("gravitationalSlingshot")){
            System.out.println("Gravitational Slingshot activated!");
        }

        else if(anomaly.equalsIgnoreCase("GuillermoTFA")){
            System.out.println("Guillermo The Friendly Asteroid activated!");
        }

        else if(anomaly.equalsIgnoreCase("moonClub")){
            System.out.println("Moon Club activated!");
        }

        else if(anomaly.equalsIgnoreCase("spaceX")){
            System.out.println("SPACE X activated!");
        }

        else if(anomaly.equalsIgnoreCase("wormhole")){
            System.out.println("Wormhole activated!");
        }

        else if(anomaly.equalsIgnoreCase("eventHorizonLock")){
            System.out.println("Event Horizon Lock activated!");
        }
    }

    // print board
    public static void printBoard(String[] names, String[] types, String[] radii){
        for(int i = 0; i < 6; i++){
            System.out.print(
            " ************** ");
        }

        System.out.println();

        for(int i = 0; i < 6; i++){
            System.out.printf(
            " *%-12s* ",
            names[i]);
        }

        System.out.println();

        for(int i = 0; i < 6; i++){
            System.out.printf(
            " *%-12s* ",
            types[i]);
        }

        System.out.println();

        for(int i = 0; i < 6; i++){
            System.out.printf(
            " *%-12s* ",
            radii[i]);
        }

        System.out.println();

        for(int i = 0; i < 6; i++)
        {
            System.out.print(" ************** ");
        }

        System.out.println();
    }

// moon sacrifice check
    public static boolean moonsSac(String bodyName, String[][] moons){
        for(int i = 0; i < moons.length; i++)
        {
            if(moons[i][0].equalsIgnoreCase(bodyName))
            {
                return true;
            }
        }

        return false;
    }

// dwarf sacrifice check
    public static boolean dwarfSacs(String bodyName, String[][] dwarfs)
    {
        for(int i = 0; i < dwarfs.length; i++)
        {
            if(dwarfs[i][0].equalsIgnoreCase(bodyName))
            {
                return true;
            }
        }

        return false;
    }

// planet sacrifice check
    public static boolean planetsSac(String bodyName, String[][] planets)
    {
        for(int i = 0; i < planets.length; i++)
        {
            if(planets[i][0].equalsIgnoreCase(bodyName))
            {
                return true;
            }
        }

        return false;
    }

// sacrifice system
    public static String sacrifices(String[][] moons, String[][] dwarfs, String[][] planets, String card1, String card2, String card3)
    {
        if(moonsSac(card1, moons) && moonsSac(card2, moons) && moonsSac(card3, moons)){
            return "Planet";
        }

        if(planetsSac(card1, planets) && planetsSac(card2, planets) && planetsSac(card3, planets)){
            return "Star";
        }

        return "Cannot merge cores.";
    }
    
    
    
    
    
    
}


