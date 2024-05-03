package com.example.siteservice.ServiceClass;

import com.example.siteservice.model.Site;
import com.example.siteservice.RepositoryInterface.SiteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SiteService {
    @Autowired
    private SiteRepository siteRepository;

    public List<Site> findAllSites() {
        return siteRepository.findAll();
    }

    public Optional<Site> findSiteById(String id) {
        return siteRepository.findById(id);
    }

    public Site saveSite(Site site) {
        return siteRepository.save(site);
    }

    public void deleteSite(String id) {
        siteRepository.deleteById(id);
    }
}
