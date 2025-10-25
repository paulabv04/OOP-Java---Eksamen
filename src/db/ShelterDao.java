package db;

import com.mysql.cj.jdbc.MysqlDataSource;
import dto.*;
import properties.ShelterProperties;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ShelterDao {
    private MysqlDataSource ShelterDB;

    private static final String INSERT_SHELTER_SQL = "INSERT INTO Shelter VALUES (?,?,?,?);";
    private static final String INSERT_BIRD_SQL = "INSERT INTO Bird (AnimalID, Species, Name, Age, Vaccinated, CanFly, ShelterID, CageSize) VALUES (?,?,?,?,?,?,?,?);";
    private static final String INSERT_CAT_SQL = "INSERT INTO Cat (AnimalID, Breed, Name, Age, Vaccinated, Neutered, ShelterID, LitterType, DailyLitterAmount) VALUES (?,?,?,?,?,?,?,?,?);";
    private static final String INSERT_DOG_SQL = "INSERT INTO Dog (AnimalID, Breed, Name, Age, Vaccinated, ReadyForAdoption, ShelterID, FoodType, DailyFoodAmount) VALUES (?,?,?,?,?,?,?,?,?);";
    private static final String ALL_DOGS_SQL = "SELECT * FROM Dog;";
    private static final String ALL_CATS_SQL = "SELECT * FROM Cat;";
    private static final String ALL_BIRDS_SQL = "SELECT * FROM Bird;";

    public ShelterDao() {
        ShelterDB = new MysqlDataSource();
        ShelterDB.setPassword(ShelterProperties.PROPS.getProperty("pwd"));
        ShelterDB.setUser(ShelterProperties.PROPS.getProperty("uname"));
        ShelterDB.setDatabaseName(ShelterProperties.PROPS.getProperty("db_name"));
        ShelterDB.setPortNumber(Integer.parseInt(ShelterProperties.PROPS.getProperty("port")));
        ShelterDB.setServerName(ShelterProperties.PROPS.getProperty("host"));
    }

    public MysqlDataSource getShelterDB() {
        return ShelterDB;
    }

    public int insertShelter(Shelter shelter) throws SQLException {
        try (Connection connection = ShelterDB.getConnection();
             PreparedStatement statement = connection.prepareStatement(INSERT_SHELTER_SQL);
        ) {
            statement.setInt(1, shelter.id());
            statement.setString(2, shelter.name());
            statement.setString(3, shelter.address());
            statement.setString(4, shelter.phoneNumber());
            return statement.executeUpdate();
        }
    }

    public int insertBird(Bird bird) throws SQLException {
        try (Connection connection = ShelterDB.getConnection();
             PreparedStatement statement = connection.prepareStatement(INSERT_BIRD_SQL);
        ) {
            statement.setInt(1, bird.getId());
            statement.setString(2, bird.getSpecies());
            statement.setString(3, bird.getName());
            statement.setInt(4, bird.getAge());
            statement.setBoolean(5, bird.isVaccinated());
            statement.setBoolean(6, bird.isCanFly());
            statement.setInt(7, bird.getShelterId());
            statement.setString(8, bird.getCageSize());
            return statement.executeUpdate();
        }
    }

    public int insertCat(Cat cat) throws SQLException {
        try (Connection connection = ShelterDB.getConnection();
             PreparedStatement statement = connection.prepareStatement(INSERT_CAT_SQL);
        ) {
            statement.setInt(1, cat.getId());
            statement.setString(2, cat.getBreed());
            statement.setString(3, cat.getName());
            statement.setInt(4, cat.getAge());
            statement.setBoolean(5, cat.isVaccinated());
            statement.setBoolean(6, cat.getNeutered());
            statement.setInt(7, cat.getShelterId());
            statement.setString(8, cat.getLitterType());
            statement.setInt(9, cat.getDailyLitterAmount());
            return statement.executeUpdate();
        }
    }

    public int insertDog(Dog dog) throws SQLException {
        try (Connection connection = ShelterDB.getConnection();
             PreparedStatement statement = connection.prepareStatement(INSERT_DOG_SQL);
        ) {
            statement.setInt(1, dog.getId());
            statement.setString(2, dog.getBreed());
            statement.setString(3, dog.getName());
            statement.setInt(4, dog.getAge());
            statement.setBoolean(5, dog.isVaccinated());
            statement.setBoolean(6, dog.isReadyForAdoption());
            statement.setInt(7, dog.getShelterId());
            statement.setString(8, dog.getFoodType());
            statement.setInt(9, dog.getDailyFoodAmount());
            return statement.executeUpdate();
        }
    }

    public List<Animal> getAllAnimals() throws SQLException {
        List<Animal> animalList = new ArrayList<>();

        try (Connection connection = ShelterDB.getConnection();
             PreparedStatement statement = connection.prepareStatement(ALL_DOGS_SQL);
        ) {
            ResultSet rs = statement.executeQuery();
            while (rs.next()) {
                Dog dog = new Dog(
                        rs.getInt("AnimalID"),
                        rs.getString("Name"),
                        rs.getInt("Age"),
                        rs.getInt("ShelterID"),
                        rs.getBoolean("Vaccinated"),
                        rs.getString("Breed"),
                        rs.getBoolean("ReadyForAdoption"),
                        rs.getString("FoodType"),
                        rs.getInt("DailyFoodAmount")
                );
                animalList.add(dog);
            }

        }
        try (Connection connection = ShelterDB.getConnection();
             PreparedStatement statement = connection.prepareStatement(ALL_CATS_SQL);
        ) {
            ResultSet rs = statement.executeQuery();
            while (rs.next()) {
                Cat cat = new Cat(
                        rs.getInt("AnimalID"),
                        rs.getString("Name"),
                        rs.getInt("Age"),
                        rs.getInt("ShelterID"),
                        rs.getBoolean("Vaccinated"),
                        rs.getString("Breed"),
                        rs.getBoolean("Neutered"),
                        rs.getString("LitterType"),
                        rs.getInt("DailyLitterAmount")
                );
                animalList.add(cat);
            }

        }

        try (Connection connection = ShelterDB.getConnection();
             PreparedStatement statement = connection.prepareStatement(ALL_BIRDS_SQL);
        ) {
            ResultSet rs = statement.executeQuery();
            while (rs.next()) {
                Bird bird = new Bird(
                        rs.getInt("AnimalID"),
                        rs.getString("Name"),
                        rs.getInt("Age"),
                        rs.getInt("ShelterID"),
                        rs.getBoolean("Vaccinated"),
                        rs.getString("Species"),
                        rs.getBoolean("CanFly"),
                        rs.getString("CageSize")
                );
                animalList.add(bird);
            }

        }
        return animalList;

    }

    public List<Animal> getAllFlyable() throws SQLException {
        List<Animal> flyable = new ArrayList<>();

        try (Connection connection = ShelterDB.getConnection();
             PreparedStatement statement = connection.prepareStatement(ALL_BIRDS_SQL);
        ) {
            ResultSet rs = statement.executeQuery();
            while (rs.next()) {
                if (rs.getBoolean("CanFly")) {
                    Bird bird = new Bird(
                            rs.getInt("AnimalID"),
                            rs.getString("Name"),
                            rs.getInt("Age"),
                            rs.getInt("ShelterID"),
                            rs.getBoolean("Vaccinated"),
                            rs.getString("Species"),
                            rs.getBoolean("CanFly"),
                            rs.getString("CageSize")
                    );
                    flyable.add(bird);
                }

            }
            return flyable;
        }
    }

    public List<Animal> getAllVaccinated() throws SQLException {

        List<Animal> vaccinated = new ArrayList<>();

        try (Connection connection = ShelterDB.getConnection()) {
            try (PreparedStatement birdStmt = connection.prepareStatement(ALL_BIRDS_SQL);
                 ResultSet birdRs = birdStmt.executeQuery()) {

                while (birdRs.next()) {
                    if (birdRs.getBoolean("Vaccinated")) {
                        Bird bird = new Bird(
                                birdRs.getInt("AnimalID"),
                                birdRs.getString("Name"),
                                birdRs.getInt("Age"),
                                birdRs.getInt("ShelterID"),
                                birdRs.getBoolean("Vaccinated"),
                                birdRs.getString("Species"),
                                birdRs.getBoolean("CanFly"),
                                birdRs.getString("CageSize")
                        );
                        vaccinated.add(bird);
                    }
                }
            }
            try (PreparedStatement catStmt = connection.prepareStatement(ALL_CATS_SQL);
                 ResultSet catRs = catStmt.executeQuery()) {

                while (catRs.next()) {
                    if (catRs.getBoolean("Vaccinated")) {
                        Cat cat = new Cat(
                                catRs.getInt("AnimalID"),

                                catRs.getString("Name"),
                                catRs.getInt("Age"),
                                catRs.getInt("ShelterID"),
                                catRs.getBoolean("Vaccinated"),
                                catRs.getString("Breed"),
                                catRs.getBoolean("Neutered"),
                                catRs.getString("LitterType"),
                                catRs.getInt("DailyLitterAmount")
                        );
                        vaccinated.add(cat);
                    }
                }
            }

            try (PreparedStatement dogStmt = connection.prepareStatement(ALL_DOGS_SQL);
                 ResultSet dogRs = dogStmt.executeQuery()) {
                while (dogRs.next()) {
                    if (dogRs.getBoolean("Vaccinated")) {
                        Dog dog = new Dog(
                                dogRs.getInt("AnimalID"),
                                dogRs.getString("Name"),
                                dogRs.getInt("Age"),
                                dogRs.getInt("ShelterID"),
                                dogRs.getBoolean("Vaccinated"),
                                dogRs.getString("Breed"),
                                dogRs.getBoolean("ReadyForAdoption"),
                                dogRs.getString("FoodType"),
                                dogRs.getInt("DailyFoodAmount")
                        );
                        vaccinated.add(dog);
                    }
                }
            }
        }
        return vaccinated;
    }
}


