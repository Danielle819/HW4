package il.ac.tau.cs.software1.starfleet.model;


import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Optional;
import java.util.Comparator;


public class StarfleetManager {

	/**
	 * Returns a list containing string representation of all fleet ships, sorted in descending order by
	 * fire power, and then in descending order by commission year, and finally in ascending order by
	 * name
	 */
	public static List<String> getShipDescriptionsSortedByFirePowerAndCommissionYear (Collection<Spaceship> fleet) {
		List<Spaceship> listFleet = new ArrayList<>(fleet);
		mySpaceshipComparator<Spaceship> comparator = new mySpaceshipComparator<>();
		Collections.sort(listFleet, comparator);
		List<String> listStrings = new ArrayList<>();
		for (Spaceship spaceship : listFleet) {listStrings.add(spaceship.toString());}
		return listStrings;
	}

	/**
	 * Returns a map containing ship type names as keys (the class name) and the number of instances created for each type as values
	 */
	public static Map<String, Integer> getInstanceNumberPerClass(Collection<Spaceship> fleet) {
		Map<String, Integer> freqMap = new HashMap<>();
		for (Spaceship spaceship : fleet) {
			String spaceshipType = spaceship.getClass().getSimpleName();
			freqMap.put(spaceshipType, freqMap.getOrDefault(spaceshipType, 0) + 1);
		}		
		return freqMap;

	}


	/**
	 * Returns the total annual maintenance cost of the fleet (which is the sum of maintenance costs of all the fleet's ships)
	 */
	public static int getTotalMaintenanceCost (Collection<Spaceship> fleet) {
		int totalAnnualCost = 0;
		for (Spaceship spaceship : fleet) totalAnnualCost += spaceship.getAnnualMaintenanceCost();
		return totalAnnualCost;

	}


	/**
	 * Returns a set containing the names of all the fleet's weapons installed on any ship
	 */
	public static Set<String> getFleetWeaponNames(Collection<Spaceship> fleet) {
		Set<String> weaponSet = new HashSet<>();
		List<Weapon> weapons = null; String weaponName;
		for (Spaceship spaceship : fleet){
			if (spaceship instanceof myAbstractBattleship) {
				weapons = ((myAbstractBattleship)spaceship).getWeapon();
				for (Weapon weapon : weapons) {
					weaponName = weapon.getName();
					if(!weaponSet.contains(weaponName))
						weaponSet.add(weaponName);
				}
			}
		}
		return weaponSet;
	}

	/*
	 * Returns the total number of crew-members serving on board of the given fleet's ships.
	 * This method is given to you as an example. Do not change it.
	 */
	public static int getTotalNumberOfFleetCrewMembers(Collection<Spaceship> fleet) {
		int numberOfCrewMembers = 0;
		for (Spaceship ship : fleet) {
			numberOfCrewMembers += ship.getCrewMembers().size();
		}
		return numberOfCrewMembers;

	}

	/*
	 * Returns the average age of all officers serving on board of the given fleet's ships.
	 * This method is given to you as well, but it has a bug: see Question 10.
	 */
	public static float getAverageAgeOfFleetOfficers(Collection<Spaceship> fleet) {
		float sumOfAges = 0.0f;
		float numberOfOfficers = 0.0f;
		for (Spaceship ship : fleet) {
			for (CrewMember crewMember : ship.getCrewMembers()) {
				if (crewMember instanceof Officer) {
					sumOfAges += crewMember.getAge();
					numberOfOfficers++;
				}
			}
		}
		return sumOfAges / numberOfOfficers;
	}

	/*
	 * Returns a map mapping the highest ranking officer on each ship (as keys), to his ship (as values).
	 * Ships that have no officers are ignored.
	 */
	public static Map<Officer, Spaceship> getHighestRankingOfficerPerShip(Collection<Spaceship> fleet) {
		Map<Officer, Spaceship> officerMap = new HashMap<>();
		Set<? extends CrewMember> crewMembers; Set<Officer> officers; 
		Optional<Officer> highestOp; Officer highest;
		for(Spaceship spaceship : fleet){
			crewMembers = spaceship.getCrewMembers();
			officers = new HashSet<>();
			for (CrewMember crewMember: crewMembers) 
				if (crewMember instanceof Officer) 
					officers.add((Officer)crewMember);
			if (!officers.isEmpty()){
				highestOp = officers.stream().max(new myOfficerComparator<Officer>());
				highest = highestOp.get();
				officerMap.put(highest, spaceship);
			}
		}
		return officerMap;

	}

	/*
	 * Returns a List of entries representing ranks and their occurrences.
	 * Each entry represents a pair composed of an officer rank, and the number of its occurrences among starfleet personnel.
	 * The returned list is sorted ascendingly based on the number of occurrences, and ranks with the same
	 * number of occurrences are sorted ascendingly by rank. Ranks that no officer has are not included.
	 */
	public static List<Map.Entry<OfficerRank, Integer>> getOfficerRanksSortedByPopularity(Collection<Spaceship> fleet) {
		Map<OfficerRank, Integer> freqMap = new HashMap<>();
		Set<? extends CrewMember> crewMembers; Set<Officer> officers; OfficerRank rank;
		for(Spaceship spaceship : fleet){
			crewMembers = spaceship.getCrewMembers();
			officers = new HashSet<>();
			for (CrewMember crewMember: crewMembers) 
				if (crewMember instanceof Officer) 
					officers.add((Officer)crewMember);
			for (Officer officer : officers){
				rank = officer.getRank();
				freqMap.put(rank, freqMap.getOrDefault(rank, 0)+1);
			}
		}
		List<Map.Entry<OfficerRank, Integer>> list = new ArrayList<>() ;
		for (Map.Entry<OfficerRank, Integer> entry: freqMap.entrySet()) list.add(entry);
		Comparator<Map.Entry<OfficerRank, Integer>> comparator = 
		Map.Entry.<OfficerRank, Integer>comparingByValue().thenComparing(Map.Entry.<OfficerRank, Integer>comparingByKey());
		Collections.sort(list, comparator);

		return list;
	}

}
