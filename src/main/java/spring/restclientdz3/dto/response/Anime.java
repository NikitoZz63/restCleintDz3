package spring.restclientdz3.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;


@JsonInclude(JsonInclude.Include.NON_NULL)
@Data
public class Anime {


    private String title;
    private String character;

}

