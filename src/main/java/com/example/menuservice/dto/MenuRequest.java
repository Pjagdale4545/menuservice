package com.example.menuservice.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MenuRequest {
    private Long hotelId;
    private String name;
    private String category;
    private double price;
    private boolean available;
}
