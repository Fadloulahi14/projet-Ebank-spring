package sn.l3gl.banque.api.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import sn.l3gl.banque.api.dto.CompteDetailResponse;
import sn.l3gl.banque.api.dto.CompteResponse;
import sn.l3gl.banque.api.dto.CreateCompteResponse;
import sn.l3gl.banque.api.model.Compte;

import java.util.List;

@Mapper(componentModel = "spring", uses = {ClientMapper.class, TransactionMapper.class})
public interface CompteMapper {

    @Mapping(source = "client.id", target = "clientId")
    @Mapping(source = "client.prenom", target = "clientPrenom")
    @Mapping(source = "client.nom", target = "clientNom")
    CompteResponse toCompteResponse(Compte compte);

    @Mapping(source = "client.id", target = "clientId")
    CreateCompteResponse toCreateCompteResponse(Compte compte);

    @Mapping(source = "client", target = "client")
    CompteDetailResponse toCompteDetailResponse(Compte compte);

    List<CompteResponse> toCompteResponseList(List<Compte> comptes);
}
