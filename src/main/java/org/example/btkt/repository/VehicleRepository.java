package org.example.btkt.repository;

import org.example.btkt.model.Vehicle;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
    @Query("""
            SELECT v FROM Vehicle v
            WHERE (:keyword is null or lower (v.licensePlate) like lower(concat('%', :keyword, '%')) or
                lower(v.driverName) like
                lower(concat('%', :keyword, '%')) and (:categoryId is null or v.category.id = :categoryId))
   """)
    Page<Vehicle> search(String keyword, Long categoryId, org.springframework.data.domain.Pageable pageable);
}
