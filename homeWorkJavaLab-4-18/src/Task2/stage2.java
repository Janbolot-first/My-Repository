package Task2;

import java.util.Random;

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

class Dragon {
    int hp, defence, strength, weapon;
    public Dragon(int hp, int defence, int strength, int weapon) {
        this.hp = hp;
        this.defence = defence;
        this.strength = strength;
        this.weapon = weapon;
    }
}

public class stage2 {
    public static void main(String[] args) {
        Random random = new Random();

        Dragon dragon = new Dragon(2000, 120, 150, 0);
        Hero hero = new Hero(1000, 100, 120, 250, 150);

        System.out.println("Битва начинается!");
        System.out.println("У дракона здоровья: " + dragon.hp);
        System.out.println("У героя здоровья: " + hero.hp);
        System.out.println("========================================");

        int turn = 1;
        while (hero.hp > 0 && dragon.hp > 0) {
            System.out.println("\n--- Ход № " + turn + " ---\n");

            int hitOfHero = random.nextInt(100);
            if (hitOfHero < 75) {
                int damage = (hero.strength + hero.weapon) - dragon.defence;
                if (damage < 0) damage = 0;
                dragon.hp -= damage;
                if (dragon.hp < 0) dragon.hp = 0;
                System.out.println("Герой атакует и ПОПАДАЕТ! Нанесено урона: " + damage);
                System.out.println("У дракона осталось " + dragon.hp + " здоровья");

                if (dragon.hp == 0) {
                    System.out.println("Дракон повержен! Герой победил!");
                    break;
                }
            } else {
                System.out.println("Герой атакует, но ПРОМАХИВАЕТСЯ!");
            }

            boolean dragonAction = random.nextBoolean();
            if (dragonAction) {
                int damage = (dragon.strength + dragon.weapon) - hero.defence;
                if (damage < 0) damage = 0;
                hero.hp -= damage;
                if (hero.hp < 0) hero.hp = 0;
                System.out.println("Дракон атакует и ПОПАДАЕТ! Нанесено урона: " + damage);
                System.out.println("У героя осталось " + hero.hp + " здоровья");

                if (hero.hp == 0) {
                    System.out.println("Герой повержен! Игра окончена.");
                    break;
                }
            } else {
                System.out.println("Дракон ничего не делает в этот ход.");
            }
            turn++;
        }
    }
}