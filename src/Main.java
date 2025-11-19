import java.util.ArrayList;
import java.util.List;


        /*
        stat index:

        0 = HP
        1 = Strength
        2 = Magic
        3 = Skill
        4 = Speed
        5 = Luck
        6 = Defense
        7 = resistance
        */

public class Main {
    public static void main(String[] args) {

        Job ranger = new Job("ranger", "lord");

        Character ike = new Character("Ike", 1, false, ranger);


        ike.setCharacterBases(19, 5, 1, 6, 7, 6, 5, 0);
        ike.setCharacterGrowths(0.75, 0.50, 0.20, 0.50, 0.55, 0.35, 0.40, 0.40);
        ranger.setClassCaps(60, 26, 20, 27, 28, 40, 24, 22);
        ranger.setPromoBonus(4, 3, 2, 2, 2, 3, 2, 0);




    }
}
