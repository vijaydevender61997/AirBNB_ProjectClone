package com.AirBNB.service.implementation;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.Converters.Collection;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.AirBNB.dto.RoomDto;
import com.AirBNB.entity.Hotel;
import com.AirBNB.entity.Room;
import com.AirBNB.repositories.HotelRepositories;
import com.AirBNB.repositories.RoomRepositories;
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

	@Override
	public RoomDto createNewRoom(Long hotelId, RoomDto roomDto) {

		log.info("Creating a new  Room  in Hotel with Id: {}", hotelId);

		Hotel hotel = hotelRepositories.findById(hotelId)
				.orElseThrow(() -> new RuntimeException("Hotel not found with the id: " + hotelId));
		Room room = modelMapper.map(roomDto, Room.class);

		room.setHotel(hotel);

		room = roomRepositories.save(room);
		// TODO: create Inventory as soon as room is created and if hotel is active.

		return modelMapper.map(room, RoomDto.class);
	}

	@Override
	public List<RoomDto> getAllRoomsInHotel(Long hotelId) {

		log.info("Getting All hotel with the Hotle Id: {}", hotelId);
		Hotel hotel = hotelRepositories.findById(hotelId)
				.orElseThrow(() -> new RuntimeException("Hotel not found with the id: " + hotelId));

		return hotel.getRooms().stream().map((element) -> modelMapper.map(hotel, RoomDto.class))
				.collect(Collectors.toList());
	}

	@Override
	public RoomDto getRoomById(Long roomId) {

		log.info("Getting room with the  Id: {}", roomId);
		Room room = roomRepositories.findById(roomId)
				.orElseThrow(() -> new RuntimeException("Room not found with the id: " + roomId));

		return modelMapper.map(room, RoomDto.class);
	}

	@Override
	public void deleteRoomById(Long roomId) {

		log.info("Deleting room by id:{}",roomId);
		boolean exists=roomRepositories.existsById(roomId);
		
		if (!exists) {
			throw new RuntimeException("Room not found with the id:"+roomId);
		}
		
		roomRepositories.deleteById(roomId);
		
	}

}
