package semester1.practice09;

public class HW_Task5CyberpunkRipperdocSim {

    public static class BioMonitor {
        private int hp;
        private final int maxHp;
        private int humanity;
        private boolean cyberpsychosis;

        public BioMonitor(int maxHp) {
            this.maxHp = Math.max(1, maxHp);
            this.hp = this.maxHp;
            this.humanity = 100;
            this.cyberpsychosis = false;
        }

        public void reduceHumanity(int cost) {
            humanity = Math.max(0, humanity - Math.max(0, cost));

            if (humanity < 20) {
                cyberpsychosis = true;
                System.out.println("WARNING: CYBERPSYCHOSIS!");
            }
        }

        public void injectImmunoblockers(int amount) {
            humanity = Math.min(100,
                    humanity + Math.max(0, amount));

            System.out.println("Immunoblockers injected: +" +
                    amount + " Humanity. Current: " + humanity);

            if (humanity >= 20) {
                cyberpsychosis = false;
                System.out.println("Neural stability restored!");
            }
        }

        public int applyDamage(int rawDamage, int totalArmor) {
            int actualDamage = Math.max(
                    5, rawDamage - Math.max(0, totalArmor));

            int oldHp = hp;
            hp = Math.max(0, hp - actualDamage);

            return oldHp - hp;
        }

        public void applyCyberpsychosisOverload() {
            if (cyberpsychosis && hp > 0) {
                int damage = Math.max(1,
                        (int) Math.ceil(hp * 0.10));

                hp = Math.max(0, hp - damage);

                System.out.println(
                        "Cyberpsychosis overload! HP lost: " + damage);
            }
        }

        public boolean isCyberpsychosis() {
            return cyberpsychosis;
        }

        public int getHp() {
            return hp;
        }

        @Override
        public String toString() {
            int hpBars = (int) Math.round(10.0 * hp / maxHp);
            int humanityBars = (int) Math.round(10.0 * humanity / 100);

            String hpScale = "█".repeat(hpBars) +
                    "░".repeat(10 - hpBars);

            String humanityScale = "█".repeat(humanityBars) +
                    "░".repeat(10 - humanityBars);

            return "HP [" + hpScale + "] " +
                    hp + "/" + maxHp +
                    " | Humanity [" + humanityScale + "] " +
                    humanity + "/100 " +
                    (cyberpsychosis
                            ? "[CYBERPSYCHOSIS]"
                            : "[Stable]");
        }
    }

    public static abstract class AbstractCyberImplant {
        private final String name;
        private final String slot;
        private final int humanityCost;

        public AbstractCyberImplant(String name, String slot,
                                    int humanityCost) {
            this.name = name;
            this.slot = slot;
            this.humanityCost = Math.max(0, humanityCost);
        }

        public abstract int getAttackBonus();

        public abstract int getArmorBonus();

        public abstract String activateSpecialAbility();

        public String getName() {
            return name;
        }

        public String getSlot() {
            return slot;
        }

        public int getHumanityCost() {
            return humanityCost;
        }

        @Override
        public String toString() {
            return "[" + slot + "] " + name +
                    " (+" + getAttackBonus() + " ATK, +" +
                    getArmorBonus() + " DEF, -" +
                    humanityCost + " Humanity)";
        }
    }

    public static class SandevistanOs extends AbstractCyberImplant {

        public SandevistanOs() {
            super("Militech Sandevistan Apogee", "Нейро-ОС", 35);
        }

        @Override
        public int getAttackBonus() {
            return 90;
        }

        @Override
        public int getArmorBonus() {
            return 20;
        }

        @Override
        public String activateSpecialAbility() {
            return "⚡ SANDEVISTAN ACTIVATED! Time slowed by 85%!";
        }
    }

    public static class MantisBlades extends AbstractCyberImplant {

        public MantisBlades() {
            super("Термальні Клинки Богомола", "Руки", 25);
        }

        @Override
        public int getAttackBonus() {
            return 110;
        }

        @Override
        public int getArmorBonus() {
            return 5;
        }

        @Override
        public String activateSpecialAbility() {
            return "🔥 MANTIS BLADES ACTIVATED!";
        }
    }

    public static class SubdermalTitaniumArmor
            extends AbstractCyberImplant {

        public SubdermalTitaniumArmor() {
            super("Підшкірна Титанова Броня", "Шкіра", 20);
        }

        @Override
        public int getAttackBonus() {
            return 10;
        }

        @Override
        public int getArmorBonus() {
            return 65;
        }

        @Override
        public String activateSpecialAbility() {
            return "🛡️ TITANIUM ARMOR ACTIVATED!";
        }
    }

    public static class CyberMercenary {
        private final String nickname;
        private final int baseAttack;
        private final BioMonitor bioMonitor;
        private final AbstractCyberImplant[] implants;
        private int implantCount;

        public CyberMercenary(String nickname, int baseAttack,
                              int maxHp) {
            this.nickname = nickname;
            this.baseAttack = Math.max(0, baseAttack);
            this.bioMonitor = new BioMonitor(maxHp);
            this.implants = new AbstractCyberImplant[4];
            this.implantCount = 0;
        }

        public boolean installImplant(AbstractCyberImplant implant) {
            if (implant == null || implantCount >= implants.length) {
                return false;
            }

            for (int i = 0; i < implantCount; i++) {
                if (implants[i].getSlot().equals(implant.getSlot())) {
                    System.out.println("Slot already occupied: " +
                            implant.getSlot());
                    return false;
                }
            }

            implants[implantCount++] = implant;

            bioMonitor.reduceHumanity(implant.getHumanityCost());

            System.out.println("Installed: " + implant);

            return true;
        }

        public int getTotalAttack() {
            int total = baseAttack;

            for (int i = 0; i < implantCount; i++) {
                total += implants[i].getAttackBonus();
            }

            if (bioMonitor.isCyberpsychosis()) {
                total = (int) (total * 1.5);
            }

            return total;
        }

        public int getTotalArmor() {
            int total = 0;

            for (int i = 0; i < implantCount; i++) {
                total += implants[i].getArmorBonus();
            }

            return total;
        }

        public void injectImmunoblockers(int amount) {
            bioMonitor.injectImmunoblockers(amount);
        }

        public int takeDamage(int damage) {
            return bioMonitor.applyDamage(damage, getTotalArmor());
        }

        public void endTurn() {
            bioMonitor.applyCyberpsychosisOverload();
        }

        public boolean isAlive() {
            return bioMonitor.getHp() > 0;
        }

        public void activateImplants() {
            for (int i = 0; i < implantCount; i++) {
                System.out.println(
                        implants[i].activateSpecialAbility());
            }
        }

        public BioMonitor getBioMonitor() {
            return bioMonitor;
        }

        @Override
        public String toString() {
            StringBuilder result = new StringBuilder();

            result.append("CyberMercenary: ")
                    .append(nickname)
                    .append("\nAttack: ")
                    .append(getTotalAttack())
                    .append("\nArmor: ")
                    .append(getTotalArmor())
                    .append("\nBioMonitor: ")
                    .append(bioMonitor)
                    .append("\nImplants:\n");

            for (int i = 0; i < implantCount; i++) {
                result.append(i + 1)
                        .append(". ")
                        .append(implants[i])
                        .append("\n");
            }

            return result.toString();
        }
    }

    public static void main(String[] args) {

        System.out.println("===== CYBERPUNK 2077 =====");
        System.out.println("RIPPERDOC CLINIC");

        CyberMercenary david =
                new CyberMercenary("David Martinez", 120, 1000);

        david.installImplant(new SandevistanOs());
        david.installImplant(new MantisBlades());

        david.installImplant(new SandevistanOs());

        david.installImplant(new SubdermalTitaniumArmor());

        System.out.println("\n===== MERCENARY REPORT =====");
        System.out.println(david);

        System.out.println("===== FIGHT AGAINST ADAM SMASHER =====");

        int smasherHp = 2500;
        int smasherArmor = 80;

        for (int round = 1; round <= 4; round++) {

            if (!david.isAlive() || smasherHp <= 0) {
                break;
            }

            System.out.println("\nROUND " + round);

            if (round == 1) {
                david.activateImplants();
            }

            int attack = david.getTotalAttack();
            int damage = Math.max(0, attack - smasherArmor);

            smasherHp = Math.max(0, smasherHp - damage);

            System.out.println("David attacks: " + attack);
            System.out.println("Damage to Smasher: " + damage);
            System.out.println("Smasher HP: " + smasherHp);

            if (smasherHp <= 0) {
                System.out.println("David wins!");
                break;
            }

            int received = david.takeDamage(180);

            System.out.println("David receives damage: " + received);

            david.endTurn();

            System.out.println(david.getBioMonitor());

            if (round == 2) {
                david.injectImmunoblockers(30);
            }

            if (!david.isAlive()) {
                System.out.println("David has been defeated!");
                break;
            }
        }

        System.out.println("\n===== FINAL RESULT =====");
        System.out.println(david.getBioMonitor());
        System.out.println("Adam Smasher HP: " + smasherHp);
    }
}
