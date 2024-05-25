package com.example.siteservice.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Trajet {
    private String toSite;
    private double distanceKm;
    private double driveTime;
    private double transitTime;
}
