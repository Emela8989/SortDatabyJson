package service;

import com.google.gson.*;
import com.google.gson.reflect.TypeToken;
import model.publication.Publication;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class GsonService {
    private static final DateTimeFormatter US_FORMAT =
            DateTimeFormatter.ofPattern("MM/dd/yyyy HH:mm:ss");
    private static final Logger logger = LoggerFactory.getLogger(GsonService.class);

    //метод для настройки даты
    private static Gson createGson(){
        return new GsonBuilder()
                //учим Gson читать строку и делать из нее формат даты
                .registerTypeAdapter(LocalDateTime.class,
                        (JsonDeserializer<LocalDateTime>) (json, type, ctx) -> {
                            if (json.isJsonNull() || json.getAsString().isEmpty()) {
                                return null;
                            }
                            return LocalDateTime.parse(json.getAsString(), US_FORMAT);
                        }).create();

    }

    //метод для чтения файла Json
    public static List<Publication> readFile(String filePath) {

        Gson gson = createGson();
        List<Publication> result = new ArrayList<>();

        try (FileReader reader = new FileReader(filePath)) {
            result = gson.fromJson(reader, new TypeToken<ArrayList<Publication>>(){}.getType());
            logger.info("Успешно прочитан файл JSON.");
            return result;
        } catch (IOException e) {
            logger.error("Ошибка при чтении JSON файла.", e);
        }
        
        return result;
    }
}
