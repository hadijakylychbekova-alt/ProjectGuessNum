package org.example;

public class Difficulty {
    public static int chooseDifficulty() {
        System.out.println("Choose difficulty");
        System.out.println("1. Easy(1-50)");
        System.out.println("2. Medium(1-100)");
        System.out.println("3. Hard(1-500)");
        while (true) {
            System.out.println("Your choose:");
            int choice = InputUtils.readInt();
            switch (choice) {
                case 1:
                    return 50;
                case 2:
                    return 100;
                case 3:
                    return 500;
                default:
                    System.out.println("Wrong choice, try again");
            }
        }

    }
}
