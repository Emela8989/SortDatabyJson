package model.author;

import jakarta.xml.bind.annotation.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;


@XmlAccessorType(XmlAccessType.FIELD)
public class Author {
    @Getter
    @Setter
    private String authorName;
    
    @XmlElementWrapper(name = "articles")
    @XmlElement(name = "article")
    @Getter
    @Setter
    private List<Article> articles;
    
    public Author() {}
}
