package com.example.menuservice.controller;

import com.example.menuservice.dto.*;
import com.example.menuservice.service.MenuService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/menu")
@RequiredArgsConstructor
public class MenuController {

    private final MenuService menuService;

    @PostMapping("/add")
    public ResponseEntity<MenuResponse> addMenu(@RequestBody MenuRequest request) {
        return ResponseEntity.ok(menuService.addMenuItem(request));
    }

    @GetMapping("/hotel/{hotelId}")
    public ResponseEntity<List<MenuResponse>> getMenuByHotel(@PathVariable Long hotelId) {
        return ResponseEntity.ok(menuService.getMenuByHotel(hotelId));
    }
    // 🟢 UPDATE endpoint
    @PutMapping("/update/{id}")
    public ResponseEntity<MenuResponse> updateMenu(@PathVariable Long id, @RequestBody MenuRequest request) {
        return ResponseEntity.ok(menuService.updateMenuItem(id, request));
    }

    // 🟢 DELETE endpoint
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteMenu(@PathVariable Long id) {
        return ResponseEntity.ok(menuService.deleteMenuItem(id));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getMenuItemById(@PathVariable Long id) {
        MenuResponse menuItem = menuService.getMenuItemById(id);
        if (menuItem != null) {
            return ResponseEntity.ok(menuItem);
        } else {
            return ResponseEntity.status(404).body(
                    java.util.Map.of("message", "Menu item not found")
            );
        }
    }


}
