package spring.restclientdz3.dto.response.image;

import lombok.Data;

@Data
public class Image {


    private ImageVariant original;
    private ImageVariant compressed;

}
