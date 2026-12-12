package _02_Advanced_Robot_Race;

import java.util.Random;

import javax.swing.JOptionPane;

import org.jointheleague.graphical.robot.Robot;

public class AdvancedRobotRace {
	// Re-do the robot race recipe from level 3 module 0. 
	// This time, use threads to make all of the robots go at the same time.
	public static void main(String[] args) {
		Random ran = new Random();
		

	        // 2. create an array of 5 robots.
	Robot[] database = new Robot[5];
	        // 3. use a for loop to initialize the robots.
	for(int i = 0; i<database.length;i++) {
		database[i]=new Robot();
		database[i].setX(100 + 50*i);
		database[i].setY(1000);
		database[i].setSpeed(25);
		//database[i].setAngle(270);
	}
	boolean breakTime = false;
	        // 4. make each robot start at the bottom of the screen, side by side, facing up
	while(true){
	Thread r1 = new Thread(() -> 
		race(database[0])
	);
	Thread r2 = new Thread(()->race(database[1]));
	Thread r3 = new Thread(()->race(database[2]));
	Thread r4 = new Thread(()->race(database[3]));
	Thread r5 = new Thread(()->race(database[4]));

	r1.start();
	r2.start();
	r3.start();
	r4.start();
	r5.start();
	}   
	
	
	        // 5. use another for loop to iterate through the array and make each robot move
	        // a random amount less than 50.
	    
	        // 6. use a while loop to repeat step 5 until a robot has reached the top of the
	        // screen.
	    
	        // 7. declare that robot the winner and throw it a party!
	    
	        // 8. try different races with different amounts of robots.
	    
	        // 9. make the robots race around a circular track.
	
		
	
	}
	public static void race(Robot robot) {
		Random random = new Random();
		while(robot.getY() > 0){
		robot.move(random.nextInt(50));
		try {
			Thread.sleep(100);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		}
	}
}
