package com.example.siteservice.service;

import com.example.siteservice.model.Site;
import com.example.siteservice.repository.SiteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SiteService {
    private final SiteRepository siteRepository;

    @Autowired
    public SiteService(SiteRepository siteRepository) {
        this.siteRepository = siteRepository;
    }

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

    public List<Site> findSiteByName(String name) {return siteRepository.findByName(name);
    }

    public List<Site> findByParalympic(boolean isParalympic) {
        return siteRepository.findByIsParalympic(isParalympic); // Assuming repository method uses "isParalympic"
    }
}

