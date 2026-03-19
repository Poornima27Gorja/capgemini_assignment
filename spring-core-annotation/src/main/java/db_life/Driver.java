package db_life;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {

    public static void main(String[] args) {

        AnnotationConfigApplicationContext ac =
                new AnnotationConfigApplicationContext(MyConfig.class);

        DatabaseConnection db =
                ac.getBean(DatabaseConnection.class);

        db.fetchData();

        ac.close();
    }
}