package com.example.menuservice.repository;

import com.example.menuservice.model.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MenuRepository extends JpaRepository<MenuItem, Long> {
    List<MenuItem> findByHotelId(Long hotelId);
}
