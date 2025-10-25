package dto;

public class Cat extends Animal{
    private String breed;
    private boolean neutered;
    private String litterType;
    private int dailyLitterAmount;

    public Cat(int id, String name, int age, int shelterId, boolean vaccinated, String breed,
               boolean neutered, String litterType, int dailyLitterAmount) {
        super(id, name, age, shelterId, vaccinated);
        this.breed = breed;
        this.neutered = neutered;
        this.litterType = litterType;
        this.dailyLitterAmount = dailyLitterAmount;
    }

    public String getBreed() {return breed;}

    public boolean getNeutered() {return neutered;}

    public String getLitterType() {return litterType;}

    public int getDailyLitterAmount() {return dailyLitterAmount;}

    @Override
    public String getType() {return "Cat";}

    @Override
    public String toString() {
        return "Cat{" +
                "breed='" + breed + '\'' +
                ", neutered=" + neutered +
                ", litterType='" + litterType + '\'' +
                ", dailyLitterAmount=" + dailyLitterAmount +
                "} " + super.toString();
    }
}
