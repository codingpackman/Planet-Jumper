package PlanetJumper;

import javax.swing.*;

/* MyFrame.java
 * Planet Jumper Game
 * Ethan Packer
 * ICS3UE
 * Jun/07/2023
 */

public class MyFrame extends JFrame {


    /**
	 * displays the JFrame
	 */
	private static final long serialVersionUID = 1L;
	MyPanel panel;


    MyFrame() {

        panel = new MyPanel();

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //exit out of the application

        this.add(panel);
        this.pack();
        this.setLocationRelativeTo(null);
        this.setVisible(true); //make frame visible
        this.setExtendedState(JFrame.MAXIMIZED_BOTH); //sets the game to full screen

    }
}