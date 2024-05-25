package com.example.siteservice.repository;

import com.example.siteservice.model.Site;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SiteRepository extends MongoRepository<Site, String> {
    // Trouver les sites par nom
    List<Site> findByName(String name);

    // Trouver les sites qui sont paralympiques
    List<Site> findByParalympic(boolean isParalympic);

    // Trouver les sites par coordonnées géographiques
    List<Site> findByGeoInfo_LonAndGeoInfo_Lat(double lon, double lat);
}
