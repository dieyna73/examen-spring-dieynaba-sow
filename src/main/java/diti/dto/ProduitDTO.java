package diti.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import io.swagger.v3.oas.annotations.media.Schema;

public class ProduitDTO {

    @Schema(
            description = "Identifiant unique du produit",
            example = "1",
            accessMode = Schema.AccessMode.READ_ONLY
    )
    private Long id;

    @Schema(
            description = "Libellé du produit",
            example = "Ordinateur portable"
    )
    @NotBlank(message = "Le libellé est obligatoire")
    private String libelle;

    @Schema(
            description = "Prix du produit",
            example = "500000"
    )
    @Positive(message = "Le prix doit être supérieur à 0")
    private double prix;

    @Schema(
            description = "Description du produit",
            example = "Ordinateur portable pour développement Java"
    )
    private String description;

    public ProduitDTO() {
    }

    public ProduitDTO(
            Long id,
            String libelle,
            double prix,
            String description) {

        this.id = id;
        this.libelle = libelle;
        this.prix = prix;
        this.description = description;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}