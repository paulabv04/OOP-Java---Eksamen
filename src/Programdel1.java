import db.ShelterDao;
import dto.Bird;
import dto.Cat;
import dto.Dog;
import dto.Shelter;

import java.io.File;
import java.io.FileNotFoundException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Programdel1 {

    private final ShelterDao dao;

    public Programdel1() {
        dao = new ShelterDao();
    }

    public void readFile() throws FileNotFoundException, SQLException {
        System.out.println("Importing data from animals.txt to ShelterDB");
        File file = new File("files/animals.txt");
        try (Scanner scanner = new Scanner(file);
             Connection connection = dao.getShelterDB().getConnection()) {
            boolean autoCommit = connection.getAutoCommit();
            connection.setAutoCommit(false);
            try {

                    int nrOfShelters = Integer.parseInt(scanner.nextLine().trim());
                    for (int i = 0; i < nrOfShelters; i++) {
                        Shelter shelter = readShelter(scanner);
                        dao.insertShelter(shelter);
                        connection.commit();
                    }

                    List<String> animals = new ArrayList<>();
                    scanner.nextLine();

                    while (scanner.hasNextLine()) {
                        String lineAnimal = scanner.nextLine().trim();
                        if (lineAnimal.equals("---")) {
                            readAnimal(animals);
                            connection.commit();
                            animals.clear();
                        } else {
                            animals.add(lineAnimal);
                        }
                    }
                    if (!animals.isEmpty()) {
                        readAnimal(animals);
                        connection.commit();
                    }

            } catch (SQLException e) {
                connection.rollback();
                System.err.println("Feil under importering:");
                e.printStackTrace();
            } finally {
                connection.setAutoCommit(autoCommit);
            }
        }
        System.out.println("Data importert.");
    }


    private void readAnimal(List<String> animals) throws SQLException {
        if (animals.size() < 6) return;
        int id = Integer.parseInt(animals.get(0));
        String name = animals.get(1);
        int age = Integer.parseInt(animals.get(2));
        boolean vaccinated = Boolean.parseBoolean(animals.get(3));
        int shelterId = Integer.parseInt(animals.get(4));
        String type = animals.get(5);

        switch (type) {
            case "Hund" -> {
                if (animals.size() < 10) return;
                String breed = animals.get(6);
                boolean ready = Boolean.parseBoolean(animals.get(7));
                String foodType = animals.get(8);
                int foodAmount = Integer.parseInt(animals.get(9));
                Dog dog = new Dog(id, name, age, shelterId, vaccinated, breed, ready, foodType, foodAmount);
                dao.insertDog(dog);
            }

            case "Katt" -> {
                if (animals.size() < 10) return;
                String breed = animals.get(6);
                boolean neutered = Boolean.parseBoolean(animals.get(7));
                String litterType = animals.get(8);
                int litterAmount = Integer.parseInt(animals.get(9));
                Cat cat = new Cat(id, name, age, shelterId, vaccinated, breed, neutered, litterType, litterAmount);
                dao.insertCat(cat);
            }

            case "Fugl" -> {
                if (animals.size() < 9) return;
                String species = animals.get(6);
                boolean canFly = Boolean.parseBoolean(animals.get(7));
                String cageSize = animals.get(8);
                Bird bird = new Bird(id, name, age, shelterId, vaccinated, species, canFly, cageSize);
                dao.insertBird(bird);
            }
            default -> throw new IllegalArgumentException("Ukjent dyretype: " + type);
        }
    }

    private Shelter readShelter(Scanner scanner) {
        String ID = scanner.nextLine();
        String name = scanner.nextLine();
        String address = scanner.nextLine();
        String phone = scanner.nextLine();
        scanner.nextLine();

        int id = Integer.parseInt(ID);

        return new Shelter(id, name, address, phone);
    }
}
