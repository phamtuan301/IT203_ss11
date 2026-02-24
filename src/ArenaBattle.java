import java.util.*;
interface ISkill {
    void useUltimate(GameCharacter target);
}
abstract class GameCharacter {

    protected String name;
    protected int hp;
    protected int attackPower;

    public static int count = 0;

    public GameCharacter(String name, int hp, int attackPower) {
        this.name = name;
        this.hp = hp;
        this.attackPower = attackPower;
        count++;
    }

    public boolean isAlive() {
        return hp > 0;
    }

    public abstract void attack(GameCharacter target);

    public void takeDamage(int damage) {

        if (!isAlive()) return;

        hp -= damage;

        if (hp <= 0) {
            hp = 0;
            System.out.println(name + " đã bị hạ gục!");
        } else {
            System.out.println(name + " còn " + hp + " HP");
        }
    }

    public void displayInfo() {
        System.out.println(name + " | HP: " + hp);
    }
}
class Warrior extends GameCharacter implements ISkill {

    private int armor;

    public Warrior(String name, int hp, int attackPower, int armor) {
        super(name, hp, attackPower);
        this.armor = armor;
    }

    @Override
    public void attack(GameCharacter target) {
        System.out.println("Warrior " + name + " chém " + target.name);
        target.takeDamage(attackPower);
    }

    @Override
    public void takeDamage(int damage) {
        damage -= armor;
        if (damage < 0) damage = 0;
        super.takeDamage(damage);
    }

    @Override
    public void useUltimate(GameCharacter target) {
        System.out.println(name + " dùng Đấm ngàn cân!");
        target.takeDamage(attackPower * 2);
    }
}
class Mage extends GameCharacter implements ISkill {

    private int mana;

    public Mage(String name, int hp, int attackPower, int mana) {
        super(name, hp, attackPower);
        this.mana = mana;
    }

    @Override
    public void attack(GameCharacter target) {

        if (mana >= 5) {
            mana -= 5;
            System.out.println("Mage " + name + " bắn phép");
            target.takeDamage(attackPower);
        } else {
            target.takeDamage(attackPower / 2);
        }
    }

    @Override
    public void useUltimate(GameCharacter target) {

        if (mana >= 50) {
            mana -= 50;
            System.out.println(name + " dùng Hỏa cầu!");
            target.takeDamage(attackPower * 3);
        }
    }
}
class Archer extends GameCharacter implements ISkill {

    public Archer(String name, int hp, int attackPower) {
        super(name, hp, attackPower);
    }

    @Override
    public void attack(GameCharacter target) {
        System.out.println("Archer " + name + " bắn tên");
        target.takeDamage(attackPower);
    }

    @Override
    public void useUltimate(GameCharacter target) {
        System.out.println(name + " dùng Mưa tên!");
        target.takeDamage(attackPower * 2);
    }
}
class Tank extends GameCharacter implements ISkill {

    private int armor;

    public Tank(String name, int hp, int attackPower, int armor) {
        super(name, hp, attackPower);
        this.armor = armor;
    }

    @Override
    public void attack(GameCharacter target) {
        System.out.println("Tank " + name + " đập");
        target.takeDamage(attackPower);
    }

    @Override
    public void takeDamage(int damage) {
        damage -= armor;
        if (damage < 0) damage = 0;
        super.takeDamage(damage);
    }

    @Override
    public void useUltimate(GameCharacter target) {
        System.out.println(name + " dùng Khiên thép!");
        armor += 10;
    }
}
class Assassin extends GameCharacter implements ISkill {

    public Assassin(String name, int hp, int attackPower) {
        super(name, hp, attackPower);
    }

    @Override
    public void attack(GameCharacter target) {
        System.out.println("Assassin " + name + " ám sát!");
        target.takeDamage(attackPower);
    }

    @Override
    public void useUltimate(GameCharacter target) {
        System.out.println(name + " dùng Kết liễu!");
        target.takeDamage(attackPower * 3);
    }
}


public class ArenaBattle {
    static GameCharacter getRandomAlive(ArrayList<GameCharacter> team, Random rand) {
        ArrayList<GameCharacter> aliveList = new ArrayList<>();
        for (GameCharacter c : team) {
            if (c.isAlive()) {
                aliveList.add(c);
            }
        }
        if (aliveList.isEmpty()) return null;
        return aliveList.get(rand.nextInt(aliveList.size()));
    }
    public static void main(String[] args) {
        ArrayList<GameCharacter> team1 = new ArrayList<>();
        ArrayList<GameCharacter> team2 = new ArrayList<>();
        // Team 1
        team1.add(new Warrior("Garen", 500, 50, 20));
        team1.add(new Mage("Lux", 300, 60, 200));
        team1.add(new Archer("Ashe", 320, 55));
        team1.add(new Tank("Malphite", 600, 40, 30));
        team1.add(new Assassin("Zed", 280, 80));
        // Team 2
        team2.add(new Warrior("Darius", 520, 55, 15));
        team2.add(new Mage("Veigar", 290, 70, 200));
        team2.add(new Archer("Caitlyn", 310, 60));
        team2.add(new Tank("Sion", 650, 35, 35));
        team2.add(new Assassin("KhaZix", 270, 85));
        Random rand = new Random();
        System.out.println("=== BATTLE START ===");
        while (isTeamAlive(team1) && isTeamAlive(team2)) {
            boolean team1First = rand.nextBoolean();
            ArrayList<GameCharacter> firstTeam = team1First ? team1 : team2;
            ArrayList<GameCharacter> secondTeam = team1First ? team2 : team1;
            GameCharacter attacker = getRandomAlive(firstTeam, rand);
            GameCharacter target = getRandomAlive(secondTeam, rand);
            if (attacker != null && target != null) {
                System.out.println(attacker.name + " tấn công " + target.name);
                attacker.attack(target);
                if (!target.isAlive()) {
                    System.out.println(target.name + " đã chết!");
                }
                System.out.println("-------------");
            }
            if (!isTeamAlive(secondTeam)) break;
            attacker = getRandomAlive(secondTeam, rand);
            target = getRandomAlive(firstTeam, rand);
            if (attacker != null && target != null) {
                System.out.println(attacker.name + " tấn công " + target.name);
                attacker.attack(target);
                if (!target.isAlive()) {
                    System.out.println(target.name + " đã chết!");
                }
                System.out.println("-------------");
            }
        }
// PHẦN THÔNG BÁO ĐỘI THẮNG
        System.out.println("\n=== KẾT QUẢ ===");
        if (isTeamAlive(team1) && !isTeamAlive(team2)) {
            System.out.println("TEAM 1 WIN!");
        } else if (isTeamAlive(team2) && !isTeamAlive(team1)) {

            System.out.println("TEAM 2 WIN!");
        } else {

            System.out.println("DRAW!");
        }
    }
        static boolean isTeamAlive (ArrayList < GameCharacter > team) {

            for (GameCharacter c : team)
                if (c.isAlive())
                    return true;

            return false;
        }
    }
