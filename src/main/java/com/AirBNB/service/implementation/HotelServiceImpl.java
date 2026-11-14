package com.AirBNB.service.implementation;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.AirBNB.dto.HotelDto;
import com.AirBNB.entity.Hotel;
import com.AirBNB.exception.ResourceNotFoundException;
import com.AirBNB.repositories.HotelRepositories;
import com.AirBNB.service.HotelService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class HotelServiceImpl implements HotelService {

	private final HotelRepositories hotelRepositories;
	private final ModelMapper modelMapper;

	@Override
	public HotelDto createHotel(HotelDto hotelDto) {

		log.info("creating new hotel with name :{}", hotelDto.getName());

		Hotel hotel = modelMapper.map(hotelDto, Hotel.class);

		hotel.setActive(false);

		hotel = hotelRepositories.save(hotel);

		log.info("created new hotel with Id :{}", hotelDto.getId());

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
	public void deleteHotelById(Long id) {
		log.info("Deleting the hotel with the Id: {}", id);

		Boolean exists = hotelRepositories.existsById(id);

		if (!exists) {
			throw new ResourceNotFoundException("Hotel not found with the ID:" + id);
		}

		hotelRepositories.deleteById(id);

	}

	@Override
	public void activateHotel(Long id) {
		log.info("Activating hotel with the id {}", id);
		Hotel hotel = hotelRepositories.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Hotel not found with the ID:" + id));

		hotel.setActive(true);
		// Create Inventory for all the rooms for this hotel.

	}

}
