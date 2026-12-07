package edu.starter;

import java.util.Scanner;

public final class Main{
    public static void main(String[] args) {
    try (Scanner scanner = new Scanner(System.in)) {
    Combatant player = null;

while (player == null) {
    System.out.println("Choose your character:");
    System.out.println("1. Standard");
    System.out.println("2. Guardian");
    System.out.println("3. Striker");
    System.out.print("Enter choice: ");

    String choice = scanner.nextLine();

    switch (choice) {
        case "1":
            player = new Standard("Player", 100);
            break;
        case "2":
            player = new Guardian();
            break;
        case "3":
            player = new Striker();
            break;
        default:
            System.out.println("Invalid choice. Try again.");
    }
}
    Combatant enemyA = new  Standard("Enemy A", 30);

    Battle battle = new Battle(player, enemyA, scanner);
    System.out.println("=== Encounter 1 ===");
    boolean won = battle.play();

    if (won) {
        System.out.println("You won first battle!");
        battle.reward();
        System.out.println("=== Encounter 2 ===");
        player.clearDefense();
        Combatant enemyB = new Standard("Enemy B", 45);
        Battle battle2 = new Battle(player, enemyB, scanner);
        boolean won2 = battle2.play();
        if (won2) {
            System.out.println("You won second battle!");
        } else {
            System.out.println("You lose after second battle!");
        }
    } else {
        System.out.println("You lose!");
    }
}
}
}