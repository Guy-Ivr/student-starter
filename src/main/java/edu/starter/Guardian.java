package edu.starter;

public class Guardian extends Combatant {

    public Guardian() {
        super("Guardian", 130);
    }

    @Override
    protected int baseAttack() {
        return 8;
    }

    @Override
    protected int defenseAmount() {
        return 7;
    }

}
