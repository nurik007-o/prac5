package Prac5;

public class Main {
    public static void main(String[] args) {
        Runnable task = () -> {
            Logger logger = Logger.getInstance();
            logger.log("Thread message", LogLevel.INFO);
            logger.log("Critical failure!", LogLevel.ERROR);
        };

        for (int i = 0; i < 5; i++) {
            new Thread(task).start();
        }

        Character warriorTemplate = new Character();
        warriorTemplate.weapon = new Weapon("Sword", 50);

        Character player1 = warriorTemplate.clone();
        player1.name = "Arthas";

        System.out.println("Player 1 has: " + player1.weapon.name);
    }
}