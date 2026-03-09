package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringCrudOperationsApplication {

	public static void main(String[] args) {
	ApplicationContext ctx=SpringApplication.run(SpringCrudOperationsApplication.class, args);
	/*	
	 CoronaVaccineImple service=ctx.getBean("VaccineServiceImple", CoronaVaccineImple.class);
	 
	 try {
	     
	       List<CoronaVaccine> vaccines= List.of(new CoronaVaccine(null, "Bitwiste", 2, 7238.2),
	   new CoronaVaccine(null, "Bio", 1, 2387.2),
	   new CoronaVaccine(null, "Trop", 3, 873.2),
	   new CoronaVaccine(null, "iosh", 5, 4728.9));
	   
	//CoronaVaccine vaccine= new CoronaVaccine(null, "Bitwiste", 2, 7238.2);
	      // System.out.println(service.RegisterVaccine(vaccine));
	       
	    //   List<CoronaVaccine> SavedVaccine=service.RegisterVaccine(vaccines);
	       
	       System.out.println(service.registerAllAndReturn(vaccines));
	       
	       
	 }
	 catch (DataAccessException e) {
	   // TODO: handle exception
	    e.printStackTrace();
	 }
	 
	 catch (Exception e) {
	  // TODO: handle exception
	   e.printStackTrace();
	}
	
	 ((ConfigurableApplicationContext)ctx).close();
		}
	*/
}
}
