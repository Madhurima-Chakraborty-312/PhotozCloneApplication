package com.madhurima.springproject.photoz.clone.web;

import com.madhurima.springproject.photoz.clone.model.Photo;
import com.madhurima.springproject.photoz.clone.service.PhotoService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;


import java.io.IOException;
import java.util.Collection;
import java.util.UUID;

@RestController
public class PhotozController {

    private PhotoService photoService;

    public PhotozController(PhotoService photoService) {
        this.photoService = photoService;
    }

    @GetMapping("/")
    private String getMessage() {
        return "Hello World";
    }

    @GetMapping("/photoz")
    private Collection<Photo> getAllPhotoz() {
        return photoService.get();
    }

    @GetMapping("/photoz/get/{id}")
    private Photo getPhoto(@PathVariable UUID id) {
        return photoService.get(id);
    }

    @DeleteMapping("/photoz/remove/{id}")
    private Collection<Photo> removePhoto(@PathVariable UUID id) {
        return photoService.remove(id);
    }

    @PostMapping("/photoz/save")
    private void addPhoto(@RequestParam("file") MultipartFile file) throws IOException {
        if(file != null)
            photoService.save(file);
    }

    @GetMapping("/photoz/view/{id}")
    private ResponseEntity<byte[]> viewPhoto(@PathVariable UUID id){
        Photo photo = photoService.get(id);
        if(photo == null)
            return ResponseEntity.notFound().build();
        MediaType mediaType = photo.getFileName().toLowerCase().endsWith(".png") ?
                MediaType.IMAGE_PNG:MediaType.IMAGE_JPEG;

        return ResponseEntity.ok()
                .contentType(mediaType)
                .body(photo.getData());

    }

}
