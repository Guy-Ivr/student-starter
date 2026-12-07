package edu.starter;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Scanner;

/** Week 4 tests without changes to game code. */
public class Week04Tests {

    @Test
    void guardianInitialState() {
        Combatant guardian = new Guardian();

        assertEquals(130, guardian.getHp());
        assertEquals(8, guardian.getAttackDamage());
        assertEquals(7, guardian.defenseAmount());
    }

    @Test
    void strikerInitialState() {
        Combatant striker = new Striker();

        assertEquals(80, striker.getHp());
        assertEquals(12, striker.getAttackDamage());
        assertEquals(5, striker.defenseAmount());
    }

    @Test
    void guardianDefense() {
        Combatant guardian = new Guardian();

        guardian.setGuard();
        guardian.takeDamage(10);

        assertEquals(127, guardian.getHp());
    }

    @Test
    void strikerDefense() {
        Combatant striker = new Striker();

        striker.setGuard();
        striker.takeDamage(10);

        assertEquals(75, striker.getHp());
    }
    @Test
    void guardianDamageLeavesOneHp() {
        Combatant guardian = new Guardian();

        guardian.takeDamage(129);

        assertEquals(1, guardian.getHp());
    }
    @Test
    void guardianDamageEqualsHp() {
        Combatant guardian = new Guardian();

        guardian.takeDamage(130);

        assertEquals(0, guardian.getHp());
    }
    @Test
    void guardianDamageExceedsHp() {
        Combatant guardian = new Guardian();

        guardian.takeDamage(131);

        assertEquals(0, guardian.getHp());
    }
    @Test
    void strikerHealingCap() {
        Combatant striker = new Striker();
        striker.takeDamage(1);

        striker.increaseHp(25);

        assertEquals(80, striker.getHp());
    }
    @Test
    void specialWithInsufficientResources() {
        Combatant player = new Standard("Player", 100);
        Combatant enemy = new Standard("Enemy", 25);

        Scanner scanner = new Scanner(
            "special\nspecial\nattack\n"
        );

        Battle battle = new Battle(player, enemy, scanner);

        assertTrue(battle.play());

        assertEquals(2, player.getResource());
        assertEquals(90, player.getHp());
        assertEquals(0, enemy.getHp());
    }
    @Test
    void duplicateRewardRejected() {
        Combatant player = new Guardian();
        Combatant enemy = new Standard("Enemy", 8);

        Scanner scanner = new Scanner(
            "attack\npower\npower\n"
        );

        Battle battle = new Battle(player, enemy, scanner);

        assertTrue(battle.play());

        battle.reward();
        assertEquals(10, player.getAttackDamage());

        battle.reward();
        assertEquals(10, player.getAttackDamage());
    }
    @Test
    void powerUpgradeMetamorphic() {
        Combatant original = new Guardian();
        Combatant upgraded = new Guardian();

        upgraded.increaseAttackDamage(2);

        assertEquals(original.getAttackDamage() + 2,
                    upgraded.getAttackDamage());

        assertEquals(original.getMaxHp(),
                    upgraded.getMaxHp());
    }
    }
    
