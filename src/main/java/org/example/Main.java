package org.example;

import model.publication.Publication;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

import static service.GsonService.readFile;
import static service.PublicationService.*;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    private static final String FileJson = "publications.json";
    private static final Logger logger = LoggerFactory.getLogger(Main.class);
    
    
    public static void main(String[] args) {
        List<Publication> allPublications = readFile(FileJson);
        
        sortByViewsByABC(allPublications);
        
        sortByTime(allPublications);
        
        getCategories(allPublications);
        
        getAuthors(allPublications);

        System.out.println("Работа всей программы успешно завершена!");
        logger.info("Работа всей программы успешно завершена!");
    }
}