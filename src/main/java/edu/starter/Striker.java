package edu.starter;

public class Striker extends Combatant {

    public Striker() {
        super("Striker", 80);
    }

    @Override
    protected int baseAttack() {
        return 12;
    }

    @Override
    protected int defenseAmount() {
        return 5;
    }
    
}
