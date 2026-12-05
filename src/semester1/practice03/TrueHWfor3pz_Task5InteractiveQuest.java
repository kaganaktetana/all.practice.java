package semester1.practice03;

import java.util.Scanner;

public class TrueHWfor3pz_Task5InteractiveQuest {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // ================= INTRODUCTION =================

        System.out.println("************************************************************");
        System.out.println("|          ПРИГОДА: ВТЕЧА З ТЕМНИЦІ ЧАКЛУНА               |");
        System.out.println("************************************************************");

        System.out.print("\nВведіть ім'я вашого героя: ");
        String name = scanner.nextLine();

        System.out.println("\nОберіть клас героя:");
        System.out.println("1 - Воїн");
        System.out.println("2 - Маг");
        System.out.println("3 - Розбійник");

        System.out.print("Ваш вибір: ");
        int classChoice = scanner.nextInt();
        scanner.nextLine(); // Очищення буфера

        // ================= CHARACTER CREATION =================

        String heroClass;
        int hp;
        int strength;
        int mana;
        int agility;

        switch (classChoice) {
            case 1 -> {
                heroClass = "Воїн";
                hp = 120;
                strength = 15;
                mana = 10;
                agility = 8;
            }

            case 2 -> {
                heroClass = "Маг";
                hp = 75;
                strength = 6;
                mana = 50;
                agility = 10;
            }

            case 3 -> {
                heroClass = "Розбійник";
                hp = 90;
                strength = 10;
                mana = 15;
                agility = 18;
            }

            default -> {
                heroClass = "Волоцюга";
                hp = 60;
                strength = 8;
                mana = 5;
                agility = 8;
            }
        }

        System.out.println("\n[СТВОРЕНО ПЕРСОНАЖА]");
        System.out.println(heroClass + " " + name);
        System.out.println("HP: " + hp);
        System.out.println("Сила: " + strength);
        System.out.println("Мана: " + mana);
        System.out.println("Спритність: " + agility);

        boolean escaped = false;
        String artifact = "Немає";

        // ================= BEGINNING =================

        System.out.println("\nВи прокидаєтеся у сирій камері.");
        System.out.println("Перед вами три таємничі проходи:");

        System.out.println("ПІВНІЧ - Стародавня загадка");
        System.out.println("СХІД - Арсенал вартового");
        System.out.println("ЗАХІД - Печера кам'яного голема");

        System.out.print("\nКуди ви прямуєте? ");
        String direction = scanner.nextLine();

        // ================= THREE DOORS =================

        switch (direction.toLowerCase()) {

            // ---------- NORTH ----------

            case "північ" -> {

                System.out.println("\n=== КІМНАТА СТАРОДАВНЬОЇ ЗАГАДКИ ===");

                System.out.println(
                        "Перед вами з'являється магічний кристал."
                );

                System.out.println(
                        "Кристал запитує: Скільки буде 12 * 3 + 4?"
                );

                System.out.print("Ваша відповідь: ");
                int answer = scanner.nextInt();
                scanner.nextLine();

                boolean isCorrect = (answer == 40);

                hp = isCorrect
                        ? (hp + 20)
                        : (hp - 30);

                if (isCorrect) {
                    System.out.println(
                            "✨ Правильно! Кристал подарував вам 20 HP!"
                    );

                    artifact = "Кристал мудрості";
                    mana += 10;

                    escaped = true;

                } else {
                    System.out.println(
                            "❌ Неправильно! Кристал випустив магічну хвилю!"
                    );

                    System.out.println("Ви втратили 30 HP!");

                    if (hp > 0) {
                        System.out.println(
                                "Ви знаходите прихований вихід із кімнати!"
                        );

                        escaped = true;
                    }
                }
            }

            // ---------- EAST ----------

            case "схід" -> {

                System.out.println("\n=== АРСЕНАЛ ВАРТОВОГО ===");

                System.out.println(
                        "Ви знайшли стародавню скриню зі складним замком."
                );

                boolean hasSpellBook = (heroClass.equals("Маг"));

                System.out.println(
                        "Ви намагаєтеся відкрити скриню..."
                );

                if (agility >= 16 ||
                        (mana >= 25 && hasSpellBook)) {

                    System.out.println(
                            "✨ УСПІХ! Замок піддався вашим здібностям!"
                    );

                    if (agility >= 16) {
                        System.out.println(
                                "Ви спритно відкрили замок!"
                        );

                        artifact = "Легендарний меч";
                        strength += 20;

                    } else {
                        System.out.println(
                                "Ви використали магічне заклинання!"
                        );

                        artifact = "Амулет Світла";
                        hp += 20;
                    }

                    escaped = true;

                } else {

                    System.out.println(
                            "💥 ПАСТКА! Із стін вилітають отруйні стріли!"
                    );

                    hp -= 25;

                    System.out.println(
                            "Ви втратили 25 HP!"
                    );

                    if (hp > 0) {
                        System.out.println(
                                "Ви знаходите таємний важіль за скринею!"
                        );

                        escaped = true;
                    }
                }
            }

            // ---------- WEST ----------

            case "захід" -> {

                System.out.println("\n=== ПЕЧЕРА КАМ'ЯНОГО ГОЛЕМА ===");

                System.out.println(
                        "Величезний кам'яний голем перегородив вам шлях!"
                );

                System.out.println("\nОберіть тактику:");

                System.out.println("1 - Лобова атака");
                System.out.println("2 - Магічний бар'єр");
                System.out.println("3 - Прослизнути повз голема");

                System.out.print("Ваш вибір: ");

                int tactic = scanner.nextInt();
                scanner.nextLine();

                switch (tactic) {

                    case 1 -> {

                        System.out.println(
                                "\n⚔️ Ви атакуєте голема!"
                        );

                        if (strength >= 12) {

                            System.out.println(
                                    "Ваша сила дозволила розбити його броню!"
                            );

                            artifact = "Кам'яний талісман";
                            escaped = true;

                        } else {

                            System.out.println(
                                    "Голем виявився сильнішим!"
                            );

                            hp -= 35;
                        }
                    }

                    case 2 -> {

                        System.out.println(
                                "\n🔮 Ви створюєте магічний бар'єр!"
                        );

                        if (mana >= 20) {

                            System.out.println(
                                    "Бар'єр поглинув удар голема!"
                            );

                            mana -= 15;
                            artifact = "Магічний кристал";
                            escaped = true;

                        } else {

                            System.out.println(
                                    "Недостатньо мани для заклинання!"
                            );

                            hp -= 30;
                        }
                    }

                    case 3 -> {

                        System.out.println(
                                "\n🏃 Ви намагаєтеся прослизнути повз голема!"
                        );

                        if (agility >= 15) {

                            System.out.println(
                                    "Вам вдалося непомітно обійти охоронця!"
                            );

                            artifact = "Плащ тіней";
                            escaped = true;

                        } else {

                            System.out.println(
                                    "Голем помітив вас і завдав удару!"
                            );

                            hp -= 25;
                        }
                    }

                    default -> {

                        System.out.println(
                                "Ви розгубилися і втратили час!"
                        );

                        hp -= 15;
                    }
                }

                if (hp > 0 && !escaped) {

                    System.out.println(
                            "\nГолем відволікся на шум!"
                    );

                    System.out.println(
                            "Ви скористалися моментом і втекли!"
                    );

                    escaped = true;
                }
            }

            default -> {

                System.out.println(
                        "\n❌ Такого проходу не існує!"
                );

                System.out.println(
                        "Ви заблукали у темних коридорах..."
                );

                hp -= 20;
            }
        }

        // ================= FINAL =================

        System.out.println("\n************************************************************");
        System.out.println("                    ФІНАЛЬНА РОЗВ'ЯЗКА");
        System.out.println("************************************************************");

        if (hp <= 0) {

            System.out.println(
                    "💀 ПОРАЗКА! Герой загинув у темряві підземелля..."
            );

            hp = 0;

        } else if (hp > 0 && escaped) {

            System.out.println(
                    "🏆 ТРІУМФАЛЬНА ПЕРЕМОГА!"
            );

            System.out.println(
                    "Ворота розчиняються, і герой виходить на світло сонця!"
            );

        } else {

            System.out.println(
                    "Герой залишився у підземеллі."
            );
        }

        // ================= STATISTICS =================

        System.out.println("\n========== СТАТИСТИКА ГЕРОЯ ==========");

        System.out.println("Ім'я: " + name);
        System.out.println("Клас: " + heroClass);
        System.out.println("Здоров'я: " + hp + " HP");
        System.out.println("Сила: " + strength);
        System.out.println("Мана: " + mana);
        System.out.println("Спритність: " + agility);
        System.out.println("Здобутий артефакт: " + artifact);

        String rank = hp <= 0
                ? "F - Поразка"
                : hp >= 100
                ? "S - Легендарний герой"
                : hp >= 60
                ? "A - Досвідчений шукач пригод"
                : "B - Той, хто вижив";

        System.out.println("Фінальний ранг: " + rank);

        System.out.println("======================================");

        scanner.close();
    }
}
