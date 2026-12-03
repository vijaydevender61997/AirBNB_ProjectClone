package com.AirBNB.repositories;

import java.time.LocalDate;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.AirBNB.entity.Inventory;
import com.AirBNB.entity.Room;

@Repository
public interface InventoryRepositories extends JpaRepository<Inventory, Long>{

	
	void deleteByDateAfterAndRoom(LocalDate date
	,Room room);
}
