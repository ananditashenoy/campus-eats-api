package com.campuseats.api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class RestaurantController {

    @GetMapping("/restaurants")
    public List<Restaurant> getRestaurants() {
        return List.of(
                new Restaurant("Maize", "restaurant", "Tacos al pastor", 9, 13, 10, "Mexican"),
                new Restaurant("Panda Express", "restaurant", "Orange chicken plate", 9, 12, 6, "Chinese")
        );
    }
}
