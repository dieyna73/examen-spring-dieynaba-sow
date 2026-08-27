package diti.service;

import diti.dto.ProduitDTO;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.Optional;

public interface ProductService {

    ProduitDTO save(ProduitDTO produitDTO);

    Page<ProduitDTO> findAll(int page, int size);

    List<ProduitDTO> findAll(); // <-- Nouvelle méthode

    Optional<ProduitDTO> findById(Long id);

    void delete(Long id);
}