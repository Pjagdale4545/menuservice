package com.example.menuservice.service;

import com.example.menuservice.dto.*;
import com.example.menuservice.model.MenuItem;
import com.example.menuservice.repository.MenuRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.awt.*;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MenuService {

    private final MenuRepository menuRepository;

    public MenuResponse addMenuItem(MenuRequest request) {
        MenuItem item = MenuItem.builder()
                .hotelId(request.getHotelId())
                .name(request.getName())
                .category(request.getCategory())
                .price(request.getPrice())
                .available(request.isAvailable())
                .build();

        return convert(menuRepository.save(item));
    }

    public List<MenuResponse> getMenuByHotel(Long hotelId) {
        return menuRepository.findByHotelId(hotelId)
                .stream()
                .map(this::convert)
                .collect(Collectors.toList());
    }

    // 🟢 UPDATE menu item
    public MenuResponse updateMenuItem(Long id, MenuRequest request) {
        MenuItem existing = menuRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Menu item not found"));

        existing.setName(request.getName());
        existing.setCategory(request.getCategory());
        existing.setPrice(request.getPrice());
        existing.setAvailable(request.isAvailable());

        return convert(menuRepository.save(existing));
    }

    // 🟢 DELETE menu item
    public String deleteMenuItem(Long id) {
        if (!menuRepository.existsById(id)) {
            throw new RuntimeException("Menu item not found");
        }
        menuRepository.deleteById(id);
        return "Menu item deleted successfully!";
    }

    // 🟢 Get single menu item by ID (required by OrderService)
    public MenuResponse getMenuItemById(Long id) {
        Optional<MenuItem> menuOpt = menuRepository.findById(id);
        return menuOpt.map(this::convert).orElse(null);
    }



    private MenuResponse convert(MenuItem item) {
        return MenuResponse.builder()
                .id(item.getId())
                .name(item.getName())
                .category(item.getCategory())
                .price(item.getPrice())
                .available(item.isAvailable())
                .build();
    }
}
