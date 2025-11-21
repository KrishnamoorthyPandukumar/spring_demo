package com.newtglobal.demo.spring.model.request;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.newtglobal.demo.spring.entity.RoomBookingDtlEntity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RoomBookingRequest {
    private Long roomId;
    private String bookingFrom;
    private String bookingTo;
    private Integer adultCount;
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private List<Integer> childsAge;

    @JsonIgnore
    private Integer processAdultCount;
    @JsonIgnore
    private Integer processChildCount;
    @JsonIgnore
    private Integer maxChildCount;
    @JsonIgnore
    private Integer maxAdultCount;
    @JsonIgnore
    private Integer maxChildAgeLimit;
    @JsonIgnore
    private Integer minAdultCount;
    @JsonIgnore
    private Double totalRoomCost;
    @JsonIgnore
    private Date bookingFromDate;
    @JsonIgnore
    private Date bookingToDate;
    @JsonIgnore
    private List<RoomBookingDtlEntity> roomBookingDtlEntities;

}
