package com.example.siteservice;

import com.example.siteservice.model.Site;
import com.example.siteservice.RepositoryInterface.SiteRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.data.mongo.DataMongoTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataMongoTest
public class SiteRepositoryTests {

    @Autowired
    private SiteRepository siteRepository;

    @BeforeEach
    public void setup() {
        siteRepository.deleteAll();
        siteRepository.save(new Site("1", "Olympic Stadium", "London", true));
        siteRepository.save(new Site("2", "Aquatic Center", "Beijing", false));
    }

    @Test
    public void testFindByName() {
        List<Site> results = siteRepository.findByName("Olympic Stadium");
        assertThat(results).hasSize(1);
        assertThat(results.get(0).getName()).isEqualTo("Olympic Stadium");
    }

    @Test
    public void testFindByIsParalympicTrue() {
        List<Site> results = siteRepository.findByIsParalympicTrue();
        assertThat(results).isNotEmpty();
        assertThat(results.get(0).isParalympic()).isTrue();
    }

    @Test
    public void testFindByIsParalympicFalse() {
        List<Site> results = siteRepository.findByIsParalympicFalse();
        assertThat(results).isNotEmpty();
        assertThat(results.get(0).isParalympic()).isFalse();
    }

    @Test
    public void testFindByLocationRegex() {
        List<Site> results = siteRepository.findByLocationRegex("^Beijing");
        assertThat(results).isNotEmpty();
        assertThat(results.get(0).getLocation()).isEqualTo("Beijing");
    }
}