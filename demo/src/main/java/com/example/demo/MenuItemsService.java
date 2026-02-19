package com.example.demo;

import java.util.List;
import java.util.stream.Collectors;
import com.example.demo.dtos.MenuItemDto;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MenuItemsService {

  @Autowired
  public MenuItemRepository menuItemRepository;

  @Autowired
  public ModelMapper modelMapper;

  public List<MenuItemDto> getAllMenuItems(){
    return menuItemRepository.findAll().stream().map(item -> modelMapper.map(item, MenuItemDto.class))
            .collect(Collectors.toList());
  }

  public void AddNewItem(MenuItems menuItems){
    menuItemRepository.save(menuItems);
  }
}
