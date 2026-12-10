package xml;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class XmlWriter <T>{
    
    private static final Logger logger = LoggerFactory.getLogger(XmlWriter.class);
    
    public void saveToXml(T data, String filePath){
        try{
            JAXBContext context = JAXBContext.newInstance(data.getClass());

            //Создаем "маршаллер" (преобразователь объект -> XML)
            Marshaller marshaller = context.createMarshaller();

            //Настраиваем красивый вывод (с отступами и переносами строк)
            marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);

            //Записываем в файл
            Path outputPath = Paths.get("output", filePath);
            Files.createDirectories(outputPath.getParent());
            marshaller.marshal(data, outputPath.toFile());

            logger.info("XML типа: " + data.getClass().getCanonicalName() + " успешно сохранен.");
        } catch (JAXBException | IOException e){
            logger.error("Ошибка сохранения XML типа: " + data.getClass().getCanonicalName() + " :", e);
        }
    }
    
}
