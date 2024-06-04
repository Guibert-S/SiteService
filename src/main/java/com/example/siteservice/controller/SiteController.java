package com.example.siteservice.controller;

import com.example.siteservice.model.Site;
import com.example.siteservice.service.SiteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/sites")
public class SiteController {
    private final SiteService siteService;

    public SiteController(SiteService siteService) {
        this.siteService = siteService;
    }

    @GetMapping
    public List<Site> getAllSites() {
        return siteService.findAllSites();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Site> getSiteById(@PathVariable String id) {
        return siteService.findSiteById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Site createSite(@RequestBody Site site) {
        return siteService.saveSite(site);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Site> updateSite(@PathVariable String id, @RequestBody Site siteDetails) {
        return siteService.findSiteById(id)
                .map(existingSite -> {
                    existingSite.setName(siteDetails.getName());
                    existingSite.setGeoInfo(siteDetails.getGeoInfo());
                    existingSite.setParalympic(siteDetails.isParalympic());
                    existingSite.setTrajets(siteDetails.getTrajets());
                    Site updatedSite = siteService.saveSite(existingSite);
                    return ResponseEntity.ok(updatedSite);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteSite(@PathVariable String id) {
        if (siteService.findSiteById(id).isPresent()) {
            siteService.deleteSite(id);
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/byName/{name}")
    public ResponseEntity<List<Site>> getSiteByName(@PathVariable("name") String name) {
        List<Site> events = siteService.findSiteByName(name);
        return new ResponseEntity<>(events, HttpStatus.OK);
    }

    @GetMapping("/byParalympic/{isParalympic}")
    public ResponseEntity<List<Site>> findByParalympic(@PathVariable("isParalympic") boolean isParalympic) {
        List<Site> sites = siteService.findByParalympic(isParalympic);
        return new ResponseEntity<>(sites, HttpStatus.OK);
    }


}


