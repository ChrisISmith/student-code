package com.techelevator.locations.services;

import com.techelevator.locations.model.Location;
import org.springframework.web.client.RestClient;

public class LocationService {

    private final RestClient restClient = RestClient.create(API_BASE_URL);
    private static final String API_BASE_URL = "http://localhost:3000/locations";

    public Location[] getAll() {
        //Step Five: List all locations
        return restClient.get()
                .retrieve()
                .body(Location[].class);
    }

    public Location getOne(int id) {
        //Step Six: Get location details
        return restClient.get()
                .uri("/" + id)
                .retrieve()
                .body(Location.class);
    }

}
