package com.nit.main.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.nit.main.TravelRepository;
import com.nit.main.entity.Travel;

@Service
public class TravelService implements ITravelService {

	@Autowired
	TravelRepository repository;

	@Override
	public void addTravel(Travel travel) {
		Travel travell = repository.save(travel);
		Long id = travell.getId();
		System.out.println("Record is Inserted With : " + id);
		;

	}

	@Override
	public Iterable<Travel> getAllTravels() {
		Iterable<Travel> all = repository.findAll();
		return all;
	}

	@Override
	public Optional<Travel> findTravelById(Long id) {
		Optional<Travel> byId = repository.findById(id);
		return byId;
	}

	@Override
	public void deleteTravelById(Long id) {
		boolean existsById = repository.existsById(id);
		if (existsById) {
			repository.deleteById(id);
			System.out.println("Record is Deleted Successfully With that Id  :: " + id);
		} else {
			System.out.println("Record is not Delted..!");

		}

	}

	@Override
	public boolean existsById(Long id) {
		boolean existsById = repository.existsById(id);
		return existsById;
	}

	@Override
	public long count() {
		long count = repository.count();
		return count;

	}

	@Override
	public void delete(Travel travel) {
		 
			repository.delete(travel);
			 

	}

	@Override
	public void deleteAll() {

		if (repository.count() > 0) {
			repository.deleteAll();
			System.out.println("All Record is Deleted Successfully");
		} else {
			System.out.println("Table is Empty");
		}
	}

}
