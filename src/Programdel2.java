import db.ShelterDao;
import dto.Animal;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Programdel2 {
    private ShelterDao dao;

    public Programdel2(){ dao = new ShelterDao();}

    public void meny() {

        String choice = "";
        Scanner input = new Scanner(System.in);
        while(!choice.equals("q")) {

            System.out.println("Choose a option 1-4:");
            System.out.println("1: Show info about the animals");
            System.out.println("2: Show info about animals that can fly");
            System.out.println("3: Show all vaccinated animals");
            System.out.println("4: Show all animals younger than(choose age)");
            System.out.println("q: Quit");

            choice = input.nextLine().toLowerCase();

            switch (choice) {
                case "q" -> quit();
                case "1" -> allAnimals();
                case "2" -> flyableAnimals();
                case "3" -> vaccinatedAnimals();
                case "4" -> youngerAnimals(input);
                default -> System.out.println("You need to write number 1-4 or 'q' to quit");

            }
        }

    }

    private void youngerAnimals(Scanner input) {
        System.out.println("Write how many years: ");

        int year;

        try{
            year = Integer.parseInt(input.nextLine());
        } catch (NumberFormatException e){
            System.out.println("Please write a year");
            return;
        }

        try{
            List<Animal> allAnimal = dao.getAllAnimals();
            List<Animal> youngerThan = new ArrayList<>();

            for(Animal animal : allAnimal){
                if(animal.getAge()< year){
                    youngerThan.add(animal);
                }
            }
            if(youngerThan.isEmpty()){
                System.out.println("Cant find vehicles with a model older than: "+year);
            }else {
                System.out.println("Vehicles with models older than year "+year+":");
                youngerThan.forEach(System.out::println);
            }
        } catch (SQLException e){
            System.out.println("Cant get vehicles: "+e.getMessage());
        }


    }

    private void vaccinatedAnimals() {
        try{
            List<Animal> vaccinated = dao.getAllVaccinated();
            if (vaccinated.isEmpty()){
                System.out.println("Cant get vaccinated animals");
            } else {
                vaccinated.forEach(System.out::println);
            }
        } catch (SQLException e){
            System.out.println("Exception: "+e.getMessage());
        }

    }

    private void flyableAnimals() {
        try{
            List<Animal> flyable = dao.getAllFlyable();
            if (flyable.isEmpty()){
                System.out.println("Cant get flyable animals");
            } else {
                flyable.forEach(System.out::println);
            }
        } catch (SQLException e){
            System.out.println("Exception: "+e.getMessage());
        }
    }

    private void allAnimals() {
        try{
            List<Animal> animalList = dao.getAllAnimals();
            if (animalList.isEmpty()){
                System.out.println("Cant get animals...");
            } else {
                animalList.forEach(System.out::println);
            }
        } catch (SQLException e){
            System.out.println("Exception: "+e.getMessage());
        }
    }

    private void quit() {
        System.out.println("Bye!");
    }
    


}
