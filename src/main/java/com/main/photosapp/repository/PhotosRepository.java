package com.main.photosapp.repository;

import com.main.photosapp.model.Photo;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PhotosRepository extends CrudRepository<Photo, Long> {
}
