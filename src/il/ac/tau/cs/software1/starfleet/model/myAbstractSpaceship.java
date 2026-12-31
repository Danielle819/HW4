package il.ac.tau.cs.software1.starfleet.model;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public abstract class myAbstractSpaceship implements Spaceship {
    protected String name;
    protected int commissionYear;
    protected float maximalSpeed;
    protected int firePower;
    protected Set<? extends CrewMember> crewMembers;
    protected int annualMaintananceCost;


    public myAbstractSpaceship(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers) {
		this.name = name;
        this.commissionYear = commissionYear;
        this.maximalSpeed = maximalSpeed;
        this.crewMembers = crewMembers;
        this.firePower = 10;
        this.setAnnualMaintananceCost();
	}

    public String getName() { return this.name; }

	public int getCommissionYear() { return this.commissionYear; }

	public float getMaximalSpeed() { return this.maximalSpeed; }

	public int getFirePower() { return this.firePower; }

	public Set<? extends CrewMember> getCrewMembers() { return this.crewMembers; }

	public int getAnnualMaintenanceCost() { return this.annualMaintananceCost;}

    @Override
    public boolean equals(Object other){
        if (!(other instanceof myAbstractSpaceship)) return false;
        return this.name.equals(((myAbstractSpaceship)other).name);
    }
    @Override
    public int hashCode(){
        return this.name.hashCode();
    }

    protected abstract void setAnnualMaintananceCost();

    public int numberOfCrewMembers() { return this.crewMembers.size(); }

    @Override
    public String toString(){
        String str = this.getClass().getSimpleName() + "\n" +
        "\tName=" + this.name + "\n" +
        "\tCommissionYear=" + this.commissionYear + "\n" +
        "\tMaximalSpeed=" + this.maximalSpeed + "\n" +
        "\tFirePower=" + this.firePower + "\n" +
        "\tCrewMembers=" + this.crewMembers.size() + "\n" +
        "\tAnnualMaintenanceCost=" + this.annualMaintananceCost;
        return str;
    }

    public static void main(String[] args){
        Set<CrewMember> crew = new HashSet<>();
        crew.add(new CrewWoman(28, 3, "Noa"));
        crew.add(new Officer("Tamar", 41, 15, OfficerRank.Captain));
        crew.add(new Cylon("Six", 5, 2, 6));
        List<Weapon> weapons = new ArrayList<>();
        weapons.add(new Weapon("Laser Cannons", 10, 100)); // fire power, cost
        weapons.add(new Weapon("Photon Torpedoes", 60, 450));

        Officer tamar = new Officer("Tamar", 41, 15, OfficerRank.Captain);
        System.out.println(tamar.getYearsInService()); // -> 15
        System.out.println(tamar.equals(new Officer("Tamar", 41, 15, OfficerRank.Captain))); // -> true
        System.out.println(crew.contains(new Cylon("Six", 5, 2, 6))); // -> true // found by its hash code
        
        TransportShip transportShip = new TransportShip("USS Lantree", 2371, 5.5f, crew, 50, 20);
        System.out.println(transportShip.getFirePower()); // -> 10
        System.out.println(transportShip.getAnnualMaintenanceCost()); // -> 3310 // 3000 + 5 * 50 + 3 * 20
        
        Fighter fighter = new Fighter("USS Carmel", 2380, 7.5f, crew, weapons);
        System.out.println(fighter.getFirePower()); // -> 80 // 10 + 10 + 60
        System.out.println(fighter.getAnnualMaintenanceCost()); // -> 10550 // 2500 + 550 + 7500
        Bomber bomber = new Bomber("USS Hermon", 2365, 3.0f, crew, weapons, 3);
        System.out.println(bomber.getAnnualMaintenanceCost()); // -> 5385 // 5000 + 550 * 7 / 10
        
        StealthCruiser stealthCruiser = new StealthCruiser("USS Gilboa", 2390, 9.0f, crew);
        System.out.println(stealthCruiser.getFirePower()); //-> 20 // the standard weapons
        System.out.println(stealthCruiser.getAnnualMaintenanceCost()); // -> 11750
        // if it is the third one:
        // 2500 + 100 + 9000
        Set<CrewWoman> humans = new HashSet<>();
        humans.add(new Officer("Tamar", 41, 15, OfficerRank.Captain));
        humans.add(new Officer("Noa", 41, 15, OfficerRank.Commander));
        Set<Cylon> cylons = new HashSet<>();
        cylons.add(new Cylon("Six", 5, 2, 6));
        
        ColonialViper colonialViper = new ColonialViper("Viper 7", 2401, 7.2f, humans, weapons);
        System.out.println(colonialViper.getAnnualMaintenanceCost()); // -> 9150 // 4000 + 550 + 500 * 2 + 3600
        CylonRaider cylonRaider = new CylonRaider("Raider 3", 2056, 3.5f, cylons, weapons);
        System.out.println(cylonRaider.getAnnualMaintenanceCost()); // -> 8750 // 3500 + 550 + 500 * 1 + 4200
        
        System.out.println(transportShip);
        System.out.println(fighter);
        System.out.println(bomber);
        System.out.println(stealthCruiser);
        System.out.println(colonialViper);
        System.out.println(cylonRaider);
    }
}
