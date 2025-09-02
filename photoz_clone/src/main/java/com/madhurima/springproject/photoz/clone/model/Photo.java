package com.madhurima.springproject.photoz.clone.model;

import java.util.UUID;

public class Photo {
    private UUID id;

    private String fileName;

    private byte[] data;

    public Photo() {}

    public Photo(UUID id, String fileName, byte[] data) {
        this.id = id;
        this.fileName = fileName;
        this.data = data;
    }

    public byte[] getData() {
        return data;
    }

    public void setData(byte[] data) {
        this.data = data;
    }

    public String getFileName() {
        return fileName;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }
}
