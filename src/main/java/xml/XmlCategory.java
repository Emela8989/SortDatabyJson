package xml;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import model.category.ListCategory;
import model.publication.ListPublication;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class XmlCategory {
    private static final Logger logger = LoggerFactory.getLogger(XmlCategory.class);

    public static void saveToXml(ListCategory categories, String filePath){
        try{
            JAXBContext context = JAXBContext.newInstance(ListCategory.class);

            //Создаем "маршаллер" (преобразователь объект -> XML)
            Marshaller marshaller = context.createMarshaller();

            //Настраиваем красивый вывод (с отступами и переносами строк)
            marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);

            //Записываем в файл
            Path outputPath = Paths.get("output", filePath);
            Files.createDirectories(outputPath.getParent());
            marshaller.marshal(categories, outputPath.toFile());

            logger.info("XML с рубриками успешно сохранен в " + filePath);
        } catch (JAXBException | IOException e){
            logger.error("Ошибка сохранения XML с рубриками:", e);
        }
    }
}
