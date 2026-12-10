package service;

import model.author.Article;
import model.author.Author;
import model.author.ListAuthor;
import model.category.ListCategory;
import model.publication.ListPublication;
import model.publication.Publication;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import xml.XmlWriter;

import java.util.*;
import java.util.stream.Collectors;



public class PublicationService {
    private static final Logger logger = LoggerFactory.getLogger(PublicationService.class);
    private static final String fileAuthors = "authors.xml";
    private static final String fileAbs = "pubsAbs.xml";
    private static final String fileTime = "pubsTime.xml";
    private static final String fileCategories = "categories.xml";


    //метод сортировки публикаций по просмотрам и по алфавиту
    public static void sortByViewsByABC(List<Publication> array){
        ListPublication result = new ListPublication();
        try {
            List<Publication> data = array.stream()
                    .filter(p -> p.getViews() > 100)
                    .sorted(Comparator.comparing(Publication::getTitle))
                    .toList();
            result.setPublications(data);
            logger.info("Сортировка по просмотрам и по алфавиту успешно завершена, найдено публикаций: " + result.getPublications().size());
        } catch (Exception e) {
            logger.error("Ошибка при сортировке по просмотрам и алфавиту: ", e);
            throw new RuntimeException(e);
        }
        
        XmlWriter<ListPublication> writer = new XmlWriter<ListPublication>();
        writer.saveToXml(result, fileAbs);
    }

    //метод для поиска статей, время чтения которых больше среднего
    public static void sortByTime(List<Publication> array){
        double middle_sum = array.stream()
                .mapToInt(Publication::getTime)
                .average()
                .orElse(0.0);
                    
        int res = Double.compare(middle_sum, 0.0);
        
        if (res <= 0){
            logger.error("Ошибка при поиске среднего значения суммы просмотров.");
            return;
        }
        ListPublication result = new ListPublication();
        
        try {
            List<Publication> data = array.stream()
                    .filter(p -> p.getTime() < middle_sum)
                    .toList();
            
            result.setPublications(data);
            logger.info("Сортировка по времени просмотра успешно завершена, найдено публикаций: " + result.getPublications().size());
        } catch (Exception e) {
            logger.error("Ошибка при сортировке по времени просмотра: ", e);
            throw new RuntimeException(e);
        }

        XmlWriter<ListPublication> writer = new XmlWriter<ListPublication>();
        writer.saveToXml(result, fileTime);
    }

    //метод поиска всех уникальных категорий
    public static void getCategories(List<Publication> array){
        ListCategory result = new ListCategory();
        try {
            List<String> data = array.stream()
                    .flatMap(p -> p.getCategories().stream())
                    .collect(Collectors.toCollection(TreeSet::new))
                    .stream()
                    .toList();
            
            result.setCategories(data);
            logger.info("Поиск категорий успешно завершен, найдено категорий: " + result.getCategories().size());
        } catch (Exception e) {
            logger.error("Ошибка поиска категорий: ", e);
            throw new RuntimeException(e);
        }

        XmlWriter<ListCategory> writer = new XmlWriter<ListCategory>();
        writer.saveToXml(result, fileCategories);
    }

    //метод поиска всех уникальных категорий
    public static void getAuthors(List<Publication> array){
        ListAuthor result = new ListAuthor();
        try {
            //создаю множество авторов, чтобы я работал только с уникальными значениями
            Set<String> authors = array.stream()
                    .map(Publication::getAuthor)
                    .collect(Collectors.toCollection(HashSet::new));
            
            //обхожу поэлементно множество авторов
            List<Author> data = new ArrayList<>();
            for (String author: authors ){
                Author obj = new Author();
                obj.setAuthorName(author);
                //запускаю поток, создаю отдельный List статей
                List<Article> articles = array.stream()
                        .filter(p -> p.getAuthor().equals(author))
                        .map(p->{
                            Article article = new Article();
                            article.setTitle(p.getTitle());
                            article.setPreview(p.getPreviewText());
                            return article;
                        })
                        .toList();
                //добавляю статьи автору
                obj.setArticles(articles);
                data.add(obj);
            }
            
            result.setAuthors(data);
            
            logger.info("Сортировка по авторам успешно завершена, найдено авторов: " + result.getAuthors().size());
        } catch (Exception e) {
            logger.error("Ошибка поиска авторов: ", e);
            throw new RuntimeException(e);
        }

        XmlWriter<ListAuthor> writer = new XmlWriter<ListAuthor>();
        writer.saveToXml(result, fileAuthors);
    }
}
