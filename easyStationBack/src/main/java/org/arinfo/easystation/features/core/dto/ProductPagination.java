package org.arinfo.easystation.features.core.dto;

import lombok.Getter;
import lombok.Setter;


import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class ProductPagination {
    private List<ProductDTO> content=new ArrayList<>();
    private int totalPages;
    private int totalElements;
    private int size;
    private int number;
    private boolean first;
    private boolean last;
}
