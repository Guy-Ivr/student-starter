package edu.starter;

public class Standard extends Combatant {

    public Standard(String name, int maxHp) {
        super(name, maxHp);
    }

    @Override
    protected int baseAttack() {
        return 10;
    }

    @Override
    protected int defenseAmount() {
        return 5;
    }
    
}
