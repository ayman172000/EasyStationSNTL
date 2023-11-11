package org.arinfo.easystation.features.gestionClient.dto.response;

import lombok.Getter;
import lombok.Setter;
import org.arinfo.easystation.features.gestionClient.dto.VoitureDTO;

import java.util.List;

@Getter
@Setter
public class VoiturePagination {
    private List<VoitureDTO> content;
    private int totalPages;
    private int totalElements;
    private int size;
    private int number;
    private boolean first;
    private boolean last;
}
