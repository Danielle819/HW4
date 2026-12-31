package il.ac.tau.cs.software1.starfleet.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/*
 * A stealth cruiser: a fighter that also has a cloaking device.
 *
 * As it is given to you, this class compiles and does nothing. You may change the header of
 * the class (add "extends", change "implements"), and you may delete any method below that
 * the class inherits from another class after your changes.
 */
public class StealthCruiser extends Fighter {
	protected static int numberOfCloakingDevices = 0;
	protected static List<StealthCruiser> cloakingDevices = new ArrayList<>();
	

	public StealthCruiser(String name, int commissionYear, float maximalSpeed, Set<CrewMember> crewMembers, List<Weapon> weapons) {
		StealthCruiser.numberOfCloakingDevices += 1;
		super(name, commissionYear, maximalSpeed, crewMembers, weapons);
		StealthCruiser.updateClockingDevicesAnnualCost();
		StealthCruiser.cloakingDevices.add(this);
	}
	
	// Creates a stealth cruiser with the standard weapons (see the assignment document)
	public StealthCruiser(String name, int commissionYear, float maximalSpeed, Set<CrewMember> crewMembers) {
		List<Weapon> standardWeapons = new ArrayList<Weapon>();
		standardWeapons.add(new Weapon("Laser Cannons", 10, 100));
		this(name, commissionYear, maximalSpeed, crewMembers, standardWeapons);
	}
	
	@Override
	protected void setAnnualMaintananceCost(){
		super.setAnnualMaintananceCost();
		this.annualMaintananceCost += StealthCruiser.numberOfCloakingDevices * 50;
	}

	protected static void updateClockingDevicesAnnualCost(){
		for (StealthCruiser device: StealthCruiser.cloakingDevices) device.annualMaintananceCost += 50;
	}
}
