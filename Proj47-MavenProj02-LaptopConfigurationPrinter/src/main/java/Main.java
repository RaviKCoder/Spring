import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.ravi.cnfg.AppConfig;
import com.ravi.sbeans.LaptopService;

public class Main {

	public static void main(String[] args) {
		AnnotationConfigApplicationContext ac=new AnnotationConfigApplicationContext(AppConfig.class);
		LaptopService laptopService = ac.getBean(LaptopService.class);
		
		laptopService.printLaptopDetails();
	}

}
