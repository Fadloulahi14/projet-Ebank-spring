package sn.l3gl.banque.api.mapper;

import org.mapstruct.Mapper;
import sn.l3gl.banque.api.dto.ClientResponse;
import sn.l3gl.banque.api.dto.CreateCompteRequest;
import sn.l3gl.banque.api.dto.UpdateClientRequest;
import sn.l3gl.banque.api.model.Client;

@Mapper(componentModel = "spring")
public interface ClientMapper {
    ClientResponse toClientResponse(Client client);

    Client toClient(CreateCompteRequest request);

    Client toClientFromUpdate(UpdateClientRequest request);
}
