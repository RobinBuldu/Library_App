package com.library;

import com.library.Config;
import com.library.Library;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@SpringBootApplication
public class LibraryApplication {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(Config.class);

        Library library = context.getBean(Library.class);
        System.out.println(library);

        context.close();
    }
}