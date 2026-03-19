package annoprac;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CollegeService {

    @Autowired
    private CollegeDAO collegeDAO;

    public void registerCollege(College college) {
        collegeDAO.saveCollege(college);
    }
}