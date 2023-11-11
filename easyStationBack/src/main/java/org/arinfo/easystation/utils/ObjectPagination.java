package org.arinfo.easystation.utils;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ObjectPagination<T> {
    private List<T> content=new ArrayList<>();
    private int totalPages;
    private int totalElements;
    private int size;
    private int number;
    private boolean first;
    private boolean last;
}
