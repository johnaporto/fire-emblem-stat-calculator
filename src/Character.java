import java.util.ArrayList;
import java.util.List;

public class Character {


    String name;
    int level;
    boolean isPromoted;
    Job job;
    List<Integer> baseStats = new ArrayList<>(8);
    List<Double> growthRates = new ArrayList<>(8);


    public Character (String name, int level, boolean isPromoted, Job job){
        this.name = name;
        this.level = level;
        this.isPromoted = isPromoted;
        this.job = job;
    }

    public void setCharacterStats(int index, int baseStat, double growthRate){

        baseStats.add(index, baseStat);
        growthRates.add(index, growthRate);
    }

    public void setCharacterBases(int hp, int strength, int magic, int skill, int speed, int luck, int defense, int resistance){

        baseStats.add(0, hp);
        baseStats.add(1, strength);
        baseStats.add(2, magic);
        baseStats.add(3, skill);
        baseStats.add(4, speed);
        baseStats.add(5, luck);
        baseStats.add(6, defense);
        baseStats.add(0, resistance);
    }

    public void setCharacterGrowths(double hp, double strength, double magic, double skill, double speed, double luck, double defense, double resistance){

        growthRates.add(0, hp);
        growthRates.add(1, strength);
        growthRates.add(2, magic);
        growthRates.add(3, skill);
        growthRates.add(4, speed);
        growthRates.add(5, luck);
        growthRates.add(6, defense);
        growthRates.add(0, resistance);
    }


}
