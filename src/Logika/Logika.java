package Logika;

import java.util.Random;

public class Logika {

    private final Random random = new Random();

    public Gladiator fight(Gladiator g1, Gladiator g2) {
        int health1 = g1.getHealth();
        int health2 = g2.getHealth();

        System.out.println("Souboj začíná mezi " + g1.getName() + " a " + g2.getName() + "!\n");

        while (health1 > 0 && health2 > 0) {
            int attack1 = random.nextInt(g1.getMaxDamage() - g1.getMinDamage() + 1) + g1.getMinDamage();
            int attack2 = random.nextInt(g2.getMaxDamage() - g2.getMinDamage() + 1) + g2.getMinDamage();

            int damageTo2 = Math.max(0, attack1 - g2.getDefense());
            int damageTo1 = Math.max(0, attack2 - g1.getDefense());

            health2 -= damageTo2;
            health1 -= damageTo1;


            health1 = Math.max(0, health1);
            health2 = Math.max(0, health2);

            System.out.println(g1.getName() + " útočí za " + attack1 + " (" + damageTo2 + " dmg po obraně), " +
                    g2.getName() + " má " + printHP(health2) + " " + health2 + " HP");
            System.out.println(g2.getName() + " útočí za " + attack2 + " (" + damageTo1 + " dmg po obraně), " +
                    g1.getName() + " má " + printHP(health1) + " " + health1 + " HP\n");

        }

        Gladiator winner = (health1 > 0) ? g1 : g2;
        System.out.println("Vítěz: " + winner.getName());
        return winner;
    }


    private String printHP(int hp) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < hp; i++) {
            sb.append("❤️");
        }
        return sb.toString();
    }
}
