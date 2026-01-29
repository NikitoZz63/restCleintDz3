package spring.restclientdz3.dto.response;

import lombok.Data;

import java.util.List;

@Data
public class ImageResult {

    private boolean success;
    private int status;
    private Integer totalCount;
    private List<ImageItem> images;

}
