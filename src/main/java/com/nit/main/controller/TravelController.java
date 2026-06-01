package com.nit.main.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.nit.main.entity.Travel;
import com.nit.main.service.TravelService;

@Controller
public class TravelController {
	
	@Autowired
	TravelService service;
	
	public void insertTravel(Travel travel) {
		service.addTravel(travel);
	}
	
	public Iterable<Travel> getAllTravelsFromSevice() {
	return	service.getAllTravels();
	}
	
	public Optional<Travel> findTravelByIds(Long Id){
		Optional<Travel> travelById = service.findTravelById(Id);
		return travelById;
	}
	
	public void deleteTravelByIds(Long id) {
		service.deleteTravelById(id);
	}
	
	public boolean checkExistByIdsOrNot(Long id) {
		boolean existsById = service.existsById(id);
		return existsById;
	}
	
	public long counts() {
		long count = service.count();
		return count;
	}
	
	public void deleteEntity(Travel travel) {
		service.delete(travel);
	}
	
	public void deleteAlls() {
		service.deleteAll();
	}
		

}
