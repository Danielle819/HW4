package il.ac.tau.cs.software1.starfleet.model;

import java.util.Comparator;

public class myOfficerComparator<T extends Officer> implements Comparator<T> {
    public myOfficerComparator() {}

    public int compare(T o1, T o2){
        OfficerRank rank1 = ((Officer)o1).getRank(); 
        OfficerRank rank2 = ((Officer)o2).getRank(); 
        return rank1.compareTo(rank2);
    }

}
