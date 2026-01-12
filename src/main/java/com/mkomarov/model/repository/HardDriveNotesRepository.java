package com.mkomarov.model.repository;

import org.springframework.util.ResourceUtils;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

public class HardDriveNotesRepository implements NotesRepository {

    private final String notePath;

    public HardDriveNotesRepository(String fileName) {
        this.notePath = "classpath:" + fileName;
    }

    @Override
    public String getTitle() {
        try {
            return ResourceUtils.getFile(notePath).getName();
        } catch (FileNotFoundException e) {
            throw new RuntimeException();
        }
    }

    @Override
    public String getBody() {
        try {
            File file = ResourceUtils.getFile(notePath);
            return Files.readString(file.toPath(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new RuntimeException();
        }
    }
}
