package xml;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import model.author.ListAuthor;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class XmlAuthor {
    private static final Logger logger = LoggerFactory.getLogger(XmlAuthor.class);
    
    public static void saveToXml(ListAuthor listAuthor, String filePath){
        try{
            JAXBContext context = JAXBContext.newInstance(ListAuthor.class);

            //Создаем "маршаллер" (преобразователь объект -> XML)
            Marshaller marshaller = context.createMarshaller();

            //Настраиваем красивый вывод (с отступами и переносами строк)
            marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);

            //Записываем в файл
            Path outputPath = Paths.get("output", filePath);
            Files.createDirectories(outputPath.getParent());
            marshaller.marshal(listAuthor, outputPath.toFile());

            logger.info("XML с авторами успешно сохранен в " + filePath);
        } catch (JAXBException | IOException e){
            logger.error("Ошибка сохранения XML с авторами:", e);
        }
    }
    
}
