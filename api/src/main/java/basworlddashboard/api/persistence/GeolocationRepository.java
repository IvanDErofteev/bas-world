package basworlddashboard.api.persistence;

import basworlddashboard.api.model.Geolocation;
import basworlddashboard.api.model.User;
import basworlddashboard.api.persistence.entity.GeolocationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GeolocationRepository extends JpaRepository<GeolocationEntity, Long> {
}
