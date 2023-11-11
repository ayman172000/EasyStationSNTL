package org.arinfo.easystation.features.gestionClient.dto.response;

import lombok.Getter;
import lombok.Setter;
import org.arinfo.easystation.features.gestionClient.dto.ClientDTO;

import java.util.List;

@Getter
@Setter
public class ClientPagination {
    private List<ClientDTO> content;
    private int totalPages;
    private int totalElements;
    private int size;
    private int number;
    private boolean first;
    private boolean last;
}
