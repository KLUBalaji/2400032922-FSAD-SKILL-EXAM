
package com.klef.fsad.exam;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/restaurant")
public class RestaurantController {

    @Autowired
    RestaurantService service;

    @PostMapping("/add")
    public Restaurant addRestaurant(@RequestBody Restaurant r) {
        return service.addRestaurant(r);
    }

    @GetMapping("/view")
    public List<Restaurant> viewRestaurants() {
        return service.getRestaurants();
    }
}
