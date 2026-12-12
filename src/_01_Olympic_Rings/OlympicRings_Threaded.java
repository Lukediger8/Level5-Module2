package _01_Olympic_Rings;

import java.awt.Color;

import org.jointheleague.graphical.robot.Robot;

public class OlympicRings_Threaded {
	// Make A Program that uses Threads and robots to draw the Olympic rings. One
	// robot should draw one ring simultaneously with the other 4 robots

public static void main(String[] args) {
	Robot rob = new Robot();
	Robot ron = new Robot();
	Robot john = new Robot(150,600);
	Robot wilson = new Robot(450,600);
	Robot alex = new Robot();
	Thread r1 = new Thread(()->{
		rob.setX(0);
		rob.setPenColor(Color.blue);
		ring(rob);
		
	});
	Thread r2 = new Thread(()->{
		ron.setX(300);
		ron.setPenColor(0, 0, 0);
		ring(ron);
	});
	Thread r3 = new Thread(()-> {
		john.setPenColor(Color.yellow);
		ring(john);
	});
	
	Thread r4 = new Thread(()-> {
		wilson.setPenColor(Color.green);
		ring(wilson);
	});
	Thread r5 = new Thread(()-> {
		alex.setX(600);
		alex.setPenColor(Color.red);
		ring(alex);
	});
		r1.start();
		r2.start();
		r3.start();
		r4.start();
		r5.start();
		
}	

public static void ring(Robot robot) {
	robot.penDown();
	robot.setPenWidth(10);
	robot.setSpeed(200);
for(int i = 0; i <360; i++) {
	robot.turn(1);
	robot.move(2);
}
}
}