package Task4;

import java.util.Random;
import java.util.Scanner;

class Hero {
    int hp, defence, strength, weapon, shield;
    public Hero(int hp, int defence, int strength, int weapon, int shield) {
        this.hp = hp;
        this.defence = defence;
        this.strength = strength;
        this.weapon = weapon;
        this.shield = shield;
    }
}

abstract class Enemy {
    String name;
    int hp, defence, strength, weapon;
    public Enemy(String name, int hp, int defence, int strength, int weapon) {
        this.name = name;
        this.hp = hp;
        this.defence = defence;
        this.strength = strength;
        this.weapon = weapon;
    }
}

class Dragon extends Enemy {
    public Dragon(int hp, int defence, int strength, int weapon) {
        super("Дракон", hp, defence, strength, weapon);
    }
}

class HellHound extends Enemy {
    public HellHound(int hp, int defence, int strength, int weapon) {
        super("Адская гончая", hp, defence, strength, weapon);
    }
}

public class stage4 {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        Hero hero = new Hero(1000, 100, 120, 250, 150);

        Enemy enemy;
        boolean isDragon = random.nextBoolean();
        if (isDragon) {
            enemy = new Dragon(2000, 120, 150, 0);
        } else {
            enemy = new HellHound(1400, 80, 130, 0);
        }

        System.out.println("Битва начинается!");
        System.out.println("Ваш противник: " + enemy.name);
        System.out.println("У " + enemy.name + " здоровья: " + enemy.hp);
        System.out.println("У героя здоровья: " + hero.hp);
        System.out.println("========================================");

        int turn = 1;
        while (hero.hp > 0 && enemy.hp > 0) {
            System.out.println("\n--- Ход № " + turn + " ---\n");
            System.out.println("Выберите действие:\n 1 - Атаковать\n 2 - Защищаться (поднять щит)\n 3 - Ничего не делать: ");

            int action = scanner.nextInt();
            int currentHeroDefence = hero.defence;
            boolean heroIsShielding = false;

            if (action == 1) {
                int hitOfHero = random.nextInt(100);
                if (hitOfHero < 75) {
                    int damage = (hero.strength + hero.weapon) - enemy.defence;
                    if (damage < 0) damage = 0;
                    enemy.hp -= damage;
                    if (enemy.hp < 0) enemy.hp = 0;
                    System.out.println("Герой атакует и ПОПАДАЕТ! Нанесено урона: " + damage);
                    System.out.println("У " + enemy.name + " осталось " + enemy.hp + " здоровья");

                    if (enemy.hp == 0) {
                        System.out.println(enemy.name + " побежден! Герой выиграл!");
                        break;
                    }
                } else {
                    System.out.println("Герой промахивается!");
                }
            } else if (action == 2) {
                currentHeroDefence += hero.shield;
                heroIsShielding = true;
                System.out.println("Герой поднял щит (+ " + hero.shield + " защиты).");
            } else if (action == 3) {
                System.out.println("Герой пропускает ход.");
            }

            boolean enemyAction = random.nextBoolean();
            if (enemyAction) {
                boolean useSpecialAttack = random.nextBoolean();

                if (useSpecialAttack) {
                    if (enemy instanceof Dragon) {
                        int fireballDamage = enemy.strength * 2;
                        if (heroIsShielding) {
                            System.out.println("Дракон выпустил Огненный шар, но Герой отразил его щитом! Урон: 0");
                        } else {
                            hero.hp -= fireballDamage;
                            if (hero.hp < 0) hero.hp = 0;
                            System.out.println("Дракон выпускает Огненный шар сквозь броню! Урона нанесено: " + fireballDamage);
                        }
                    } else if (enemy instanceof HellHound) {
                        int biteDamage = (enemy.strength + 30) - (currentHeroDefence / 2);
                        if (biteDamage < 0) biteDamage = 0;
                        hero.hp -= biteDamage;
                        if (hero.hp < 0) hero.hp = 0;
                        System.out.println("Адская гончая совершает Демонический укус! Урона нанесено: " + biteDamage);
                    }
                } else {
                    int damage = (enemy.strength + enemy.weapon) - currentHeroDefence;
                    if (damage < 0) damage = 0;
                    hero.hp -= damage;
                    if (hero.hp < 0) hero.hp = 0;
                    System.out.println(enemy.name + " атакует! Нанесено урона: " + damage);
                }

                System.out.println("У героя осталось " + hero.hp + " здоровья");

                if (hero.hp == 0) {
                    System.out.println("Герой повержен! " + enemy.name + " победил.");
                    break;
                }
            } else {
                System.out.println(enemy.name + " отдыхает.");
            }
            turn++;
        }
        scanner.close();
    }
}