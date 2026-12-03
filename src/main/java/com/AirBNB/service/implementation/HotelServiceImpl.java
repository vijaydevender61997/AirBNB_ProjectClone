package com.AirBNB.service.implementation;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.AirBNB.dto.HotelDto;
import com.AirBNB.entity.Hotel;
import com.AirBNB.entity.Room;
import com.AirBNB.exception.ResourceNotFoundException;
import com.AirBNB.repositories.HotelRepositories;
import com.AirBNB.service.HotelService;
import com.AirBNB.service.InventoryService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class HotelServiceImpl implements HotelService {

	private final HotelRepositories hotelRepositories;
	private final ModelMapper modelMapper;
	private final InventoryService inventoryService;

	@Override
	public HotelDto createHotel(HotelDto hotelDto) {

		log.info("creating new hotel with name :{}", hotelDto.getName());

		Hotel hotel = modelMapper.map(hotelDto, Hotel.class);

		hotel.setActive(false);

		hotel = hotelRepositories.save(hotel);

		log.info("created new hotel with Id :{}", hotel.getId());

		return modelMapper.map(hotel, HotelDto.class);
	}

	@Override
	public HotelDto getHotelById(Long id) {
		log.info("Getting the hotel with the Id: {}", id);

		Hotel hotel = hotelRepositories.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Hotel not found with ID: " + id));

		return modelMapper.map(hotel, HotelDto.class);
	}

	@Override
	public HotelDto updateHotelById(Long id, HotelDto hotelDto) {

		log.info("Updatting the hotel with the Id: {}", id);

		Hotel hotel = hotelRepositories.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Hotel not found with the ID:" + id));

		modelMapper.map(hotelDto, hotel);
		hotel.setId(id);
		hotel.setAmenities(hotelDto.getAmenities());

		hotel = hotelRepositories.save(hotel);

		return modelMapper.map(hotel, HotelDto.class);
	}

	@Override
	@Transactional
	public void deleteHotelById(Long id) {
		log.info("Deleting the hotel with the Id: {}", id);

		Hotel hotel = hotelRepositories.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Hotel not found with the ID:" + id));

		hotelRepositories.deleteById(id);
		
		
		for (Room room : hotel.getRooms()) 
		{
			inventoryService.deleteFutureInventories(room);
			
		}
		

	}

	@Override
	@Transactional
	public void activateHotel(Long id) {
		Hotel hotel = hotelRepositories.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Hotel not found with the ID:" + id));

		hotel.setActive(true);

		//assuming only do it once
		
		for (Room room : hotel.getRooms()) 
		{
			inventoryService.initializeRoomForAYear(room);
			
		}
		
		
		
		
		
	}

}
