package com.example.siteservice;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;


import com.example.siteservice.model.Site;
import com.example.siteservice.repository.SiteRepository;
import com.example.siteservice.service.SiteService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;
/*
public class SiteServiceTest {

    @Mock
    private SiteRepository siteRepository;

    @InjectMocks
    private SiteService siteService;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testFindSiteById() {
        Optional<Site> site = Optional.of(new Site("1", "Olympic Park", "London", true));
        when(siteRepository.findById("1")).thenReturn(site);

        assertEquals("Olympic Park", siteService.findSiteById("1").get().getName());
    }

    @Test
    void testSaveSite() {
        Site site = new Site("1", "Olympic Park", "London", true);
        when(siteRepository.save(any(Site.class))).thenReturn(site);

        Site savedSite = siteService.saveSite(new Site());
        assertNotNull(savedSite);
        assertEquals("Olympic Park", savedSite.getName());
    }
}


 */