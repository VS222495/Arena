package Logika;

public class Gladiator {
    private final String name;
    private final int minDamage;
    private final int maxDamage;
    private final int defense;
    private final int health;


    private final Integer age;
    private final String from;

    private Gladiator(Builder builder) {
        this.name = builder.name;
        this.minDamage = builder.minDamage;
        this.maxDamage = builder.maxDamage;
        this.defense = builder.defense;
        this.health = builder.health;
        this.age = builder.age;
        this.from = builder.from;
    }

    public String getName() { return name; }
    public int getMinDamage() { return minDamage; }
    public int getMaxDamage() { return maxDamage; }
    public int getDefense() { return defense; }
    public int getHealth() { return health; }
    public Integer getAge() { return age; }
    public String getFrom() { return from; }


    public static class Builder {
        private String name;
        private int minDamage;
        private int maxDamage;
        private int defense;
        private int health;


        private Integer age = null;
        private String from = null;

        public Builder setName(String name) {
            this.name = name;
            return this;
        }

        public Builder setMinDamage(int minDamage) {
            this.minDamage = minDamage;
            return this;
        }

        public Builder setMaxDamage(int maxDamage) {
            this.maxDamage = maxDamage;
            return this;
        }

        public Builder setDefense(int defense) {
            this.defense = defense;
            return this;
        }

        public Builder setHealth(int health) {
            this.health = health;
            return this;
        }

        public Builder setAge(int age) {
            this.age = age;
            return this;
        }

        public Builder setFrom(String from) {
            this.from = from;
            return this;
        }

        public Gladiator build() {
            return new Gladiator(this);
        }
    }

    @Override
    public String toString() {
        return name + " útok=" + minDamage + "-" + maxDamage +
                ", obrana=" + defense +
                ", životy=" + health +
                (age != null ? ", věk=" + age : "") +
                (from != null ? ", původ=" + from : "");

    }

}
