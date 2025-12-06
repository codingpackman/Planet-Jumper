package PlanetJumper;

import java.io.*;
import java.util.Scanner;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import javax.swing.*;
import java.util.Random;
import java.awt.geom.AffineTransform;

/* MyPanel.java
 * Planet Jumper Game
 * Ethan Packer
 * ICS3UE
 * Jun/07/2023
 */

//CONTROLS
//To move Left Press "a"
//To move Right Press "d"
//To Jump press "w"
//To Attack press "m"

//Sources
//https://www.youtube.com/watch?v=zCiMlbu1-aQ: Found an insanely easy way to rotate images using the graphics at the end of the video
//https://www.youtube.com/watch?v=Kmgo00avvEw&t=15759s: Mainly used this one to build the JPanel and JFrame
//https://www.geeksforgeeks.org/java-atan-method-examples/: It took me a long time to get Math.atan working and this site helped out
//Daniel was the one who helped me get ImageIcon working
//Beself tried to help me use bufferedImage, but I ended up no needing it
//Everything else in this project was either learned from your classroom videos or the textbook
//Also would like to credit Ms.Chang for teaching me all this tri math this year I used in this project

public class MyPanel  extends JPanel implements ActionListener, KeyListener{

    /**
	 * Puts the JPanel on the JFrame
	 */
	private static final long serialVersionUID = 1L;
	final int BULLET_SPEED = 5; //the amount of pixels the bullet moves
    final int ENEMY_STARTING_HEALTH = 2; //the health the enemies start with
    final int ENEMY_ATTACK_TIME = 400; //the time in frames it takes for the enemy to attack you
    final double ENEMY_ATTACK_DIST = 2000; //the distance in pixels away the enemy is before it attack you
    Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    final double PANEL_WIDTH = screenSize.getWidth(); //Sets the panels width to your screens size
    final double PANEL_HEIGHT = screenSize.getHeight(); //Sets the Panels Height to your screen size
    Timer time;
    boolean hasName = false; //tells the game when the player has chosen a name
    String name = "null"; //stores the players name
    Random r = new Random();
    int controlTimer = 2000; //the time that the controls are displayed on screen
    int score = 0; //the players score throughout the game
    int enemyRadius = 50; //the radius of the enemies
    int EnemyPlanetCounter = 0; //counter variable for the total amount of enemies per planet
    int planetEnemyNum = 0; //counter variable for the total amount of enemies
    double rotationAngle = 0; //the angle of the game when the game is rotating
    double change = 0; //variable used to perform final calculations
    int counter = 0; //counter variable for initializing the bullets
    boolean lost = false; //tells the game if you have died
    boolean rotating = false; //tells the game if the game is rotating
    boolean last = false; //tells the game if the rotation has finished
    boolean left = false; //tells the game if the player is moving left
    boolean right = false; //tells the game if the player is moving right
    boolean jump = false; //tells the game the player is jumping or falling
    double jumpMulti = 0; //the multiplier in pixels of how much the player is moving up or down per frame
    double jumpHeight = 13; //the max height per frame the player can reach before they start falling
    double gameAngle = 0; //the games angle as you move left and right
    final int MIN_DIST = 200; //the minimum distance that planets can spawn between each other
    final int MAX_DIST = 400; //the maximum distance that planets can spawn between each other
    final int MAX_PLANET_RADIUS = 700; //the maximum planet radius
    final int MIN_PLANET_RADIUS = 100; //the minimum planet radius
    int spawnFrom = 0; //gets the planet that a new planet will spawn from
    int spawnDist = 0; //stores the distance between a spawning planet and the planet it spawned from
    int spawnAngle = 0; //stores the angle that a spawning planet has from the planet it spawned from
    int spawnQuadrant = 0; //when performing cast rule you need to know what quadrant the spawning planet is in
    double planetDist = 0; //the planets distance form the plane the player is on
    double playerHealth = 166; //the length of the health bar
    int legalPass = 0; //counter variable to check if spawning planets are not overlapping
    int planetOn = 0; //this integer represents the planet the player is currently on, the player starts on planet zero
    boolean legalPlanet = false; //breaks a while loop if the spawning planet is legal
    int bulletAmount = 0; //keeps the amount of bullets in the game
    int bulletRadius = 25; //the bullets radius
    double bulletPlanetDist = 0; //the distance between a bullet and a planet
    int attackCoolDown = 0; //the players attack cool down
    double swipeX = 0; //the x coordinate of the attack image
    double swipeY = 0; //the y coordinate of the attack image
    boolean attack = false; //tells the game if you are attacking
    boolean damaged = false; //tells the game if you have hit an enemy while attacking
    int lastMove = 0; //tells the game the last direction you moved, left or right
    double playerX; //the players x coordinate
    double playerY; //the players y coordinate


    ArrayList<Image> planets = new ArrayList<Image>(); //this list stores the image of each planet
    ArrayList<Image> enemy = new ArrayList<Image>(); //this list stores the image of each enemy
    ArrayList<Image> bullet = new ArrayList<Image>(); //this list stores the image of each bullet

    static int planetTotal = 50; //the total planets generated in the game
    static int[] planetRadius = new int[planetTotal]; //This list stores the radius of every planet

    static double[] planetX = new double[planetTotal]; //This list stores the X coordinate of every planet
    static double[] planetY = new double[planetTotal]; //This list stores the Y coordinate of every planet
    static double[] planetAngle = new double[planetTotal]; //This list stores the starting angles of each planet
    static double[] onPlanetDist = new double[planetTotal]; //This list stores the distance between each planet from the onPlanet
    static double[] playerPlanetAngle = new double[planetTotal]; //This list stores the angle between each planet and the player
    static double[] playerPlanetDist =  new double[planetTotal]; //This list stores the distance between each planet and the player
    static int[] planetEnemies = new int[planetTotal]; //This list stores the amount of enemies on each planet
    static double[] planetRotation = new double[planetTotal]; //This list stores the rotation of each planet
    

    static double[] enemyX = new double[10000]; //This list stores the X coordinate of every planet
    static double[] enemyY = new double[10000]; //This list stores the Y coordinate of every planet
    static double[] enemyAngle = new double[10000]; //This list stores the starting angles of each planet
    static double[] enemyPlanetOn = new double[10000]; //This list stores the planet that each enemy is on
    static double[] enemyPlayerDist = new double[10000]; //This list stores the distance between the enemy and the player
    static double[] enemyHealth = new double[10000]; //This list stores the distance between the enemy and the player
    static double[] enemyAttackTimer = new double[10000]; //This list stores the time until the enemy will attack

    static double[] bulletX = new double[10000]; //This list stores the X coordinate of every bullet
    static double[] bulletY = new double[10000]; //This list stores the Y coordinate of every bullet
    static double[] bulletAngle = new double[10000]; //This list stores the starting angles of each bullet
    static double[] bulletPlayerAngle = new double[10000]; //This list stores the angle between the bullet and the player
    static double[] bulletOnPlanetAngle = new double[10000]; //This list stores the angle between the bullet and the planet the player is on
    static double[] bulletPlayerDist = new double[10000]; //This list stores the distance between the bullet and the player
    static double[] bulletOnPlanetDist = new double[10000]; //This list stores the distance between the bullet and the planet the players on
    static int[] bulletTime = new int[10000]; //This list store the amount of time until the bullet will explode on its own
    static boolean[] isBulletIndex = new boolean[10000]; //This tells you if there is a bullet in each index

    Image background;
    Image player;
    Image healthBar;
    Image redBar;
    Image gameOver;
    Image swordSlash;
    JLabel playerScore;
    JTextField playerName;


    /**
     * returns the angle between one point and another
     * pre: planetMovingX - centerX != 0 since a math error will occur from dividing 0
     * post: returns an angle between 0 and 360 degrees
     */
    public static double getAngle(double planetMovingX, double planetMovingY, double centerX, double centerY) {
        double xDistance = planetMovingX - centerX; //calculates the distance between the two planets in the x-axis
        double yDistance = planetMovingY - centerY; //calculates the distance between the two planets in the y-axis
        double planetReferenceAngle = Math.abs(Math.toDegrees(Math.atan(yDistance / xDistance))); //calculates the reference angle using inverse tangent
        if (xDistance == 0 && yDistance > 0) { //if one of the distance doubles add up to 0 a specific number will be returned
            return (90);
        } else if (xDistance == 0 && yDistance < 0) {
            return (270);
        } else if (xDistance > 0 && yDistance == 0) {
            return (0);
        } else if (xDistance < 0 && yDistance == 0) {
            return (180);
        } else if(xDistance > 0 && yDistance > 0){ //determines while quadrant the planet is in and adds the according degrees
            return(planetReferenceAngle);
        } else if(xDistance < 0 && yDistance > 0){
            return(180 - planetReferenceAngle);
        } else if(xDistance < 0 && yDistance < 0){
            return(180 + planetReferenceAngle);
        } else {
            return(360 - planetReferenceAngle);
        }
    }
    /**
     * returns the X value from an X value an angle and the distance from the centerX value and the angle
     * pre: nothing
     * post: returns the X value using its angle and the games angles
     */
    public static double getXCord(double center, double gameAngle, double planetAngle, double planetDist) {
        double angle = gameAngle + planetAngle;
        return (center + Math.cos(Math.toRadians(angle)) * planetDist); //the planets X position is calculated like you would calculate the X value on a unit circle using cosine
    }

    /**
     * returns the Y value from an Y value an angle and the distance from the centerY value and the angle
     * pre: nothing
     * post: returns the Y value using its angle and the games angles
     */
    public static double getYCord(double center, double gameAngle, double planetAngle, double planetDist) {
        double angle = gameAngle + planetAngle;
        return (center + Math.sin(Math.toRadians(angle)) * planetDist); // the planet Y is also calculated like the Y value in a unit circle using Sin
    }

    int highscored = 0;
    static String[] highscores = new String[1000];
    int flag = 0;
    @SuppressWarnings("resource")
	MyPanel() {
        this.setPreferredSize(new Dimension( (int) PANEL_WIDTH, (int) PANEL_HEIGHT)); //sets the dimension of the screen if you turn off full screen

        time = new Timer(10, this);
        time.start(); //starts the repeating timer

        this.setFocusable(true); //used with the draw method
        this.requestFocusInWindow(); //used with the draw method
        this.addKeyListener(this);

        File textFile = new File("Highscores.txt");
//        File textFIle = new File(getClass().getClassLoader().getRe);
        if(textFile.exists()) {
            System.out.println("True");
        } else {
            System.out.println("False");
            try {
				textFile.createNewFile();
				System.out.println("here");
			} catch (IOException e) {
				// TODO Auto-generated catch block
				System.out.println("bere");
				e.printStackTrace();
			}
        }
        Scanner input = null;
        try {
            input = new Scanner(textFile);
        }catch (IOException e) {
            throw new RuntimeException(e);
        }

        while(input.hasNextLine()){
            highscores[flag] = input.nextLine();
            highscored += 1;
            flag++;
        }


        for(int i = 0; i < 1000 ; i++) {
            isBulletIndex[i] = false;
            bullet.add(new ImageIcon(getClass().getClassLoader().getResource("bullet.png")).getImage());
        }

        planetRadius[0] = 150; //I set the attributes of the starting planet, planet zero to be constant every game unlike every other planet
        planetX[0] = PANEL_WIDTH / 2;
        planetY[0] =  PANEL_HEIGHT * 0.75;
        planetAngle[0] = 0;

        playerX = PANEL_WIDTH / 2;
        playerY = PANEL_HEIGHT * 0.75 - planetRadius[0] - 50;

        background = new ImageIcon(getClass().getClassLoader().getResource("spaceBackground.jpg")).getImage(); //creates the background image of the game

        player = new ImageIcon(getClass().getClassLoader().getResource("player.png")).getImage(); //gets the image for the player
        healthBar = new ImageIcon(getClass().getClassLoader().getResource("healthBar.png")).getImage(); //get the image for the health bar outline
        redBar = new ImageIcon(getClass().getClassLoader().getResource("red.jpg")).getImage();
        gameOver = new ImageIcon(getClass().getClassLoader().getResource("gameOver.jpg")).getImage();
        swordSlash = new ImageIcon(getClass().getClassLoader().getResource("swordSlash.png")).getImage();


        for(int i = 0; i < planetTotal; i++) {
            if(r.nextInt(2) == 1){ //randomly picks one of two images as the planets sprite
                planets.add(new ImageIcon(getClass().getClassLoader().getResource("planetOne.png")).getImage()); //planet one is a baron brown planet
            } else {
                planets.add(new ImageIcon(getClass().getClassLoader().getResource("planetTwo.png")).getImage()); //planet two is an ice cool planet
            }
            if(i != 0) { //skips i when it equals 0 because the starting planet zero was defined above
                planetRadius[i] = r.nextInt(MAX_PLANET_RADIUS - MIN_PLANET_RADIUS) + MIN_PLANET_RADIUS; //gets a random radius for each planet from 50 to 500spawnFrom = r.nextInt(i);

                while(true){ //if the newly summoned planet is overlapping another planet this loop while repeat, if else it will break

                    spawnFrom = r.nextInt(i); //the spawnFrom variable will randomly pick a generated planet and a new planet will then be spawned around it from the code below

                    for(int g = 0; g < 10; g++){ //will try ten times to generate a non overlapping planet and if not will repeat the while loop picking a new planet
                        spawnDist = MIN_DIST + planetRadius[i] + r.nextInt(MAX_DIST) + planetRadius[spawnFrom]; //will spawn the new planet this far from the planet its spawning from
                        spawnAngle = r.nextInt(360); //the angle the planet will spawn at will be between 0 and 89
                        spawnQuadrant = r.nextInt(4); //determines what quadrant around the spawn planet the new planet will be in

                        planetX[i] = planetX[spawnFrom] + Math.cos(Math.toRadians(spawnAngle)) * spawnDist; //the planets X position is calculated like you would calculate the X value on a unit circle using cosine

                        planetY[i] = planetY[spawnFrom] + Math.sin(Math.toRadians(spawnAngle)) * spawnDist; // the planet Y is also calculated like the Y value in a unit circle using Sine

                        for(int j = 0; j < i; j++){ //checks every spawned planet to see if you overlap
                            planetDist = Math.sqrt(Math.pow(planetX[i] - planetX[j],2) + Math.pow(planetY[i] - planetY[j],2)); //use pathogens theorem to calculate the distance between the two planets

//                            System.out.print(planetDist - planetRadius[i] - planetRadius[j] + " " + planetDist + " " + planetX[i] + " " + planetX[j] + " " + planetY[i] + " " + planetY[j]);
//                            System.out.println(" " + legalPass);
                            if(planetDist - planetRadius[i] - planetRadius[j] > MIN_DIST){ //if the planets minus there radii are within 200 units from each other it is to close and this process will be repeated
                                legalPass += 1; //if the planet checked is not within 250 units the flag increases by one
//                                System.out.println(planetDist - planetRadius[i] - planetRadius[j] + " yes");
                            }
                        }
//                        System.out.println("round");
                        if(legalPass == i){ //if i planets or all spawned planets are not 250 units from any other planet they are legal and will be spawned
                            legalPlanet = true; //if the planet is father that 250 units away from every other planet this will repeat with the next generated planet
//                            System.out.println("pass " + planetX[i] + " " + planetY[i] + " " + spawnDist + " " + spawnAngle + " " + spawnQuadrant);
                            legalPass = 0;
                            break;
                        }

                        legalPass = 0;
                    }
                    if(legalPlanet){ //breaks the while loop if the planet it legal and not within the minimum distance from the other planets
                        legalPlanet = false;
                        break;
                    }
                }

                planetAngle[i] = getAngle(planetX[i], planetY[i], planetX[planetOn], planetY[planetOn]); //takes in the starting planet and the planet generating and then returns the planets angle
                playerPlanetAngle[i] = getAngle(planetX[i], planetY[i], playerX, playerY);

                onPlanetDist[i] = Math.sqrt(Math.pow(planetX[i] - planetX[planetOn],2) + Math.pow(planetY[i] - planetY[planetOn],2)); //uses pythagorean theorem to find the distance from each planet to the planet you are on
                playerPlanetDist[i] = Math.sqrt(Math.pow(planetX[i] - playerX,2) + Math.pow(planetY[i] - (playerY),2)); //uses pythagorean theorem to find the distance from each planet to the player

                if(planetRadius[i] < 300) { //If the planet is less than 300 pixels in radius it gets one enemy
                    planetEnemies[i] = 1;
                } else {
                    planetEnemies[i] = planetRadius[i] / 150; //if the planet is bigger than 300 pixels in radius the amount of enemies increases by 1 for every 150 pixels
                }

                for(int g = 0; g < planetEnemies[i]; g++) { //runs the for loop for the amount of enemies that are on each planet
                    enemy.add(new ImageIcon(getClass().getClassLoader().getResource("turretEnemy.png")).getImage()); //gets the image for this enemy
                    enemyPlanetOn[g + planetEnemyNum] = i; //tells the list what planet the enemy is on
                    enemyHealth[g + planetEnemyNum] = ENEMY_STARTING_HEALTH; //sets the enemy starting health right now it is set to 2
                    enemyAttackTimer[g + planetEnemyNum] = ENEMY_ATTACK_TIME; //Set the amount of frames until the enemy can attack right now it is set to 500 frames or 5 seconds
                    enemyAngle[g + planetEnemyNum] = r.nextInt(360); //gets the angle that the enemy is from the planet it is on
                    enemyX[g + planetEnemyNum] = getXCord(planetX[i],0 ,enemyAngle[g + planetEnemyNum],planetRadius[i] + enemyRadius);
                    enemyY[g + planetEnemyNum] = getYCord(planetY[i],0 ,enemyAngle[g + planetEnemyNum],planetRadius[i] + enemyRadius);
                    enemyPlayerDist[g + planetEnemyNum] = Math.sqrt(Math.pow(playerX - enemyX[g + planetEnemyNum], 2) + Math.pow(playerY - enemyY[g + planetEnemyNum], 2));
                    EnemyPlanetCounter += 1;
                }
                planetEnemyNum += EnemyPlanetCounter;
                EnemyPlanetCounter = 0;
            }
        }
        planetEnemyNum = 0;
        for(int i = 0; i < planetTotal; i++) {
        	planetRotation[i] = planetAngle[i];
        }
        
    }

    public void paintComponent(Graphics g){
        super.paintComponent(g);
        draw(g);
    }


    public void draw(Graphics g) {

        Graphics2D g2D = (Graphics2D) g;
        AffineTransform reset = g2D.getTransform();

        g2D.drawImage(background, -300, -300, 3000, 2000, null); //draws the background image
        g2D.drawImage(player, (int) (playerX - 50), (int) (PANEL_HEIGHT * 0.75 - planetRadius[0] - 100), 100, 120, null); //draws the player in the middle of your screen and slightly lower aligned to your screen size

        if (!rotating) { //makes sure the game isn't rotating to a new planet
            if (jump) { //makes sure you are jumping
                for (int i = 0; i < planetTotal; i++) {
                    planetY[i] += jumpMulti; //the planets and bullets around the player move downwards if the player is jumping
                }
                for(int i = 0; i < bulletAmount; i++) {
                    bulletY[i] += jumpMulti;
                }
                jumpMulti -= 0.25; //if the player is jumping upwards its jumping multiplier will decrease until it gets to zero
                if (jumpMulti == 0) {
                    jump = false; //the player will start falling now
                }
            }
            if (!jump && planetY[planetOn] + 1 > PANEL_HEIGHT * 0.75 - planetRadius[0] + planetRadius[planetOn]) { //checks if you are in the air and falling
                for (int i = 0; i < planetTotal; i++) {
                    planetY[i] -= jumpMulti; //the planets get closer to the player and y values decrease as the player falls back to the ground
                }
                for(int i = 0; i < bulletAmount; i++) {
                    bulletY[i] -= jumpMulti;
                }
                jumpMulti += 0.25; //the rate at which the player falls to the ground increases every time

                if (planetY[planetOn] - jumpMulti < PANEL_HEIGHT * 0.75 - planetRadius[0] + planetRadius[planetOn]) { //if the player is very close to the planets the player will stop falling
                    double change = planetY[planetOn] - (PANEL_HEIGHT * 0.75 - planetRadius[0] + planetRadius[planetOn]); //all the planets y coordinates will change so that the planet the player is on center is the same distance from the player as its radius
                    for (int i = 0; i < planetTotal; i++) {
                        planetY[i] -= change;
                    }
                    for(int i = 0; i < bulletAmount; i++) {
                        bulletY[i] -= change;
                    }
                }
            }
        }

        for (int i = 0; i < planetTotal; i++) {
            if (!rotating) {
                planetX[i] = getXCord(planetX[planetOn], gameAngle, planetAngle[i], onPlanetDist[i]); //gets the planets x and y cords
                planetY[i] = getYCord(planetY[planetOn], gameAngle, planetAngle[i], onPlanetDist[i]);
                g2D.rotate(Math.toRadians(planetRotation[i] + gameAngle), planetX[i], planetY[i]); //rotates the graphic centered around the drawn planet so the planet is rotated to its planet angle
                g2D.drawImage(planets.get(i), (int) planetX[i] - planetRadius[i], (int) planetY[i] - planetRadius[i], planetRadius[i] * 2, planetRadius[i] * 2, null); //draws each planet to their coordinates and the planet radius is subtracted from the planets draw x and y values because the planetX and Y are the planets center coordinates and the drawImage draws images from the top left
                g2D.setTransform(reset); //resets the graphics angle so new drawn planets are not affected by the old planets rotations

                for (int j = 0; j < planetEnemies[i]; j++) {
                    if(enemyHealth[j + planetEnemyNum] == 0){ //if the enemy is at zero health it is drawn off the screen, so it is not seen
                        enemyX[j + planetEnemyNum] = 100000;
                        enemyY[j + planetEnemyNum] = 100000;
                    } else { //if the enemy is not dead get its x and y coordinates
                        enemyX[j + planetEnemyNum] = getXCord(planetX[i], gameAngle, enemyAngle[j + planetEnemyNum], planetRadius[i] + enemyRadius);
                        enemyY[j + planetEnemyNum] = getYCord(planetY[i], gameAngle, enemyAngle[j + planetEnemyNum], planetRadius[i] + enemyRadius);
                    }
                    g2D.rotate(Math.toRadians(gameAngle + enemyAngle[j + planetEnemyNum] + 90), enemyX[j + planetEnemyNum], enemyY[j + planetEnemyNum]); //rotate the graphic to the enemies rotation around the planet its on
                    g2D.drawImage(enemy.get(j + planetEnemyNum), (int) enemyX[j + planetEnemyNum] - enemyRadius, (int) enemyY[j + planetEnemyNum] - enemyRadius, enemyRadius * 2, enemyRadius * 2, null); //draws the enemy on the panel
                    g2D.setTransform(reset); //resets the rotation of the graphics
                    EnemyPlanetCounter += 1;
                }
                planetEnemyNum += EnemyPlanetCounter;
                EnemyPlanetCounter = 0;

            } else { //if the player is closer to another planet then the planet he is on then all the planets will start to rotate and will be drawn differently
                planetX[i] = getXCord(playerX, 0, playerPlanetAngle[i], playerPlanetDist[i]); //the planets x and y cords are gotten using its distance from the player instead of the planet they are on as the planets are rotating around the player
                planetY[i] = getYCord(playerY, 0, playerPlanetAngle[i], playerPlanetDist[i]);
                g2D.rotate(Math.toRadians(planetRotation[i] + rotationAngle), planetX[i], planetY[i]);
                g2D.drawImage(planets.get(i), (int) planetX[i] - planetRadius[i], (int) planetY[i] - planetRadius[i], planetRadius[i] * 2, planetRadius[i] * 2, null); //draws each planet to their coordinates
                g2D.setTransform(reset);

                for (int j = 0; j < planetEnemies[i]; j++) {
                    if(enemyHealth[j + planetEnemyNum] == 0) { //still doesn't draw the dead enemies
                        enemyX[j + planetEnemyNum] = 100000;
                        enemyY[j + planetEnemyNum] = 100000;
                    } else {
                        enemyX[j + planetEnemyNum] = getXCord(planetX[i], rotationAngle, enemyAngle[j + planetEnemyNum], planetRadius[i] + enemyRadius); //the enemies x and y cords are still obtained from there angle around the planet there on
                        enemyY[j + planetEnemyNum] = getYCord(planetY[i], rotationAngle, enemyAngle[j + planetEnemyNum], planetRadius[i] + enemyRadius); //but now the rotationAngle double will add the angle, so it seems it is rotation around the player and not around the planet
                    }
                    g2D.rotate(Math.toRadians(rotationAngle + enemyAngle[j + planetEnemyNum] + 90), enemyX[j + planetEnemyNum], enemyY[j + planetEnemyNum]);
                    g2D.drawImage(enemy.get(j + planetEnemyNum), (int) enemyX[j + planetEnemyNum] - enemyRadius, (int) enemyY[j + planetEnemyNum] - enemyRadius, enemyRadius * 2, enemyRadius * 2, null); //draws each enemy to there x, y cord-antes
                    g2D.setTransform(reset);
                    EnemyPlanetCounter += 1;
                }
                planetEnemyNum += EnemyPlanetCounter;
                EnemyPlanetCounter = 0;
            }
        }
        planetEnemyNum = 0;
        if(!rotating) { //draws bullets to same ways as planets
            for(int i = 0; i < bulletAmount; i++) {
                if(isBulletIndex[i]) {
//                    System.out.println(bulletX[i] + " " + bulletY[i] + " " + getXCord(playerX, 0, bulletPlayerAngle[i], bulletPlayerDist[i]) + " " + getYCord(playerY, 0, bulletPlayerAngle[i], bulletOnPlanetDist[i]) + " normal");
                    g2D.rotate(Math.toRadians(gameAngle + bulletAngle[i]), bulletX[i], bulletY[i]);
                    g2D.drawImage(bullet.get(i), (int) bulletX[i] - bulletRadius, (int) bulletY[i] - bulletRadius, bulletRadius * 2, bulletRadius * 2, null);
                    g2D.setTransform(reset);
                }
            }
        }
        if(rotating) {
            for(int i = 0; i < bulletAmount; i++) {
                if(isBulletIndex[i]){
                    bulletX[i] = getXCord(playerX, 0, bulletPlayerAngle[i], bulletPlayerDist[i]);
                    bulletY[i] = getYCord(playerY, 0, bulletPlayerAngle[i], bulletPlayerDist[i]);
                    g2D.rotate(Math.toRadians(bulletAngle[i] + rotationAngle), bulletX[i], bulletY[i]);
//                    System.out.println(bulletX[i] + " " + bulletY[i] + " " + getXCord(playerX, 0, bulletPlayerAngle[i], bulletPlayerDist[i]) + " " + getYCord(playerY, 0, bulletPlayerAngle[i], bulletOnPlanetDist[i]) + " two");
                    g2D.drawImage(bullet.get(i), (int) bulletX[i] - bulletRadius, (int) bulletY[i] - bulletRadius, bulletRadius * 2, bulletRadius * 2, null);
                    g2D.setTransform(reset);

                }
            }

        }
        if(!rotating && attack) { //if the game is not rotating and the player has pressed 'm' to attack, attack is true and this part of the code will run
            if(lastMove == 0){ //if the players last move was left then the attack will be to the left of the player
                swipeX = playerX - 90; //the swipe attack is 90 pixels away from the player
                swipeY = playerY;
                if (!damaged) { //if the swipe has not already hit an enemy this part of the code will run
                    for (int i = 0; i < planetTotal; i++) {
                        for (int j = 0; j < planetEnemies[i]; j++) {
                            if (Math.sqrt(Math.pow(enemyX[j + planetEnemyNum] - swipeX, 2) + Math.pow(enemyY[j + planetEnemyNum] - swipeY, 2)) < 50) { //gets the distance between the attack and all enemies
                            	score += 1;
                                enemyHealth[j + planetEnemyNum] -= 1; //if the attacks center is a distance of 50 pixels or fewer from any enemy then that enemy will lose one health
                                damaged = true; //when damaged is true the attack can no longer do any damage as it has already hit an enemy

                            }
                            EnemyPlanetCounter += 1;
                        }
                        planetEnemyNum += EnemyPlanetCounter;
                        EnemyPlanetCounter = 0;
                    }
                }
                planetEnemyNum = 0;
                g2D.rotate(Math.toRadians(270), swipeX, swipeY); //rotates the swipe attack, so it looks like the player is attacking left
                g2D.drawImage(swordSlash, (int) swipeX - 50, (int) swipeY - 50, 100 ,100 ,null); //draws the slash attack on the graphics
                g2D.setTransform(reset);
                attackCoolDown -= 1; //the frames until the attack disappears is subtracted by one
                if(attackCoolDown == 0){ //if the attack cool down is at 0 then the attack has gone on for the amount of frames until it should disappear
                    swipeX = 10000; //the attack is drawn off the screen as it is not shown anymore
                    swipeY = 10000;
                    attack = false; //attack is set to false as the player is not attacking anymore
                    attackCoolDown = 50; //the player can now not attack from 50 frames or half a second
                    g2D.drawImage(swordSlash, (int) swipeX, (int) swipeY, 100 ,100 ,null);
                }
            } else if(lastMove == 1){ //if the players last move was to move right the attack wil be to the right of the player
                swipeX = playerX + 80;
                swipeY = playerY;
                if(!damaged) {
                    for (int i = 0; i < planetTotal; i++) {
                        for (int j = 0; j < planetEnemies[i]; j++) {
                            if (Math.sqrt(Math.pow(enemyX[j + planetEnemyNum] - swipeX, 2) + Math.pow(enemyY[j + planetEnemyNum] - swipeY, 2)) < 50) {
                                enemyHealth[j + planetEnemyNum] -= 1;
                                score += 1;
                                damaged = true;
                            }
                            EnemyPlanetCounter += 1;
                        }
                        planetEnemyNum += EnemyPlanetCounter;
                        EnemyPlanetCounter = 0;
                    }
                }
                planetEnemyNum = 0;
                g2D.rotate(Math.toRadians(90), swipeX, swipeY);
                g2D.drawImage(swordSlash, (int) swipeX - 50, (int) swipeY - 50, 100 ,100 ,null);
                g2D.setTransform(reset);
                attackCoolDown -= 1;
                if(attackCoolDown == 0){
                    swipeX = 10000;
                    swipeY = 10000;
                    attack = false;
                    attackCoolDown = 50;
                    g2D.drawImage(swordSlash, (int) swipeX, (int) swipeY, 100 ,100 ,null);
                }
            }
        }
        if(!attack && attackCoolDown != 0) {
            attackCoolDown -= 1;
        }
        
        if (!rotating) {
            if (left) { //if the player is moving left this part of the code will run
                gameAngle += 1 * 200.0 / planetRadius[planetOn]; //the angle of the surrounding planets decreases by 1 degree every frame

                for(int i = 0; i < bulletAmount; i++) {
                    bulletX[i] = getXCord(planetX[planetOn], 1 * 200.0 / planetRadius[planetOn], bulletOnPlanetAngle[i], bulletOnPlanetDist[i]); //the bullets x and y cords will move slightly as the player moves to the left around the planet the player is on
                    bulletY[i] = getYCord(planetY[planetOn], 1 * 200.0 / planetRadius[planetOn], bulletOnPlanetAngle[i], bulletOnPlanetDist[i]);
//                    System.out.println(bulletX[i] + " " + bulletY[i] + " Things");
                }
            }
            if (right) {
                gameAngle -= 1 * 200.0 / planetRadius[planetOn]; //the angle of the surrounding planets increases by 1 degree every frame

                for(int i = 0; i < bulletAmount; i++) {
                    bulletX[i] = getXCord(planetX[planetOn], -1 * 200.0 / planetRadius[planetOn], bulletOnPlanetAngle[i], bulletOnPlanetDist[i]); //the bullets x and y cords will move slightly as the player moves to the left around the planet the player is on
                    bulletY[i] = getYCord(planetY[planetOn], -1 * 200.0 / planetRadius[planetOn], bulletOnPlanetAngle[i], bulletOnPlanetDist[i]);
//                    System.out.println(bulletX[i] + " " + bulletY[i] + " Things");
                }
            }
        }


        if (last) { //when the planets are done rotating and the onPlanet is below the player the game will stop rotating and the player will start falling
            rotating = false;
            for(int i = 0; i < bulletAmount; i++) {
                bulletAngle[i] += rotationAngle;
            }
            last = false;
            jump = false; //the player will start falling
            planetAngle[planetOn] = 0; //the angle that the player is on is zero
            onPlanetDist[planetOn] = 0; // the distance from the player and the player they are on is zero
            gameAngle = 0;
            for (int i = 0; i < planetTotal; i++) {
            	planetRotation[i] += rotationAngle;

                if (i != planetOn) {
                    planetAngle[i] = getAngle(planetX[i], planetY[i], planetX[planetOn], planetY[planetOn]); //takes in the starting planet and the planet generating and then returns the planets angle\

                    onPlanetDist[i] = Math.sqrt(Math.pow(planetX[i] - planetX[planetOn], 2) + Math.pow(planetY[i] - planetY[planetOn], 2)); //uses pythagorean theorem to find the distance from each planet to the planet you are on
                }

                for (int j = 0; j < planetEnemies[i]; j++) {
                    enemyAngle[j + planetEnemyNum] = getAngle(enemyX[j + planetEnemyNum], enemyY[j + planetEnemyNum], planetX[i], planetY[i]); //gets the angle that the enemy is from the planet it is on
                    EnemyPlanetCounter += 1;
                }
                planetEnemyNum += EnemyPlanetCounter;
                EnemyPlanetCounter = 0;
            }
            planetEnemyNum = 0;
            rotationAngle = 0;
        }
        for(int i = 0; i < bulletAmount; i++) {
            bulletOnPlanetAngle[i] = getAngle(bulletX[i], bulletY[i], planetX[planetOn], planetY[planetOn]); //gets the angle between the bullets and the planet the player is on
        }

        for (int i = 0; i < planetTotal; i++) {
            if (!rotating) {
                playerPlanetAngle[i] = getAngle(planetX[i], planetY[i], playerX, playerY); //every frame the planets angle and distance to the player is updated
                playerPlanetDist[i] = Math.sqrt(Math.pow(planetX[i] - playerX, 2) + Math.pow(planetY[i] - (playerY), 2));
            }

        }

        if (rotating) { //This will run if the planets are rotating
            if (playerPlanetAngle[planetOn] < 270 && playerPlanetAngle[planetOn] >= 90) { //if the planet the player if rotating to is between 90 degrees and 270 from the player or on the right side of the player
                if (playerPlanetAngle[planetOn] - 10 < 90) { //the planets will rotate to the right
                    double change = -(90 - playerPlanetAngle[planetOn]);
                    rotationAngle -= change;
                    for (int i = 0; i < planetTotal; i++) {
                        playerPlanetAngle[i] -= change;

                        last = true;
                    }
                    for (int i = 0; i < bulletAmount; i++) {
                        bulletPlayerAngle[i] -= change;
                    }
                } else {
                    rotationAngle -= 10;
                    for (int i = 0; i < planetTotal; i++) {
                        playerPlanetAngle[i] -= 10; //subtracts 10 degrees from every planet's angle from the player as they rotate
                    }
                    for (int i = 0; i < bulletAmount; i++) {
                        bulletPlayerAngle[i] -= 10;
                    }
                }
            } else {
                if (playerPlanetAngle[planetOn] + 10 > 450 || playerPlanetAngle[planetOn] + 10 > 90 && playerPlanetAngle[planetOn] < 90) { //if the planet the player if rotating to is between 0 degrees and 90 04 270 degrees to 360 from the player meaning if the on planet is on the left side of the player
                    if (playerPlanetAngle[planetOn] + 10 > 450) { //the planets will rotate to the left
                        change = 450 - playerPlanetAngle[planetOn];
                    } else if (playerPlanetAngle[planetOn] + 10 > 90 && playerPlanetAngle[planetOn] < 90) {
                        change = 90 - playerPlanetAngle[planetOn];
                    }
                    rotationAngle += change;
                    for (int i = 0; i < planetTotal; i++) {
                        playerPlanetAngle[i] += change;
                        last = true;

                    }
                    for (int i = 0; i < bulletAmount; i++) {
                        bulletPlayerAngle[i] += change;
                    }
                } else {
                    rotationAngle += 10;
                    for (int i = 0; i < planetTotal; i++) {
                        playerPlanetAngle[i] += 10; //adds 10 degrees from every planet's angle from the player as they rotate
                    }
                    for (int i = 0; i < bulletAmount; i++) {
                        bulletPlayerAngle[i] += 10;
                    }
                }
            }
        }

        for (int i = 0; i < planetTotal; i++) {
            for (int j = 0; j < planetEnemies[i]; j++) {
                enemyPlayerDist[j + planetEnemyNum] = Math.sqrt(Math.pow(playerX - enemyX[j + planetEnemyNum], 2) + Math.pow(playerY - enemyY[j + planetEnemyNum], 2)); //calculates the distance between each enemy and the player
                if (enemyPlayerDist[j + planetEnemyNum] < ENEMY_ATTACK_DIST) { //if the player is within the enemies attack distance the enemy will start to attack the player
                    if (((enemyAngle[j + planetEnemyNum] + gameAngle) % 360 - playerPlanetAngle[i]) % 360 < 0) { //This will rotate the enemy around the planet towards the player by making the enemies angle from the planet and angle towards the player equal
                        if (((enemyAngle[j + planetEnemyNum] + gameAngle) % 360 - playerPlanetAngle[i]) % 360 < -180) {
                            enemyAngle[j + planetEnemyNum] += 1 * 50.0 / planetRadius[i];
                        } else {
                            enemyAngle[j + planetEnemyNum] -= 1 * 50.0 / planetRadius[i];
                        }
                    } else {
                        if (((enemyAngle[j + planetEnemyNum] + gameAngle) % 360 - playerPlanetAngle[i]) % 360 > 180) {
                            enemyAngle[j + planetEnemyNum] -= 1 * 50.0 / planetRadius[i];
                        } else {
                            enemyAngle[j + planetEnemyNum] += 1 * 50.0 / planetRadius[i];
                        }
                    }
//                    System.out.println(enemyX[j + planetEnemyNum] + " enemyX");
//                    System.out.println(enemyY[j + planetEnemyNum] + " enemyY");
                    enemyAttackTimer[j + planetEnemyNum] -= 1; //the enemies time until it attacks decreases by one every frame
                    if (enemyAttackTimer[j + planetEnemyNum] == 0 && enemyHealth[j + planetEnemyNum] != 0) { //if the enemies attack timer is zero it uses its attack
                        enemyAttackTimer[j + planetEnemyNum] = ENEMY_ATTACK_TIME; //the enemies attack timer is set back to its starting value
                        counter = 0;
                        while (true) {
                            if (!isBulletIndex[counter]) {
                                isBulletIndex[counter] = true; //loops though the bullet index list to find the first free space
                                if (counter > bulletAmount) {
                                    bulletAmount += 1; //keeps track of the number of bullets in the game
                                }
                                bulletX[counter] = enemyX[j + planetEnemyNum]; //sets the bullets x and y cords to the enemies x and y cords that it spawned from
                                bulletY[counter] = enemyY[j + planetEnemyNum];
                                bulletAngle[counter] = enemyAngle[j + planetEnemyNum]; //sets the bullets angle to start as the same angle as the enemy it spawned from
                                bulletPlayerAngle[counter] = getAngle(bulletX[counter], bulletY[counter], playerX, playerY);
                                bulletPlayerDist[counter] = Math.sqrt(Math.pow(bulletX[counter] - playerX, 2) + Math.pow(bulletY[counter] - playerY, 2));
                                bulletOnPlanetAngle[counter] = getAngle(bulletX[counter], bulletY[counter], planetX[planetOn], planetY[planetOn]);
                                bulletOnPlanetDist[counter] = Math.sqrt(Math.pow(bulletX[counter] - planetX[planetOn], 2) + Math.pow(bulletY[counter] - planetY[planetOn], 2));
                                bulletTime[counter] = 1000;
                                break;


                            } else {
                                counter += 1;
                            }
                        }
                    }
                } else {
                    enemyAttackTimer[j + planetEnemyNum] = ENEMY_ATTACK_TIME; //if the enemy is too far from the player it's attack timer is set back to the max
                }
                EnemyPlanetCounter += 1;
            }
            planetEnemyNum += EnemyPlanetCounter;
            EnemyPlanetCounter = 0;

        }
        planetEnemyNum = 0;
        for (int i = 0; i < planetTotal; i++) {
            if (playerPlanetDist[i] - planetRadius[i] < playerPlanetDist[planetOn] - planetRadius[planetOn] && !rotating) { //if any of the other planets are closer than the planet the player is on the game will start rotating to that planet
//                System.out.println((playerPlanetDist[i] - planetRadius[i]) + " " + (playerPlanetDist[planetOn] - planetRadius[planetOn]) + " rotating");
                rotating = true; //this tells the code that they planets are rotating
                planetOn = i; //this sets the planet that the player is on to the new closest planet
//                System.out.println("here");
                for(int j = 0; j < bulletAmount; j++) {
                    bulletPlayerAngle[j] = getAngle(bulletX[j], bulletY[j], playerX, playerY);
                }
                for (int j = 0; j < planetTotal; j++) {
                	planetRotation[j] += gameAngle; 
                    for (int h = 0; h < planetEnemies[j]; h++) {
                        enemyAngle[h + planetEnemyNum] = getAngle(enemyX[h + planetEnemyNum], enemyY[h + planetEnemyNum], planetX[j], planetY[j]);
                        EnemyPlanetCounter += 1;
                    }
                    planetEnemyNum += EnemyPlanetCounter;
                    EnemyPlanetCounter = 0;
                }
                planetEnemyNum = 0;
            }
        }
        if (!rotating){
            for (int i = 0; i < bulletAmount; i++) {
                bulletTime[i] -= 1; //every frame the time till the bullet disappears is decreased by one
                if(bulletTime[i] == 0) {
                    isBulletIndex[i] = false;
                    g2D.drawImage(bullet.get(i), 10000, 10000, bulletRadius, bulletRadius, null); //if the bullet index if false it means the bullet doesn't exist
//                    System.out.println("outoftime");
                }

                bulletX[i] = getXCord(bulletX[i], gameAngle, bulletAngle[i], BULLET_SPEED); //moves the bullet by the bullet speed
                bulletY[i] = getYCord(bulletY[i], gameAngle, bulletAngle[i], BULLET_SPEED);
                bulletOnPlanetDist[i] = Math.sqrt(Math.pow(bulletX[i] - planetX[planetOn], 2) + Math.pow(bulletY[i] - planetY[planetOn], 2));
                bulletPlayerAngle[i] = getAngle(bulletX[i], bulletY[i], playerX, playerY);
                bulletPlayerDist[i] = Math.sqrt(Math.pow(playerX - bulletX[i], 2) + Math.pow(playerY - bulletY[i], 2));

                if (((bulletAngle[i] + gameAngle) % 360 - bulletPlayerAngle[i]) % 360 < 0) { //rotates the bullets angle by 1 to that the bullet angle and the playerBulletAngle are equal meaning the bullet is pointing towards the player
                    if (((bulletAngle[i] + gameAngle) % 360 - bulletPlayerAngle[i]) % 360 < -180) {
                        bulletAngle[i] += 1;
                    } else {
                        bulletAngle[i] -= 1;
                    }
                } else {
                    if (((bulletAngle[i] + gameAngle) % 360 - bulletPlayerAngle[i]) % 360 > 180) {
                        bulletAngle[i] -= 1;
                    } else {
                        bulletAngle[i] += 1;
                    }
                }
                bulletOnPlanetAngle[i] = getAngle(bulletX[i], bulletY[i], planetX[planetOn], planetY[planetOn]);
                if (bulletPlayerDist[i] < 35 && isBulletIndex[i]) { //if the bullet is 35 pixels from the player or is touching the player then the player is hit
                    playerHealth -= 166.0 / 10.0; //the player loses one tenth of there health every time they are hit
                    isBulletIndex[i] = false; //the bullet disappears after hitting the player
                    g2D.drawImage(bullet.get(i), 10000, 10000, bulletRadius, bulletRadius, null);
//                    System.out.println("outofplayer");
                }
                for(int j = 0; j < planetTotal; j++) {
                    bulletPlanetDist = Math.sqrt(Math.pow(bulletX[i] - planetX[j], 2) + Math.pow(bulletY[i] - planetY[j], 2)) - planetRadius[j];
                    if(bulletPlanetDist < 0) { //if they bullet is touching the planet then it disappears
                        isBulletIndex[i] = false;
                        g2D.drawImage(bullet.get(i), 10000, 10000, bulletRadius, bulletRadius, null);
//                        System.out.println("outofbounds");
                    }
                }


            }
        }
        
        if(playerHealth < 1){ //if the players health is at zero then they die
        	if (hasName == false) {
        		hasName = true;
        		name = JOptionPane.showInputDialog("Enter your Username: ");
        	}
        	if(hasName == true) {
	            g2D.drawImage(gameOver, 0, 0, (int) PANEL_WIDTH + 1, (int) PANEL_HEIGHT + 1, null);
	            lost = true;
	            g2D.setColor(new Color(255, 255, 255));
	            g2D.setFont(new Font("Calibri", Font.BOLD, 50));
	            File newTextFile = new File("Highscores.txt");
	            FileWriter out;
	            BufferedWriter writeFile;
	            if (newTextFile.exists()) {
	                System.out.println("True");
	            } else {
	                System.out.println("False");
	                try {
	    				newTextFile.createNewFile();
	    			} catch (IOException e) {
	    				// TODO Auto-generated catch block
	    				e.printStackTrace();
	    			}
	            }
	            try {
	                out = new FileWriter(newTextFile);
	                writeFile = new BufferedWriter(out);
	                int more = 0;
	                if(lost) {
	                    for(int i = 0; i < highscored; i += 2) {
	                        if(Integer.parseInt(highscores[i + 1]) > score || more == 100) {
	                            g2D.drawString(highscores[i] + " " + highscores[i + 1], (int) (50), (int) 100 + i * 50 + more);
	                        } else if(more != 100) {
	                            more = 100;
	                            g2D.drawString(name + " " + score, (int) (50), (int) 100 + i * 50);
	                            g2D.drawString(highscores[i] + " " + highscores[i + 1], (int) (50), (int) 100 + i * 50 + more);
	                            writeFile.write(name);
	                            writeFile.newLine();
	                            writeFile.write("" + score);
	                            writeFile.newLine();
	                        }
	                        writeFile.write(highscores[i]);
	                        writeFile.newLine();
	                        writeFile.write(highscores[i + 1]);
	                        if(i != highscored - 2) {
	                            writeFile.newLine();
	                        }
	                    }
	                    if(more == 0) {
	                    	g2D.drawString(name + " " + score, (int) (50), (int) 100 + highscored * 50);
		                    writeFile.write(name);
		                    writeFile.newLine();
		                    writeFile.write("" + score);
		                    writeFile.newLine();
	                    }
	                }
	                writeFile.close();
	                out.close();
	            }catch (IOException e) {
	                throw new RuntimeException(e);
	            }
        	}



        } else {
            g2D.drawImage(redBar, 80, 57, (int) playerHealth, 36, null); //draws the health bar last so it goes over everything else
            g2D.drawImage(healthBar, 20, 20, 300, 100, null);
            g2D.setColor(Color.WHITE);//draws the controls on the screen
            g2D.setFont(new Font("Calibri", Font.BOLD, 50));
            g2D.drawString("Your Score: " + score, 50, 150);
        }

        if(controlTimer != 0) {
            controlTimer -= 1;
            g2D.setColor(Color.WHITE);//draws the controls on the screen
            g2D.setFont(new Font("Calibri", Font.BOLD, 50));
            g2D.drawString("Press 'a' to move left", 350, 100);
            g2D.drawString("Press 'd' to move right", 350, 150);
            g2D.drawString("Press 'w' to jump", 350, 200);
            g2D.drawString("Press 'm' to attack", 350, 250);
            g2D.setFont(new Font("Calibri", Font.BOLD, 20));
            g2D.drawString("Goal of the game is to kill as much enemies as possible with your attacks", 820, 100);
            g2D.drawString("The enemies shoot you with there player targeting bullets that do damage", 820, 150);
            g2D.drawString("Your score increases by one every time you hit an enemy with your attack", 820, 200);
            g2D.drawString("When you lose 10 health from the enemies you lose the game", 820, 250);
        }

    }
    


    @Override
    public void actionPerformed(ActionEvent e) {
        repaint();
    }
    @Override
    public void keyTyped(KeyEvent e){
        if (e.getKeyChar() == 'a') {
            left = true; //tells the game your want to move left
            lastMove = 0;
        }
        if (e.getKeyChar() == 'd') {
            right = true; //tells the game your want to move right
            lastMove = 1;
        }
        if (e.getKeyChar() == 'w' && planetY[planetOn] < PANEL_HEIGHT * 0.75 - planetRadius[0] + planetRadius[planetOn] + 1) {
            jump = true;
            jumpMulti = jumpHeight; //tells the game your going to jump and sets the jump multiplier to the wanted jump height per frame
        }
        if(e.getKeyChar() == 'm'){
            if(attackCoolDown == 0) {
                attack = true; //tells the game that the player is attacking
                attackCoolDown = 100;
                damaged = false;
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        // TODO Auto-generated method stub
        if(e.getKeyChar() == 'a'){
            left = false;
        }
        if(e.getKeyChar() == 'd'){
            right = false;
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        // TODO Auto-generated method stub
    }
}
