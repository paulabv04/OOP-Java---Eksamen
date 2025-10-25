package dto;

public class Bird extends Animal{
    private String species;
    private boolean canFly;
    private String cageSize;

    public Bird(int id, String name, int age, int shelterId, boolean vaccinated, String species, boolean canFly,
    String cageSize) {
        super(id, name, age, shelterId, vaccinated);
        this.species = species;
        this.canFly = canFly;
        this.cageSize = cageSize;
    }

    public String getSpecies() {return species;}

    public boolean isCanFly() {return canFly;}

    public String getCageSize() {return cageSize;}

    @Override
    public String getType() {return "Bird";}

    @Override
    public String toString() {
        return "Bird{" +
                "species='" + species + '\'' +
                ", canFly=" + canFly +
                ", cageSize='" + cageSize + '\'' +
                "} " + super.toString();
    }
}
