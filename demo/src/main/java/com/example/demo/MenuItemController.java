package com.example.demo;

import com.example.demo.dtos.MenuItemDto;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
public class MenuItemController {

    @Autowired
    public MenuItemsService menuItemsService;

    @GetMapping("/get-all-items")
    public List<MenuItemDto> getAllItems(){
        return menuItemsService.getAllMenuItems();
    }

    @PostMapping("/add-new-item")
    public String addNewItem(@Valid @RequestBody MenuItems menuItems){
        menuItemsService.AddNewItem(menuItems);
        return "Item " + menuItems.getName() + " has been saved to the list";
    }
}
