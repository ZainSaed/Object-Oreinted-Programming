public class Car {

    int speed;
    String color;
    int hp;
    int model;
    String variant;

    void start() {
        speed = 0;
        System.out.println("booom.....");
    }

    void accelerate(int force) {
        speed = speed + force;
        System.out.println("Current Speed : " + speed);
    }
    void left() {
    	System.out.println("Move left");
    	}
    void right() {
    	System.out.println("Move right");
    	}
    void horn() {
    	System.out.println("Beep!!!");
    }

    void stop() {
    	speed = 0;
    	System.out.println("Screeeech.....");
    	System.out.println("Current Speed : " + speed);
    	}

    public static void main(String[] args) {
        Car Car1 = new Car();   
        Car1.start();           
        Car1.accelerate(20);   
        Car1.horn();
        Car1.left();
        Car1.accelerate(15);
        Car1.right();
        Car1.stop();
        
    }
}