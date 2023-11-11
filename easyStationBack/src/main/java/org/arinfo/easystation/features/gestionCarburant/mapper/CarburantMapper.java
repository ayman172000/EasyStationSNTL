package org.arinfo.easystation.features.gestionCarburant.mapper;

import lombok.AllArgsConstructor;
import org.arinfo.easystation.features.gestionCarburant.dto.CarburantDTO;
import org.arinfo.easystation.features.gestionCarburant.dto.ChangementPrixCarburantDTO;
import org.arinfo.easystation.features.gestionCarburant.entities.Carburant;
import org.arinfo.easystation.features.gestionCarburant.entities.ChangementPrixCarburant;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CarburantMapper {
    public CarburantDTO fromCarburant(Carburant carburant)
    {
        CarburantDTO carburantDTO=new CarburantDTO();
        BeanUtils.copyProperties(carburant, carburantDTO);
        return carburantDTO;
    }
    public Carburant fromCarburantDTO(CarburantDTO carburantDTO)
    {
        Carburant carburant=new Carburant();
        BeanUtils.copyProperties(carburantDTO, carburant);
        return carburant;
    }


    public ChangementPrixCarburantDTO fromChangementPrixCarburant(ChangementPrixCarburant changementPrixCarburant) {
        ChangementPrixCarburantDTO changementPrixCarburantDTO=new ChangementPrixCarburantDTO();
        BeanUtils.copyProperties(changementPrixCarburant,changementPrixCarburantDTO);
        changementPrixCarburantDTO.setCarburant(this.fromCarburant(changementPrixCarburant.getCarburant()));
        return changementPrixCarburantDTO;
    }

    public ChangementPrixCarburant fromChangementPrixCarburantDTO(ChangementPrixCarburantDTO changementPrixCarburantDTO) {
        ChangementPrixCarburant changementPrixCarburant=new ChangementPrixCarburant();
        BeanUtils.copyProperties(changementPrixCarburantDTO,changementPrixCarburant);
        changementPrixCarburant.setCarburant(this.fromCarburantDTO(changementPrixCarburantDTO.getCarburant()));
        return changementPrixCarburant;
    }
}
