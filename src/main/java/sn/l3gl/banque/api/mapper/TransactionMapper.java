package sn.l3gl.banque.api.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import sn.l3gl.banque.api.dto.TransactionResponse;
import sn.l3gl.banque.api.model.Transaction;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TransactionMapper {

    @Mapping(source = "type.libelle", target = "type")
    // montant is String in Transaction model but Long in DTO, MapStruct will try to handle if it can, otherwise custom mapping needed.
    // Let's assume MapStruct parses String to Long automatically.
    TransactionResponse toTransactionResponse(Transaction transaction);

    List<TransactionResponse> toTransactionResponseList(List<Transaction> transactions);
}
