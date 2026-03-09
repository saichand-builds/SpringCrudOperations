package com.example.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Controller;

import com.example.Model.CoronaVaccine;
import com.example.service.ICoronaService;

@Controller
public class CrudRepoRunner implements CommandLineRunner {

	@Autowired
	private ICoronaService service;

	@Override
	public void run(String... args) throws Exception {

		/*	  try 
			  {
				  CoronaVaccine vaccine= new CoronaVaccine(null, "Yuoi", 2, 82378.2);
			  }
			  System.out.println(service.RegisterVaccine(vaccine)); 
			  } 
		catch (DataAccessException e) 
		{ 
			// TODO: handle exception e.printStackTrace(); }
		}
			  catch (Exception e) { // TODO: handle exception e.printStackTrace(); }
			*/

		/*  try {
		
		 Iterable<CoronaVaccine> listVaccines= service.RegisterInBatch(List.of
		(new CoronaVaccine(1, "Riu", 2, 8727.2),
		new CoronaVaccine(2, "fn", 1, 37.2),
		new CoronaVaccine(3, "uy", 5, 4427.2),
		new CoronaVaccine(4, "tr", 6, 6337.2),
		new CoronaVaccine(5, "oi", 3, 5677.2)
			));	*/

//	  List.of();  ->  java 9 Immutable of java objects we can create.

//	  Arrays.asList();   -> we get mutable list of objects
		/*
		  Iterable<CoronaVaccine> listVaccines= service.RegisterInBatch(Arrays.asList
					(new CoronaVaccine(1, "Riu", 2, 8727.2),
					new CoronaVaccine(2, "fn", 1, 37.2),
					new CoronaVaccine(3, "uy", 5, 4427.2),
					new CoronaVaccine(4, "tr", 6, 6337.2),
					new CoronaVaccine(5, "oi", 3, 5677.2)
						));
		  
		 			//System.out.println(listVaccines.);  // didn;t get the method use for each method here
		 
		 		  listVaccines.forEach(Vaccine -> System.out.println(Vaccine.getBatch_Id()));
		 }
		 catch (DataAccessException e) {
		// TODO: handle exception
		  e.printStackTrace();
		}
		 catch (Exception e) {
		// TODO: handle exception
		  e.printStackTrace();
		}
		*/
		/*	try {
				System.out.println("Records  Count" + service.getVaccineCount());
			} catch (DataAccessException e) {
				// TODO: handle exception
				e.printStackTrace();
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		
			try {
		
				System.out.println("registration bactch is availble " + service.checkVaccineAvailbilityByBatchNo(52));
			} catch (DataAccessException e) {
				// TODO: handle exception
				e.printStackTrace();
		
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}*/
		/*
			System.out.println("----------------------------- findAll");
		try {
			
		//	System.out.println("find all the records "+service.fetechAllDetails());
			
			Iterable<CoronaVaccine>ItList=service.fetechAllDetails();
			
			ItList.forEach(vaccine  -> {System.out.println(vaccine);});
			
			service.fetechAllDetails().forEach(vaccine ->System.out.println(vaccine));
			
			System.out.println("-----------------------------");
			
			service.fetechAllDetails().forEach(System.out::println);    //-> method reference
			
			
			System.out.println("---------------------------------");
			
			Arrays.asList(service.fetechAllDetails()).stream().forEach(System.out ::println);
			
			Arrays.asList(service.fetechAllDetails()).stream().map(vac1->vac1).forEach(System.out:: println);
			
		}
		
		 catch (DataAccessException e) {
				// TODO: handle exception
				e.printStackTrace();
		
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
			*/

		/*		try {
		
					Iterable<CoronaVaccine> ItList = service.fetechAllDetailsByIds(List.of(52, 2, 3));
		
					ItList.forEach(vaccine -> {
						System.out.println(vaccine);
					});
		
					service.fetechAllDetailsByIds(List.of(2, 52, 4)).forEach(System.out::println);
		
					System.out.println("------------------------");
		
					Arrays.asList(service.fetechAllDetailsByIds(List.of(2, 4, 5))).stream().forEach(System.out::println);
		
					System.out.println("-------------------------");
		
					Arrays.asList(service.fetechAllDetailsByIds(List.of(3, 4, 6))).stream().map(vac1 -> vac1)
							.forEach(System.out::println);
				} catch (DataAccessException e) {
					// TODO: handle exception
					e.printStackTrace();
				} catch (Exception e) {
					// TODO: handle exception
					e.printStackTrace();
				} */

		System.out.println("-------------------------------");

		/*	try {
				
				Optional<CoronaVaccine>opt=service.fetchVaccineById(51);
				if(opt.isPresent()) {
					System.out.println(opt.get());
				}
				else {
					//System.out.println("record not found");
					
					opt.orElseThrow(()-> new IllegalArgumentException("Record Not FOund"));
				}
				
			} catch (DataAccessException e) {
				// TODO: handle exception
				
				e.printStackTrace();
			}
			catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}*/

		// CoronaVaccine vaccine= service.fetchVaccineById(5).orElseThrow(()-> new
		// IllegalArgumentException("Not Found"));
		// CoronaVaccine vaccine1=service.fetchVaccineById(8).orElse(new
		// CoronaVaccine())
		CoronaVaccine vaccine2 = service.fetchVaccineById(7).orElseGet(() -> new CoronaVaccine());

		// System.out.println(vaccine2);
		
		try {
			System.out.println(service.removeVaccineByID(2));
		}
		catch (Exception e) {
			// TODO: handle exception
			
			e.printStackTrace();	
		}
			
		}

	}

