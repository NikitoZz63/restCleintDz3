package spring.restclientdz3.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import spring.restclientdz3.dto.response.image.Image;
import spring.restclientdz3.dto.response.metadata.Metadata;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Data
public class ImageItem {

//    private boolean success;
//    private int status;
//    private String key;
//    private int count;

    private String id;
    private Colors colors;
    private Image image;
    private Metadata metadata;
    private String category;
    private List<String> tags;
    private Rating rating;
    private Anime anime;
    private Source source;
    private Attribution attribution;


}
