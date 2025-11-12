package com.main.photosapp.service;
import com.main.photosapp.model.Photo;
import com.main.photosapp.repository.PhotosRepository;
import org.springframework.stereotype.Service;

@Service
public class PhotoService {
    private final PhotosRepository photosRepository;

    public PhotoService(PhotosRepository photosRepository) {
        this.photosRepository = photosRepository;
    }

    public Iterable<Photo> get() {
        return photosRepository.findAll();
    }

    public Photo get(Long id) { // Zmiana na Long
        return photosRepository.findById(id).orElse(null);
    }

    public void remove(Long id) { // Zmiana na Long
        photosRepository.deleteById(id);
    }

    public Photo save(String fileName, String contentType, byte[] data) {
        Photo photo = new Photo();
        photo.setContentType(contentType);
        photo.setFileName(fileName);
        photo.setData(data);
        photosRepository.save(photo);
        return photo;
    }
}
