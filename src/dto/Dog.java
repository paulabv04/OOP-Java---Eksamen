package dto;

public class Dog extends Animal{
    private String breed;
    private boolean readyForAdoption;
    private String foodType;
    private int dailyFoodAmount;

    public Dog(int id, String name, int age, int shelterId, boolean vaccinated, String breed,
               boolean readyForAdoption, String foodType, int dailyFoodAmount) {
        super(id, name, age, shelterId, vaccinated);
        this.breed = breed;
        this.readyForAdoption = readyForAdoption;
        this.foodType = foodType;
        this.dailyFoodAmount = dailyFoodAmount;
    }


    public String getBreed() {return breed;}

    public boolean isReadyForAdoption() {return readyForAdoption;}

    public String getFoodType() {return foodType;}

    public int getDailyFoodAmount() {return dailyFoodAmount;}

    @Override
    public String getType() {return "Dog";}

    @Override
    public String toString() {
        return "Dog{" +
                "breed='" + breed + '\'' +
                ", readyForAdoption=" + readyForAdoption +
                ", foodType='" + foodType + '\'' +
                ", dailyFoodAmount=" + dailyFoodAmount +
                "} " + super.toString();
    }
}
