package com.AirBNB.service.implementation;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.AirBNB.dto.RoomDto;
import com.AirBNB.entity.Hotel;
import com.AirBNB.entity.Room;
import com.AirBNB.exception.ResourceNotFoundException;
import com.AirBNB.repositories.HotelRepositories;
import com.AirBNB.repositories.RoomRepositories;
import com.AirBNB.service.InventoryService;
import com.AirBNB.service.RoomService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class RoomServiceImpl implements RoomService {
	private final HotelRepositories hotelRepositories;
	private final RoomRepositories roomRepositories;
	private final ModelMapper modelMapper;
	private final InventoryService inventoryService;

	@Override
	public RoomDto createNewRoom(Long hotelId, RoomDto roomDto) {

		log.info("Creating a new  Room  in Hotel with Id: {}", hotelId);

		Hotel hotel = hotelRepositories.findById(hotelId)
				.orElseThrow(() -> new ResourceNotFoundException("Hotel not found with the id: " + hotelId));
		Room room = modelMapper.map(roomDto, Room.class);

		room.setHotel(hotel);

		room = roomRepositories.save(room);

		if (hotel.getActive()) {
			inventoryService.initializeRoomForAYear(room);

		}

		return modelMapper.map(room, RoomDto.class);
	}

	@Override
	public List<RoomDto> getAllRoomsInHotel(Long hotelId) {

		log.info("Getting All Rooms with the Hotle Id: {}", hotelId);
		Hotel hotel = hotelRepositories.findById(hotelId)
				.orElseThrow(() -> new ResourceNotFoundException("Hotel not found with the id: " + hotelId));

		return hotel.getRooms().stream().map(room -> modelMapper.map(room, RoomDto.class)).toList();
	}

	@Override
	public RoomDto getRoomById(Long roomId) {

		log.info("Getting room with the  Id: {}", roomId);
		Room room = roomRepositories.findById(roomId)
				.orElseThrow(() -> new ResourceNotFoundException("Room not found with the id: " + roomId));

		return modelMapper.map(room, RoomDto.class);
	}

	@Override
	public void deleteRoomById(Long roomId) {

		log.info("Deleting room by id:{}", roomId);
		Room room = roomRepositories.findById(roomId)
				.orElseThrow(() -> new ResourceNotFoundException("Room not found with the id: " + roomId));

		inventoryService.deleteFutureInventories(room);
		
		
		roomRepositories.deleteById(roomId);

	}

}
