package model.author;

import jakarta.xml.bind.annotation.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@XmlRootElement(name = "authors")
@XmlAccessorType(XmlAccessType.FIELD)
public class ListAuthor {
        @XmlElement(name = "author")
        
        @Getter
        @Setter 
        private List<Author> authors;
}
