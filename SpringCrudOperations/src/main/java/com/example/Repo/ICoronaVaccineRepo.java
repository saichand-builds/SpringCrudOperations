package com.example.Repo;

import org.springframework.data.repository.CrudRepository;

import com.example.Model.CoronaVaccine;

public interface ICoronaVaccineRepo  extends CrudRepository<CoronaVaccine, Integer>{

}
