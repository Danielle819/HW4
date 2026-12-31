package il.ac.tau.cs.software1.starfleet;

import java.util.List;

import il.ac.tau.cs.software1.starfleet.model.Spaceship;
import il.ac.tau.cs.software1.starfleet.model.StarfleetManager;

public class myTester {
    public static void main(String[] args){
        List<Spaceship> fleet = SampleFleet.create();
        List<String> listStrings = StarfleetManager.getShipDescriptionsSortedByFirePowerAndCommissionYear(fleet);
        // for (String str: listStrings) System.out.println(str);
        // System.out.println(StarfleetManager.getInstanceNumberPerClass(fleet));
        // System.out.println(StarfleetManager.getTotalMaintenanceCost(fleet));
        // System.out.println(StarfleetManager.getFleetWeaponNames(fleet));
        // System.out.println(StarfleetManager.getHighestRankingOfficerPerShip(fleet));
        System.out.println(StarfleetManager.getOfficerRanksSortedByPopularity(fleet));
        
    }
}
