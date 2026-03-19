package annoprac;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class CollegeController {

    public static void main(String[] args) {

        ApplicationContext context =
                new AnnotationConfigApplicationContext(MyConfig.class);

        CollegeService service = context.getBean(CollegeService.class);

        service.registerCollege(new College(101, "LPU"));
        
        
        
    }
}