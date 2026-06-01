package com.nit.main.service;
import java.util.Optional;

import com.nit.main.entity.*;

public interface ITravelService {
	
	void addTravel(Travel travel);
	Iterable<Travel> getAllTravels() ;
	Optional<Travel> findTravelById(Long id);
	void deleteTravelById(Long id);
	boolean existsById(Long id);
	long count();
	void delete(Travel travel);
	void deleteAll();


}
