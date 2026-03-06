package com.example.DemoWorkshop.Controllers;

import com.example.DemoWorkshop.model.Restaurant;
import com.example.DemoWorkshop.service.RetuarantService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class RestaurantViewController {

    private final RetuarantService retuarantService;

    public RestaurantViewController(RetuarantService retuarantService) {
        this.retuarantService = retuarantService;
    }

    @GetMapping("/restaurants")
    public String viewAll(Model model) {
        model.addAttribute("restaurants", retuarantService.getAllRestuarant());
        return "index";
    }

    @GetMapping("/restaurants/new")
    public String showAddForm(Model model) {
        model.addAttribute("restaurant", new Restaurant());
        return "add-restaurant";
    }

    @PostMapping("/restaurants")
    public String add(@ModelAttribute Restaurant restaurant) {
        retuarantService.addRestaurant(restaurant);
        return "redirect:/restaurants";
    }

    @GetMapping("/restaurants/edit/{id}")
    public String showEditForm(@PathVariable long id, Model model) {
        model.addAttribute("restaurant", retuarantService.getRestaurantById(id));
        return "edit-restaurant";
    }

    @PostMapping("/restaurants/update/{id}")
    public String update(@PathVariable long id, @ModelAttribute Restaurant restaurant) {
        restaurant.setId(id);
        retuarantService.updateRestaurant(restaurant);
        return "redirect:/restaurants";
    }

    @GetMapping("/restaurants/delete/{id}")
    public String delete(@PathVariable long id) {
        retuarantService.deleteRestuarantById(id);
        return "redirect:/restaurants";
    }
}