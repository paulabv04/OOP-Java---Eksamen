package dto;

import java.util.Objects;

public abstract class Animal {
    private int id;
    private String name;
    private int age;
    private boolean vaccinated;
    private int shelterId;

    public Animal(int id, String name, int age, int shelterId, boolean vaccinated){
        this.id = id;
        this.name = name;
        this.age = age;
        this.vaccinated = vaccinated;
        this.shelterId = shelterId;
    }

    public int getId() {return id;}

    public String getName() {return name;}

    public int getAge() {return age;}

    public boolean isVaccinated() {return vaccinated;}

    public int getShelterId() {return shelterId;}

    public abstract String getType();

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Animal animal = (Animal) o;
        return id == animal.id && age == animal.age && vaccinated == animal.vaccinated && shelterId == animal.shelterId && Objects.equals(name, animal.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, age, vaccinated, shelterId);
    }

    @Override
    public String toString() {
        return "dto.Animal{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", vaccinated=" + vaccinated +
                ", shelterId=" + shelterId +
                '}';
    }
}


