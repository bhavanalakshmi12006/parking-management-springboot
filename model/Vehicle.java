package com.parking.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "vehicles")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String vehicleNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private VehicleType vehicleType;

    @Column(nullable = false)
    private int hours;

    @Column(nullable = false)
    private double fee;

    @Column(nullable = false)
    private LocalDateTime parkedAt;

    public enum VehicleType {
        TWO_WHEELER,
        FOUR_WHEELER
    }

    // Fee rates
    public static final double TWO_WHEELER_RATE = 20.0;
    public static final double FOUR_WHEELER_RATE = 40.0;
    public static final int MAX_HOURS = 24;

    public static double calculateFee(VehicleType type, int hours) {
        return (type == VehicleType.TWO_WHEELER)
                ? hours * TWO_WHEELER_RATE
                : hours * FOUR_WHEELER_RATE;
    }
}
