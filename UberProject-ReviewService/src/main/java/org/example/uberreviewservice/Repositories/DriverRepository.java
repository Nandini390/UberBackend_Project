package org.example.uberreviewservice.Repositories;

import org.example.uberprojectentityservice.Models.Driver;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface DriverRepository extends JpaRepository<Driver, UUID> {
       List<Driver> findAllByIdIn(List<UUID> driverIds);

}
