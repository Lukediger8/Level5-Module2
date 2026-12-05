package _01_Olympic_Rings;

import org.jointheleague.graphical.robot.Robot;

public class OlympicRings_Threaded {
	// Make A Program that uses Threads and robots to draw the Olympic rings. One
	// robot should draw one ring simultaneously with the other 4 robots

public static void main(String[] args) {
	Robot rob = new Robot();
	Robot ron = new Robot();
	Robot john = new Robot(150,600);
	Robot wilson = new Robot(450,600);
	Thread r1 = new Thread(()->{
		rob.setX(0);
		ring(rob);
		
	});
	Thread r2 = new Thread(()->{
		ron.setX(300);
		ring(ron);
	});
	Thread r3 = new Thread(()->
		ring(john)
		);
	Thread r4 = new Thread(()-> {
		ring(wilson);
	});
		r1.start();
		r2.start();
		r3.start();
		r4.start();
}
	

public static void ring(Robot robot) {
	robot.penDown();
	robot.setSpeed(200);
for(int i = 0; i <360; i++) {
	robot.turn(1);
	robot.move(2);
}
}
}