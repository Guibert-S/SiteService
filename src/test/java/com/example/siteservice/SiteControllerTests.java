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

import java.util.*;

import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;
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

    @Test
    void testFindByParalympic() {
        // Préparation des données de test
        Site paralympicSite = new Site("3", "Paralympic Site", null, true, null);
        Site nonParalympicSite = new Site("4", "Non Paralympic Site", null, false, null);
        List<Site> paralympicSites = Arrays.asList(paralympicSite);
        List<Site> nonParalympicSites = Arrays.asList(nonParalympicSite);

        // Simulation du comportement de SiteService
        when(siteService.findByParalympic(true)).thenReturn(paralympicSites);
        when(siteService.findByParalympic(false)).thenReturn(nonParalympicSites);

        // Test pour récupérer les sites paralympiques
        ResponseEntity<List<Site>> paralympicResponse = siteController.findByParalympic(true);
        assertNotNull(paralympicResponse.getBody());
        assertEquals(HttpStatus.OK, paralympicResponse.getStatusCode());
        assertEquals(1, paralympicResponse.getBody().size());
        assertEquals("Paralympic Site", paralympicResponse.getBody().get(0).getName());
        assertTrue(paralympicResponse.getBody().get(0).isParalympic());

        // Test pour récupérer les sites non paralympiques
        ResponseEntity<List<Site>> nonParalympicResponse = siteController.findByParalympic(false);
        assertNotNull(nonParalympicResponse.getBody());
        assertEquals(HttpStatus.OK, nonParalympicResponse.getStatusCode());
        assertEquals(1, nonParalympicResponse.getBody().size());
        assertEquals("Non Paralympic Site", nonParalympicResponse.getBody().get(0).getName());
        assertFalse(nonParalympicResponse.getBody().get(0).isParalympic());

        // Vérification des appels à siteService
        verify(siteService).findByParalympic(true);
        verify(siteService).findByParalympic(false);
    }



}
