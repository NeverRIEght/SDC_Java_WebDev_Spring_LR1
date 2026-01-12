package com.mkomarov;

import com.mkomarov.config.AppConfig;
import com.mkomarov.service.NoteService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    static void main() {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        NoteService noteService = context.getBean(NoteService.class);
        noteService.run();

        System.out.println("Requesting first ID...");
        UniqueIdGenerator first = context.getBean(UniqueIdGenerator.class);
        System.out.println("First id: " + first.getId());

        System.out.println("Requesting second ID...");
        UniqueIdGenerator second = context.getBean(UniqueIdGenerator.class);
        System.out.println("Second id: " + second.getId());

        context.close();
    }
}
