package se.jensen.meiying.interfaceExercise1;

public class Motorcycle implements Movable, Soundable {
    @Override
    public void move() {
        System.out.println("Motorcykeln rör sig framåt.");
    }

    @Override
    public void makeSound() {
        System.out.println("Motorcykeln gör ljud: Vroom!");
    }
}
