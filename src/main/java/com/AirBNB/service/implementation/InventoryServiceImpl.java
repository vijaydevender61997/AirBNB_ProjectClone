package com.AirBNB.service.implementation;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.springframework.stereotype.Service;

import com.AirBNB.entity.Inventory;
import com.AirBNB.entity.Room;
import com.AirBNB.repositories.InventoryRepositories;
import com.AirBNB.service.InventoryService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class InventoryServiceImpl implements InventoryService {

	private final InventoryRepositories inventoryRepositories;
	// private final

	@Override
	public void initializeRoomForAYear(Room room) {
log.info("Initializing room for Year{}");
		LocalDate today = LocalDate.now();
		LocalDate endDate = today.plusYears(1);

		for (; !today.isAfter(endDate); today= today.plusDays(1)) {
			Inventory inventory = Inventory.builder().hotel(room.getHotel()).room(room).bookedCount(0)
					.city(room.getHotel().getCity()).date(today).price(room.getBasePrice()).surgeFactor(BigDecimal.ONE)
					.totalCount(room.getTotalCount()).closed(false).build();

			inventoryRepositories.save(inventory);

		}

	}

	@Override
	public void deleteFutureInventories(Room room) {

		LocalDate today=LocalDate.now();
		
		inventoryRepositories.deleteByDateAfterAndRoom(today, room);
		
		
	}

}
