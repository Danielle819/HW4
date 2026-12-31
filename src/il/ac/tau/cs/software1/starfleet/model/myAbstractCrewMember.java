package il.ac.tau.cs.software1.starfleet.model;

public abstract class myAbstractCrewMember implements  CrewMember{
    protected String name;
    protected int age;
    protected int yearsInService;

    public String getName() {return this.name;}
    public int getAge() {return this.age;}
    public int getYearsInService() {return this.yearsInService;}

    @Override
    public boolean equals(Object other){
        if(!(other instanceof myAbstractCrewMember)) return false;
        return this.name.equals(((myAbstractCrewMember)other).name);
    }
    @Override
    public int hashCode(){
        return this.name.hashCode();
    }


    public myAbstractCrewMember(int age, int yearsInService, String name){
        this.name = name;
        this.age = age;
        this.yearsInService = yearsInService;
    }

    @Override
    public String toString(){
        String str = this.getClass().getSimpleName() + "\tName=" + this.name + "\tAge=" + this.age + "\tYearsInService=" +this.yearsInService;
        return str;
    }
}
