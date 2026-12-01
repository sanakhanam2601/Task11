package com.example.demo.OrderingController;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestBody;

@RequestMapping("/foods")
@RestController
public class FoodController {

    
    @GetMapping
    public String getAllFoods() {
        return "Displaying all food items";
    }

    
    @GetMapping("/{id}")
    public String getFoodById(@PathVariable int id) {
        return "Displaying food with ID: " + id;
    }

    
    @GetMapping("/category")
    public String getFoodByCategory(@RequestParam String category) {
        return "Searching food in category: " + category;
    }

    
    @PostMapping
    public String addFood(@RequestBody String food) {
        return "Food item added successfully: " + food;
    }

    
    @PutMapping("/{id}")
    public String updateFood(@PathVariable int id,
                            @RequestBody String food) {
        return "Food item with ID " + id +
               " updated successfully: " + food;
    }

    
    @DeleteMapping("/{id}")
    public String deleteFood(@PathVariable int id) {
        return "Food item with ID " + id +
               " deleted successfully";
    }
}