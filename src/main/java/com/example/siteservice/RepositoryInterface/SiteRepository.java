package com.example.siteservice.RepositoryInterface;

import com.example.siteservice.model.Site;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import java.util.List;

public interface SiteRepository extends MongoRepository<Site, String> {
    List<Site> findByName(String name);
    List<Site> findByIsParalympicTrue();
    List<Site> findByIsParalympicFalse();

    @Query("{'location' : { $regex: ?0, $options: 'i' }}")
    List<Site> findByLocationRegex(String regex);
}
