    package com.example.siteservice.model;

    import lombok.AllArgsConstructor;
    import lombok.Data;
    import lombok.NoArgsConstructor;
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
        private GeoInfo geoInfo;
        private boolean isParalympic;
        private List<Trajet> trajets;
    }
