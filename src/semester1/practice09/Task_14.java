package semester1.practice09;

public class Task_14 {

    public static class WeaponItem {
        private final String name;
        private final int bonusDamage;
        private int durability;

        public WeaponItem(String name, int bonusDamage,
                          int durability) {
            this.name = name;
            this.bonusDamage = Math.max(0, bonusDamage);
            this.durability = Math.max(0,
                    Math.min(100, durability));
        }

        public int useWeapon() {
            if (durability == 0) {
                return 0;
            }

            durability = Math.max(0, durability - 10);
            return bonusDamage;
        }

        @Override
        public String toString() {
            return "Weapon: " + name +
                    ", bonus damage: " + bonusDamage +
                    ", durability: " + durability + "%";
        }
    }

    public static class HeroCharacter {
        private final String nickname;
        private int baseStrength;
        private WeaponItem equippedWeapon;

        public HeroCharacter(String nickname, int baseStrength) {
            this.nickname = nickname;
            this.baseStrength = Math.max(0, baseStrength);
        }

        public void equip(WeaponItem newWeapon) {
            equippedWeapon = newWeapon;
        }

        public void unequip() {
            equippedWeapon = null;
        }

        public int attack() {
            int damage = baseStrength;

            if (equippedWeapon != null) {
                damage += equippedWeapon.useWeapon();
            }

            return damage;
        }

        @Override
        public String toString() {
            return "Hero: " + nickname +
                    ", strength: " + baseStrength +
                    ", weapon: " +
                    (equippedWeapon == null ?
                            "none" : equippedWeapon);
        }
    }


    public static void main(String[] args) {

        System.out.println("===== TASK 14 =====");
        System.out.println("HERO AND WEAPON");

        HeroCharacter hero =
                new HeroCharacter("DarkKnight", 50);

        WeaponItem sword =
                new WeaponItem("Legendary Sword", 40, 50);

        WeaponItem axe =
                new WeaponItem("Battle Axe", 60, 100);

        System.out.println("\nInitial hero:");
        System.out.println(hero);

        System.out.println("\nEquipping sword...");
        hero.equip(sword);

        System.out.println(hero);

        System.out.println("\nFirst attack:");
        System.out.println("Damage: " + hero.attack());
        System.out.println(sword);

        System.out.println("\nSecond attack:");
        System.out.println("Damage: " + hero.attack());
        System.out.println(sword);

        System.out.println("\nThird attack:");
        System.out.println("Damage: " + hero.attack());
        System.out.println(sword);


        System.out.println("\nFourth attack:");
        System.out.println("Damage: " + hero.attack());
        System.out.println(sword);


        System.out.println("\nFifth attack:");
        System.out.println("Damage: " + hero.attack());
        System.out.println(sword);


        System.out.println("\nSixth attack:");
        System.out.println("Damage: " + hero.attack());
        System.out.println(sword);


        System.out.println("\nChanging weapon...");
        hero.equip(axe);

        System.out.println(hero);

        System.out.println("\nAttack with axe:");
        System.out.println("Damage: " + hero.attack());
        System.out.println(axe);


        System.out.println("\nUnequipping weapon...");
        hero.unequip();

        System.out.println(hero);

        System.out.println("\nAttack without weapon:");
        System.out.println("Damage: " + hero.attack());

        System.out.println("\n===== END OF TASK 14 =====");
    }
}
