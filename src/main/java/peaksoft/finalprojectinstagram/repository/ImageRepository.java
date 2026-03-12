package peaksoft.finalprojectinstagram.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import peaksoft.finalprojectinstagram.entity.Image;

public interface ImageRepository extends JpaRepository<Image, Long> {
}