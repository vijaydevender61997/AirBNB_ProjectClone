package com.AirBNB.service;

import com.AirBNB.entity.Room;

public interface InventoryService {

	void initializeRoomForAYear(Room room);
	void deleteFutureInventories(Room room);
	
	
	
	
}
