package diti.service.impl;

import diti.dto.ProduitDTO;
import diti.entity.Produit;
import diti.mapper.ProduitMapper;
import diti.repository.ProductRepository;
import diti.service.ProductService;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repository;
    private final ProduitMapper mapper;

    // Injection par constructeur
    public ProductServiceImpl(
            ProductRepository repository,
            ProduitMapper mapper) {

        this.repository = repository;
        this.mapper = mapper;
    }

    // ============================================================
    // CREATE
    // ============================================================

    @Override
    public ProduitDTO save(ProduitDTO produitDTO) {

        Produit produit = mapper.toEntity(produitDTO);

        Produit saved = repository.save(produit);

        return mapper.toDTO(saved);
    }

    // ============================================================
    // READ - Liste paginée
    // ============================================================

    @Override
    @Transactional(readOnly = true)
    public Page<ProduitDTO> findAll(int page, int size) {

        Pageable pageable = PageRequest.of(page, size);

        return repository.findAll(pageable)
                .map(mapper::toDTO);
    }

    // ============================================================
    // READ - Tous les produits
    // ============================================================

    @Override
    @Transactional(readOnly = true)
    public List<ProduitDTO> findAll() {

        return repository.findAll()
                .stream()
                .map(mapper::toDTO)
                .toList();
    }

    // ============================================================
    // READ - Produit par ID
    // ============================================================

    @Override
    @Transactional(readOnly = true)
    public Optional<ProduitDTO> findById(Long id) {

        return repository.findById(id)
                .map(mapper::toDTO);
    }

    // ============================================================
    // DELETE
    // ============================================================

    @Override
    public void delete(Long id) {

        repository.deleteById(id);
    }
}