package com.example.demo.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class SearchServiceIntegrationTest {

    @Autowired
    private ISearchService searchService;

    @Test
    @DisplayName("Test pathfinding for indirect connections (Changeover)")
    void testChangeoverAlgorithm() {

        String result = searchService.findConnectingTrains("Ploiesti", "Cluj-Napoca");

        assertNotNull(result);
        assertTrue(result.contains("Brasov"), "The algorithm should identify Brasov as the transfer station");
        assertTrue(result.contains("R-NORTH"), "Should mention the first route");
        assertTrue(result.contains("R-TRANSYLVANIA"), "Should mention the second route");
    }
}