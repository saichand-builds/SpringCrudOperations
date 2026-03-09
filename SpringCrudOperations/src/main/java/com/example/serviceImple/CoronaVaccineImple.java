package com.example.serviceImple;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Model.CoronaVaccine;
import com.example.Repo.ICoronaVaccineRepo;
import com.example.service.ICoronaService;

@Service("VaccineServiceImple")

public class CoronaVaccineImple implements ICoronaService {

	@Autowired
	private ICoronaVaccineRepo repo;

	@Override
	public String RegisterVaccine(CoronaVaccine Vaccine) {

		CoronaVaccine savedVaccine = null;

		if (Vaccine != null)
			/**
			 * Save operations
			 */
			savedVaccine = repo.save(Vaccine);

		return savedVaccine != null ? "Vaccine is Registered " + savedVaccine.getBatch_Id()
				: "Vaccine is Registerd is Failed";
	}

//  
//  
//  @Override 
//  public List<CoronaVaccine> registerAllAndReturn(List<CoronaVaccine> vaccines) {
//            
//   return StreamSupport.stream(repo.saveAll(vaccines).spliterator(),false).collect(Collectors.toList());
//  }
//  

	@Override
	public Iterable<CoronaVaccine> RegisterInBatch(Iterable<CoronaVaccine> vaccines) {
		if (vaccines != null) {
			return repo.saveAll(vaccines);
		} else {
			throw new IllegalArgumentException("batch insertion is failed");
		}

	}

	@Override
	public long getVaccineCount() {
		return repo.count();
	}

	@Override
	public boolean checkVaccineAvailbilityByBatchNo(Integer ID) {
		return repo.existsById(ID);
	}
	
	@Override
	public Iterable<CoronaVaccine> fetechAllDetails() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}
	
	@Override
	public Iterable<CoronaVaccine> fetechAllDetailsByIds(Iterable<Integer> ID) {
		return repo.findAllById(ID);
	}
	
	@Override
	public Optional<CoronaVaccine> fetchVaccineById(Integer ID) {
		// TODO Auto-generated method stub
		return repo.findById(ID);
	}
	
	
	@Override
	public String removeVaccineByID(Integer ID) {
		
		Optional<CoronaVaccine>opt=repo.findById(ID);
		if(opt.isPresent()) {	
			repo.deleteById(ID);
			return "record is deleted";
		}
		else {
		return "Record not found";
	}
	}

}
