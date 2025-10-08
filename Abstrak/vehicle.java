package Abstrak;

abstract class Vehicle {
    abstract void move();
}

class Car extends Vehicle {
    void move() {
        System.out.println("Mobil bergerak di jalan.");
    }
}

class Boat extends Vehicle {
    void move() {
        System.out.println("Perahu bergerak di air.");
    }
}

public class vehicle {
    public static void main(String[] args) {
        Vehicle v; 

        v = new Car();
        v.move(); 

        v = new Boat();
        v.move(); 
    }
}
