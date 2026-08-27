package diti.mapper;

import diti.dto.ProduitDTO;
import diti.entity.Produit;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProduitMapper {

    ProduitDTO toDTO(Produit produit);

    Produit toEntity(ProduitDTO produitDTO);
}