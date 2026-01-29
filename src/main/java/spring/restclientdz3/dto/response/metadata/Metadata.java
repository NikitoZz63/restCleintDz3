package spring.restclientdz3.dto.response.metadata;

import lombok.Data;

@Data
public class Metadata {

    private ImageMetadata original;
    private ImageMetadata compressed;

}
