package xml;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import model.publication.ListPublication;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class XmlPublication {
    private static final Logger logger = LoggerFactory.getLogger(XmlPublication.class);

    public static void saveToXml(ListPublication publications, String filePath){
        try{
            JAXBContext context = JAXBContext.newInstance(ListPublication.class);

            //Создаем "маршаллер" (преобразователь объект -> XML)
            Marshaller marshaller = context.createMarshaller();

            //Настраиваем красивый вывод (с отступами и переносами строк)
            marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);

            //Записываем в файл
            Path outputPath = Paths.get("output", filePath);
            Files.createDirectories(outputPath.getParent());
            marshaller.marshal(publications, outputPath.toFile());

            logger.info("XML со статьями успешно сохранен в " + filePath);
        } catch (JAXBException | IOException e){
            logger.error("Ошибка сохранения XML со статьями:", e);
        } 
    }
}
