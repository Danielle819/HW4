package il.ac.tau.cs.software1.starfleet.model;

import java.util.Comparator;

public class mySpaceshipComparator<T extends Spaceship> implements Comparator<T>{
    
    public mySpaceshipComparator(){}
    
    public int compare(T s1, T s2){
        if (s1.getFirePower() > s2.getFirePower()) return -1;
        if (s1.getFirePower() < s2.getFirePower()) return 1;
        if (s1.getCommissionYear() > s2.getCommissionYear()) return -1;
        if (s1.getCommissionYear() < s2.getCommissionYear()) return 1;
        return s1.getName().compareTo(s2.getName());

    }

}
