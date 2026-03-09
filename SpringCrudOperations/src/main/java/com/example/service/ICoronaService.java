package com.example.service;

import java.util.List;
import java.util.Optional;

import com.example.Model.CoronaVaccine;

public interface ICoronaService {

	public String RegisterVaccine(CoronaVaccine Vaccine);

	// public List<CoronaVaccine> registerAllAndReturn(List<CoronaVaccine>
	// vaccines);

	public Iterable<CoronaVaccine> RegisterInBatch(Iterable<CoronaVaccine> vaccines);
	
	public long  getVaccineCount();
	
	public boolean checkVaccineAvailbilityByBatchNo(Integer ID);
	
	public Iterable<CoronaVaccine> fetechAllDetails();
	
	public Iterable<CoronaVaccine>fetechAllDetailsByIds(Iterable<Integer> ID);
	
	public Optional<CoronaVaccine>fetchVaccineById(Integer ID);
	
	
	public String removeVaccineByID(Integer ID);
	
	

}
