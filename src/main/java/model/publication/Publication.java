package model.publication;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;

@XmlAccessorType(XmlAccessType.FIELD)
public class Publication{
    @Getter
    @Setter
    private String title;
    @Getter
    @Setter
    private String author;
    @Getter
    @Setter
    private LocalDateTime dataTime;
    @Getter
    @Setter
    private int time;
    @Getter
    @Setter
    private int views;
    @Getter
    @Setter
    private String urlImage;
    @Getter
    @Setter
    private String nameImage;
    @Getter
    @Setter
    private ArrayList<String> categories;
    @Getter
    @Setter
    private String previewText;
}
