package il.ac.tau.cs.software1.starfleet;

import java.util.List;

import il.ac.tau.cs.software1.starfleet.model.StarfleetManager;

public class myTester {
    public static void main(String[] args){
        List<String> listStrings = StarfleetManager.getShipDescriptionsSortedByFirePowerAndCommissionYear(SampleFleet.create());
        for (String str: listStrings) System.out.println(str);
    }
}
