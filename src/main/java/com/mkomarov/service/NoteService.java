package com.mkomarov.service;

import com.mkomarov.model.repository.NotesRepository;
import org.springframework.stereotype.Service;

@Service
public class NoteService {
    private final NotesRepository repository;

    public NoteService(NotesRepository repository) {
        this.repository = repository;
    }

    public void run() {
        System.out.println("NoteService is running...");
        String title = repository.getTitle();
        System.out.println("Note title: " + title);

        String body = repository.getBody();
        System.out.println("Note body: " + body);
    }
}
