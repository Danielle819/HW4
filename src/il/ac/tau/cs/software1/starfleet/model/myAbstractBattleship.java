package il.ac.tau.cs.software1.starfleet.model;


import java.util.List;
import java.util.Set;

public abstract class myAbstractBattleship extends myAbstractSpaceship {
    protected List<Weapon> weapons;

    public myAbstractBattleship(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers, List<Weapon> weapons){
        this.weapons = weapons;
        super(name, commissionYear, maximalSpeed, crewMembers);
        this.setFirePower();

    }

    // The weapons that are installed on the ship
	public List<Weapon> getWeapon() { return this.weapons; }

    public int getWeaponsCost() {
        int weaponsCost = 0;
		for (Weapon weapon : this.weapons) { weaponsCost += weapon.getAnnualMaintenanceCost(); }
		return weaponsCost;
    }

    protected  void setFirePower(){
        for(Weapon weapon : this.weapons) { 
            this.firePower += weapon.getFirePower(); 
        }
    }

    @Override
    protected void setAnnualMaintananceCost(){
        this.annualMaintananceCost += this.getWeaponsCost();
    }

    @Override
    public String toString(){
        String str = super.toString() + "\n" + 
        "\tWeaponArray=" + this.weapons;

        return str;

    }


    

}
