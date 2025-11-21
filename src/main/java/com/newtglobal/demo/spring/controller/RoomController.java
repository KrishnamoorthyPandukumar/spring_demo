package com.newtglobal.demo.spring.controller;

import com.newtglobal.demo.spring.common.constants.CommonConstants;
import com.newtglobal.demo.spring.common.deserializer.DateDeserializer;
import com.newtglobal.demo.spring.model.request.RoomBookingRequest;
import com.newtglobal.demo.spring.model.request.RoomMasterRequest;
import com.newtglobal.demo.spring.model.request.RoomPriceRequest;
import com.newtglobal.demo.spring.model.response.RoomBookingResponse;
import com.newtglobal.demo.spring.model.response.RoomMasterResponse;
import com.newtglobal.demo.spring.model.response.RoomPriceResponse;
import com.newtglobal.demo.spring.service.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static com.newtglobal.demo.spring.common.utils.DateUtils.parseDate;

@RestController
@RequestMapping("booking/api")
public class RoomController {

    @Autowired
    private RoomService roomService;

    @PostMapping("/add_room")
    public ResponseEntity<RoomMasterResponse> addRoom(RoomMasterRequest roomData){
        RoomMasterResponse roomMaster = roomService.addRooms(roomData, CommonConstants.ADD);
        return roomMaster.isStatus() ? ResponseEntity.ok(roomMaster) : ResponseEntity.badRequest().body(roomMaster);
    }

    @PostMapping("/add_room_price")
    public ResponseEntity<RoomPriceResponse> addRoomPrice(RoomPriceRequest roomPriceData){
        roomPriceData.setPriceRangeFrom(parseDate(roomPriceData.getPriceFrom(), DateDeserializer.dateFormat));
        roomPriceData.setPriceRangeTo(parseDate(roomPriceData.getPriceTo(), DateDeserializer.dateFormat));
        RoomPriceResponse roomPriceResponse= roomService.addRoomPrice(roomPriceData,CommonConstants.ADD);
        return roomPriceResponse.isStatus()? ResponseEntity.ok(roomPriceResponse): ResponseEntity.badRequest().body(roomPriceResponse);
    }

    @PostMapping("/book_room")
    public ResponseEntity<RoomBookingResponse> bookRoom(RoomBookingRequest roomBookingData){
        roomBookingData.setBookingFromDate(parseDate(roomBookingData.getBookingFrom(), DateDeserializer.dateFormat));
        roomBookingData.setBookingToDate(parseDate(roomBookingData.getBookingTo(), DateDeserializer.dateFormat));
        RoomBookingResponse roomBookingResponse = roomService.bookRoom(roomBookingData,CommonConstants.ADD);
        return roomBookingResponse.isStatus()? ResponseEntity.ok(roomBookingResponse): ResponseEntity.badRequest().body(roomBookingResponse);
    }



}
