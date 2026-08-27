package diti.REST;

import diti.dto.ProduitDTO;
import diti.exception.ProductNotFoundException;
import diti.service.ProductService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(
        name = "Produits",
        description = "API REST permettant de gérer les produits"
)
@RestController
@RequestMapping("/api/produits")
public class ProduitRestController {

    private final ProductService productService;

    public ProduitRestController(ProductService productService) {
        this.productService = productService;
    }

    // ============================================================
    // GET - Tous les produits
    // ============================================================

    @Operation(
            summary = "Lister les produits",
            description = "Retourne la liste de tous les produits"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Liste récupérée avec succès"
            )
    })
    @GetMapping
    public List<ProduitDTO> getList() {

        return productService.findAll();
    }


    // ============================================================
    // POST - Créer un produit
    // ============================================================

    @Operation(
            summary = "Créer un produit",
            description = "Crée un nouveau produit"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Produit créé avec succès"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Données invalides"
            )
    })
    @PostMapping
    public ResponseEntity<ProduitDTO> save(
            @Valid @RequestBody ProduitDTO produitDTO) {

        ProduitDTO produit = productService.save(produitDTO);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(produit);
    }


    // ============================================================
    // GET - Produit par ID
    // ============================================================

    @Operation(
            summary = "Rechercher un produit",
            description = "Recherche un produit à partir de son identifiant"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Produit trouvé"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Produit introuvable"
            )
    })
    @GetMapping("/{id}")
    public ResponseEntity<ProduitDTO> getById(

            @Parameter(
                    description = "Identifiant du produit",
                    example = "1",
                    required = true
            )
            @PathVariable Long id) {

        ProduitDTO produit = productService.findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException(
                                "Le produit avec l'id "
                                        + id
                                        + " n'existe pas."
                        ));

        return ResponseEntity.ok(produit);
    }


    // ============================================================
    // PUT - Modifier un produit
    // ============================================================

    @Operation(
            summary = "Modifier un produit",
            description = "Modifie les informations d'un produit existant"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Produit modifié avec succès"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Données invalides"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Produit introuvable"
            )
    })
    @PutMapping("/{id}")
    public ResponseEntity<ProduitDTO> edit(

            @Parameter(
                    description = "Identifiant du produit",
                    example = "1"
            )
            @PathVariable Long id,

            @Valid @RequestBody ProduitDTO produitDTO) {

        ProduitDTO produit = productService.findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException(
                                "Le produit avec l'id "
                                        + id
                                        + " n'existe pas."
                        ));

        produit.setLibelle(produitDTO.getLibelle());
        produit.setPrix(produitDTO.getPrix());
        produit.setDescription(produitDTO.getDescription());

        ProduitDTO produitModifie =
                productService.save(produit);

        return ResponseEntity.ok(produitModifie);
    }


    // ============================================================
    // DELETE - Supprimer un produit
    // ============================================================

    @Operation(
            summary = "Supprimer un produit",
            description = "Supprime un produit à partir de son identifiant"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Produit supprimé avec succès"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Produit introuvable"
            )
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(

            @Parameter(
                    description = "Identifiant du produit",
                    example = "1"
            )
            @PathVariable Long id) {

        productService.findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException(
                                "Le produit avec l'id "
                                        + id
                                        + " n'existe pas."
                        ));

        productService.delete(id);

        return ResponseEntity.ok(
                "Produit supprimé avec succès"
        );
    }
}