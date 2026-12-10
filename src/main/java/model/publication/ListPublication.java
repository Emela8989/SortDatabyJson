package model.publication;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@XmlRootElement(name = "publications")
@XmlAccessorType(XmlAccessType.FIELD)
public class ListPublication {
    
    @XmlElement(name = "publication")
    @Setter
    @Getter
    private List<Publication> publications;
}
