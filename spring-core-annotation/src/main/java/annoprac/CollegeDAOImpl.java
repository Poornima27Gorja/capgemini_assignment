package annoprac;

import org.springframework.stereotype.Repository;

@Repository
public class CollegeDAOImpl implements CollegeDAO {

    @Override
    public void saveCollege(College college) {
        System.out.println("College Saved Successfully");
        System.out.println("Id: " + college.getId());
        System.out.println("Name: " + college.getName());
    }
}