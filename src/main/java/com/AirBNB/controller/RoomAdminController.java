package com.AirBNB.controller;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.AirBNB.dto.RoomDto;
import com.AirBNB.service.RoomService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("admin/hotels/{hotelId}/rooms")
@RequiredArgsConstructor
public class RoomAdminController {

	private final RoomService roomService;

	@PostMapping
	public ResponseEntity<RoomDto> createNewRoom(@PathVariable Long hotelId, @RequestBody RoomDto roomDto) {

		RoomDto room = roomService.createNewRoom(hotelId, roomDto);

		return new ResponseEntity<>(room, HttpStatus.CREATED);

	}

	@GetMapping
	public ResponseEntity<List<RoomDto>> getAllRoomsInHotel(@PathVariable Long hotelId) {

		return ResponseEntity.ok(roomService.getAllRoomsInHotel(hotelId));

	}

	@GetMapping("{roomId}")
	public ResponseEntity<RoomDto> getRoomsById(@PathVariable Long hotelId,@PathVariable Long roomId) {

		return ResponseEntity.ok(roomService.getRoomById(roomId));

	}

	@DeleteMapping("{roomId}")
	public ResponseEntity<Void> deletRoomsById(@PathVariable Long hotelId,@PathVariable Long roomId) {

		roomService.deleteRoomById(roomId);
		
		return ResponseEntity.noContent().build();

	}
	
	
}
