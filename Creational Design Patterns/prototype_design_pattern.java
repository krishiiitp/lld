// Prototype Design Pattern
// prototype -> like a template
// clone an existing thing & make a few small changes
// eg) developing a video game -> create custom characters

// Bad Code
public class Character {
    private String name;
    private int health;
    private int attackPower;
    private int level;

    public Character(String name, int health, int attackPower, int level) {
        this.name = name;
        this.health = health;
        this.attackPower = attackPower;
        this.level = level;
    }

    public void showCharacterInfo() {
        System.out.println("Character [Name=" + name + ", Health=" + health + ", AttackPower=" + attackPower + ", Level=" + level + "]");
    }
}

public class CharacterFactory {
    public Character createCharacterWithNewName(String name) {
        return new Character(name, 100, 50, 1);
    }

    public Character createCharacterWithNewLevel(int level) {
        return new Character("DefaultName", 100, 50, level);
    }

    public Character createCharacterWithNewAttackPower(int attackPower) {
        return new Character("DefaultName", 100, attackPower, 1);
    }

    // so much code duplication insufficient & hard to scale
}

// Prototype Design Pattern
// -> allows you to create a new object by cloning an existing prototype & modifying only what's necessary

// Good Code
public class Character implements Clonable {
    private String name;
    private int health;
    private int attackPower;
    private int level;

    public Character(String name, int health, int attackPower, int level) {
        this.name = name;
        this.health = health;
        this.attackPower = attackPower;
        this.level = level;
    }

    @Override
    public Character clone() {
        return (Character) super.clone(); // shalow copy of the character object
    }

    public void showCharacterInfo() {
        System.out.println("Character [Name=" + name + ", Health=" + health + ", AttackPower=" + attackPower + ", Level=" + level + "]");
    }
}

public class CharacterFactory {
    private Character prototypeCharacter;

    public CharacterFactory() {
        prototypeCharacter = new Character("DefaultName", 100, 50, 1);
    }

    public Character createCharacterWithNewName(String name) throws CloneNotSupportedException {
        Character clonedCharacter = prototypeCharacter.clone();
        clonedCharacter.name = name;
        return clonedCharacter;
    }

    // similarly implement other methods
}