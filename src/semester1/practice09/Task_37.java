package semester1.practice09;

public class Task_37 {

    public static abstract class AbstractHeroUnit {
        private final String name;
        protected int hp;

        public AbstractHeroUnit(String name, int hp) {
            this.name = name;
            this.hp = Math.max(0, hp);
        }

        public abstract int getCombatPower();

        public abstract String getRole();

        @Override
        public String toString() {
            return name + " (" + getRole() +
                    "), HP: " + hp +
                    ", Combat power: " + getCombatPower();
        }
    }

    public static class TankWarrior extends AbstractHeroUnit {
        private int armor;

        public TankWarrior(String name, int hp, int armor) {
            super(name, hp);
            this.armor = Math.max(0, armor);
        }

        @Override
        public int getCombatPower() {
            return hp + armor * 2;
        }

        @Override
        public String getRole() {
            return "Tank";
        }
    }

    public static class ArcaneMage extends AbstractHeroUnit {
        private int intelligence;
        private int spellPower;

        public ArcaneMage(String name, int hp,
                          int intelligence, int spellPower) {
            super(name, hp);
            this.intelligence = Math.max(0, intelligence);
            this.spellPower = Math.max(0, spellPower);
        }

        @Override
        public int getCombatPower() {
            return intelligence * 2 + spellPower;
        }

        @Override
        public String getRole() {
            return "Mage";
        }
    }

    public static class RaidParty {
        private final String guildName;
        private final AbstractHeroUnit[] members;
        private int memberCount;

        public RaidParty(String guildName, int maxMembers) {
            this.guildName = guildName;
            this.members =
                    new AbstractHeroUnit[Math.max(0, maxMembers)];
            this.memberCount = 0;
        }

        public boolean addMember(AbstractHeroUnit hero) {
            if (hero == null || memberCount >= members.length) {
                return false;
            }

            members[memberCount++] = hero;
            return true;
        }

        public int getTotalCombatPower() {
            int total = 0;

            for (int i = 0; i < memberCount; i++) {
                total += members[i].getCombatPower();
            }

            return total;
        }

        public boolean hasTank() {
            for (int i = 0; i < memberCount; i++) {
                if ("Tank".equals(members[i].getRole())) {
                    return true;
                }
            }

            return false;
        }

        public boolean isReadyForRaid(int dungeonDifficulty) {
            return hasTank() &&
                    getTotalCombatPower() > dungeonDifficulty;
        }

        public void printReport(int dungeonDifficulty) {
            System.out.println("===== RAID PARTY REPORT =====");
            System.out.println("Guild: " + guildName);

            for (int i = 0; i < memberCount; i++) {
                System.out.println(members[i]);
            }

            System.out.println("-----------------------------");
            System.out.println("Dungeon difficulty: " +
                    dungeonDifficulty);
            System.out.println("Combat power: " +
                    getTotalCombatPower());
            System.out.println("Has tank: " + hasTank());
            System.out.println("Raid ready: " +
                    isReadyForRaid(dungeonDifficulty));
            System.out.println("=============================");
        }
    }

    public static void main(String[] args) {

        RaidParty party = new RaidParty("DragonSlayers", 5);

        TankWarrior tank =
                new TankWarrior("Thor", 500, 100);

        ArcaneMage mage =
                new ArcaneMage("Merlin", 200, 150, 300);

        ArcaneMage mage2 =
                new ArcaneMage("Gandalf", 250, 120, 250);

        party.addMember(tank);
        party.addMember(mage);
        party.addMember(mage2);

        int dungeonDifficulty = 1500;

        party.printReport(dungeonDifficulty);
    }
}
