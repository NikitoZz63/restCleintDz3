package spring.restclientdz3.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)

public class Attribution {

    private Artist artist;
    private String copyright;

}
