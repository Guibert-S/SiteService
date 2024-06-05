package com.example.siteservice.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "sites")
public class Site {
    @Id
    private String id;
    private String name;

    @JsonProperty("geo_info")
    private GeoInfo geoInfo;

    @JsonProperty("is_paralympic")
    private boolean isParalympic;

    private List<Trajet> trajets;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class GeoInfo {
        private double lon;
        private double lat;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Trajet {
        @JsonProperty("to_site")
        private String toSite;

        @JsonProperty("distance_km")
        private double distanceKm;

        @JsonProperty("drive_time")
        private double driveTime;

        @JsonProperty("transit_time")
        private double transitTime;
    }
}

