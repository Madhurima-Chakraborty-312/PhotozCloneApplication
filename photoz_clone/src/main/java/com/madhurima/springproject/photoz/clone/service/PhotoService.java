package com.madhurima.springproject.photoz.clone.service;

import com.madhurima.springproject.photoz.clone.model.Photo;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Component
public class PhotoService {

    private Map<UUID, Photo> db = new HashMap<>();

    public Collection<Photo> get() {
        return  db.values();
    }

    public Photo get(UUID id) {
        return db.get(id);
    }

    public Collection<Photo> remove(UUID id) {
        db.remove(id);
        return db.values();
    }

    public void save(MultipartFile file) throws IOException {
        UUID key = UUID.randomUUID();
        Photo photo = new Photo();
        photo.setFileName(file.getOriginalFilename());
        photo.setId(key);
        photo.setData(file.getBytes());
        db.put(key, photo);
    }
}
