import java.util.ArrayList;
import java.util.List;

public class Job {

    String nameBase;
    String namePromoted;


    List<Integer> lowerCaps = new ArrayList<>(8);
    List<Integer> promotedCaps = new ArrayList<>(8);
    List<Integer> promotionBonuses = new ArrayList<>(8);

    public Job(String nameBase, String namePromoted){

        this.nameBase = nameBase;
        this.namePromoted = namePromoted;
    }

    public void setJobStats(int index, int lowerCap, int promotedCap, int promotionBonus){

        lowerCaps.add(index, lowerCap);
        promotedCaps.add(index, promotedCap);
        promotionBonuses.add(index, promotionBonus);

    }

    public void setClassCaps(int hp, int strength, int magic, int skill, int speed, int luck, int defense, int resistance){

        promotedCaps.add(0, hp);
        promotedCaps.add(1, strength);
        promotedCaps.add(2, magic);
        promotedCaps.add(3, skill);
        promotedCaps.add(4, speed);
        promotedCaps.add(5, luck);
        promotedCaps.add(6, defense);
        promotedCaps.add(0, resistance);
    }

    public void setPromoBonus(int hp, int strength, int magic, int skill, int speed, int luck, int defense, int resistance){

        promotionBonuses.add(0, hp);
        promotionBonuses.add(1, strength);
        promotionBonuses.add(2, magic);
        promotionBonuses.add(3, skill);
        promotionBonuses.add(4, speed);
        promotionBonuses.add(5, luck);
        promotionBonuses.add(6, defense);
        promotionBonuses.add(0, resistance);
    }

}
