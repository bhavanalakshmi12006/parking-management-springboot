package com.parking.model;

import lombok.Data;

@Data
public class VehicleRequest {
    private String vehicleNumber;
    private String vehicleType; // "TWO_WHEELER" or "FOUR_WHEELER"
    private int hours;
}
