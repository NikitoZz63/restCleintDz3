package spring.restclientdz3.dto.response;

import lombok.Data;

import java.util.List;

@Data
public class Colors {

    private String main;
    private List<String> palette;

}
