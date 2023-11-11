package org.arinfo.easystation.features.gestionClient.mapper;

import org.arinfo.easystation.features.gestionClient.dto.*;
import org.arinfo.easystation.features.gestionClient.entities.*;
import org.arinfo.easystation.features.hr.mapper.HRMapper;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface GestionClientMapper {
    GestionClientMapper INSTANCE = Mappers.getMapper( GestionClientMapper.class );

    Client fromClientDTO(ClientDTO clientDTO);
    List<Client> fromClientDTO(List<ClientDTO> clientDTO);
    ClientDTO fromClient(Client client);
    List<ClientDTO> fromClient(List<Client> client);

    CompteDTO fromCompte(Compte compte);
    List<CompteDTO> fromCompte(List<Compte> compte);
    Compte fromCompteDTO(CompteDTO compteDTO);
    List<Compte> fromCompteDTO(List<CompteDTO> compteDTO);

    DetailsDevis fromDetailDevisDTO(DetailsDevisDTO detailsDevisDTO);
    List<DetailsDevis> fromDetailDevisDTO(List<DetailsDevisDTO> detailsDevisDTO);
    DetailsDevisDTO fromDetailDevis(DetailsDevis detailsDevis);
    List<DetailsDevisDTO> fromDetailDevis(List<DetailsDevis> detailsDevis);

    DetailsFacture fromDetailsFactureDTO(DetailsFactureDTO detailsFactureDTO);
    DetailsFactureDTO fromDetailsFacture(DetailsFacture detailsFacture);
    List<DetailsFactureDTO> fromDetailsFacture(List<DetailsFacture> detailsFacture);
    List<DetailsFactureDTO> fromDetailsFactureDTO(List<DetailsFactureDTO> detailsFactureDTO);

    Devis fromDevisDTO(DevisDTO devisDTO);
    List<Devis> fromDevisDTO(List<DevisDTO> devisDTO);
    DevisDTO fromDevis(Devis devis);
    List<DevisDTO> fromDevis(List<Devis> devis);

    Facture fromFactureDTO(FactureDTO factureDTO);
    List<Facture> fromFactureDTO(List<FactureDTO> factureDTO);
    FactureDTO fromFacture(Facture facture);
    List<FactureDTO> fromFacture(List<Facture> facture);

    OperationCompte fromOperationCompteDTO(OperationCompteDTO operationCompteDTO);
    List<OperationCompte> fromOperationCompteDTO(List<OperationCompteDTO> operationCompteDTO);
    OperationCompteDTO fromOperationCompte(OperationCompte operationCompte);
    List<OperationCompteDTO> fromOperationCompte(List<OperationCompte> operationCompte);

    Voiture fromVoitureDTO(VoitureDTO voitureDTO);
    List<Voiture> fromVoitureDTO(List<VoitureDTO> voitureDTO);
    VoitureDTO fromVoiture(Voiture voiture);
    List<VoitureDTO> fromVoiture(List<Voiture> voiture);


}
