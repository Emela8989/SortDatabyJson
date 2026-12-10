package model.author;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import lombok.Getter;
import lombok.Setter;

@XmlAccessorType(XmlAccessType.FIELD)
public class Article {
    @Getter
    @Setter
    private String title;
    @Getter
    @Setter
    private String preview;
}
