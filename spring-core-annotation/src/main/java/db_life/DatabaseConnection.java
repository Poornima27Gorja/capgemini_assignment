package db_life;

import org.springframework.stereotype.Component;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component
public class DatabaseConnection {

    private String connection;

    public DatabaseConnection() {
        System.out.println("Constructor: Bean Created");
    }

    @PostConstruct
    public void init() {
        connection = "Database Connection Established";
        System.out.println("Init: " + connection);
    }

    public void fetchData() {
        System.out.println("Using connection to fetch data...");
        System.out.println("Select * from student");
    }

    @PreDestroy
    public void closeConnection() {
        System.out.println("Destroy: Closing Database Connection");
        connection = null;
    }
}