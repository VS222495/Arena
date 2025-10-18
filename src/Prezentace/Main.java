package Prezentace;

import Logika.Logika;
import Logika.BattleLogger;
import Logika.Gladiator;

public class Main  {
    public static void main(String[] args) {

            Gladiator spartan = new Gladiator.Builder()
                    .setName("Spartan")
                    .setMinDamage(3)
                    .setMaxDamage(7)
                    .setDefense(2)
                    .setHealth(12)
                    .setAge(28)
                    .setFrom("Sparta")
                    .build();

            Gladiator roman = new Gladiator.Builder()
                    .setName("Gladiator")
                    .setMinDamage(2)
                    .setMaxDamage(6)
                    .setDefense(3)
                    .setHealth(8)
                    .setAge(30)
                    .setFrom("Atheny")
                    .build();

        System.out.println(spartan);
        System.out.println(roman);
        System.out.println();


            Logika service = new Logika();
            Gladiator winner = service.fight(spartan, roman);

            try (BattleLogger logger = new BattleLogger("results.txt")) {
                logger.log("Souboj mezi " + spartan.getName() + " a " + roman.getName() +
                        " skončil vítězstvím: " + winner.getName());
            } catch (Exception e) {
                e.printStackTrace();
            }
    }
}
