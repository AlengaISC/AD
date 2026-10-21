package com.alenga;

public class CarreraRobots {
    public static void main(String[] args) {
        clear();

        Thread robot1 = new Thread(() -> {
            int distance = 0;
            do {
                System.out.println("Robot 1 is KEKWalking... (" + distance + "m)");
                distance++;
                try {
                    Thread.sleep(100);
                } catch (Exception e) {
                    System.out.println("ERROR: Couldn't sleep " + e.getMessage());
                }
            } while (distance != 20);
            System.out.println("Robot 1 reached the finish line!");
        });

        Thread robot2 = new Thread(() -> {
            int distance = 0;
            do {
                System.out.println("Robot 2 is KEKWalking... (" + distance + "m)");
                distance++;
                try {
                    Thread.sleep(100);
                } catch (Exception e) {
                    System.out.println("ERROR: Couldn't sleep " + e.getMessage());
                }
            } while (distance != 20);
            System.out.println("Robot 2 reached the finish line!");
        });

        System.out.println("Ready? Set. GO!");
        robot1.start();
        robot2.start();

    }

    /**
     * Clears the console (vscode)
     */
    public static void clear() {
        // [----CLEAR CONSOLE----]
        System.out.print("\033[H\033[2J\033[3J");
        System.out.flush();
        // [----CLEAR CONSOLE----]
    }
}