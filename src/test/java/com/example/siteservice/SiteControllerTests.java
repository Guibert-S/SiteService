package com.example.siteservice;

import com.example.siteservice.controller.SiteController;
import com.example.siteservice.model.Site;
import com.example.siteservice.service.SiteService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class SiteControllerTest {

    @Mock
    private SiteService siteService;

    @InjectMocks
    private SiteController siteController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAllSites() {
        Site site1 = new Site("1", "Site1", null, true, null);
        Site site2 = new Site("2", "Site2", null, false, null);
        when(siteService.findAllSites()).thenReturn(Arrays.asList(site1, site2));

        List<Site> sites = siteController.getAllSites();
        assertNotNull(sites);
        assertEquals(2, sites.size());
        verify(siteService).findAllSites();
    }

    @Test
    void testGetSiteById() {
        Site site = new Site("1", "Site1", null, true, null);
        when(siteService.findSiteById("1")).thenReturn(Optional.of(site));

        ResponseEntity<Site> response = siteController.getSiteById("1");
        assertTrue(response.getStatusCode().is2xxSuccessful());
        assertNotNull(response.getBody());
        assertEquals("Site1", response.getBody().getName());
        verify(siteService).findSiteById("1");
    }

    @Test
    void testCreateSite() {
        Site site = new Site("1", "New Site", null, true, null);
        when(siteService.saveSite(site)).thenReturn(site);

        Site createdSite = siteController.createSite(site);
        assertNotNull(createdSite);
        assertEquals("New Site", createdSite.getName());
        verify(siteService).saveSite(site);
    }

    @Test
    void testUpdateSite() {
        Site existingSite = new Site("1", "Existing Site", null, true, null);
        Site updatedDetails = new Site("1", "Updated Site", null, true, null);
        when(siteService.findSiteById("1")).thenReturn(Optional.of(existingSite));
        when(siteService.saveSite(existingSite)).thenReturn(updatedDetails);

        ResponseEntity<Site> response = siteController.updateSite("1", updatedDetails);
        assertTrue(response.getStatusCode().is2xxSuccessful());
        assertNotNull(response.getBody());
        assertEquals("Updated Site", response.getBody().getName());
        verify(siteService).saveSite(existingSite);
    }

    @Test
    void testDeleteSite() {
        when(siteService.findSiteById("1")).thenReturn(Optional.of(new Site()));
        doNothing().when(siteService).deleteSite("1");

        ResponseEntity<?> response = siteController.deleteSite("1");
        assertTrue(response.getStatusCode().is2xxSuccessful());
        verify(siteService).deleteSite("1");
    }

    @Test
    public void testGetSiteByName_Found() throws Exception {
        // Mock site data
        String siteName = "Longchamps";
        List<Site> mockSites = Collections.singletonList(new Site("1", "Longchamps", null, true, null));

        // Mock SiteService behavior
        Mockito.when(siteService.findSiteByName(siteName)).thenReturn(mockSites);

        // Perform the test request
        ResponseEntity<List<Site>> response = siteController.getSiteByName(siteName);

        // Assert response status and body
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(mockSites, response.getBody());
    }


}
