package se.jensen.meiying.interfaceExercise1;

// Övningar: Använda interfaces i Java

public class Main {
    public static void main(String[] args) {
        Car car = new Car();
        Bicycle bicycle = new Bicycle();
        Motorcycle motorcycle = new Motorcycle();

        car.move();
        bicycle.move();
        motorcycle.move();
        motorcycle.makeSound();
    }
}
