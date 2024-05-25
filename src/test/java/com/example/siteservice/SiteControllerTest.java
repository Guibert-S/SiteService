package com.example.siteservice;

import com.example.siteservice.controller.SiteController;
import com.example.siteservice.model.Site;
import com.example.siteservice.service.SiteService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.test.web.servlet.setup.MockMvcBuilders.*;


/*
public class SiteControllerTest {

    private MockMvc mockMvc;
    private SiteService siteService;

    @BeforeEach
    public void setup() {
        siteService = mock(SiteService.class);
        SiteController siteController = new SiteController(siteService);
        mockMvc = standaloneSetup(siteController).build();
    }

    @Test
    public void testGetAllSites() throws Exception {
        mockMvc.perform(get("/api/sites"))
                .andExpect(status().isOk());
    }

    @Test
    public void testCreateSite() throws Exception {
        Site site = new Site("1", "Olympic Park", "London", true);
        when(siteService.saveSite(any(Site.class))).thenReturn(site);

        mockMvc.perform(post("/api/sites")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Olympic Park\",\"location\":\"London\",\"isParalympic\":true}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Olympic Park"));
    }
}
*/