package diti.controller;

import diti.dto.ProduitDTO;
import diti.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/produit")
public class ProduitController {

    private final ProductService productService;

    // Injection par constructeur (recommandée avec Spring Boot)
    public ProduitController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public String getList(
            @RequestParam(defaultValue = "0") int page,
            Model model) {

        Page<ProduitDTO> produits = productService.findAll(page, 5);

        model.addAttribute("produits", produits);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", produits.getTotalPages());

        return "produit";
    }

    @GetMapping("/new")
    public String form(Model model) {

        model.addAttribute("produit", new ProduitDTO());

        return "form-product";
    }

    @PostMapping
    public String save(
            @Valid @ModelAttribute("produit") ProduitDTO produitDTO,
            BindingResult result) {

        if (result.hasErrors()) {
            return "form-product";
        }

        productService.save(produitDTO);

        return "redirect:/produit";
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {

        productService.delete(id);

        return "redirect:/produit";
    }

    @GetMapping("/edit/{id}")
    public String edit(
            @PathVariable Long id,
            Model model) {

        ProduitDTO produit = productService.findById(id)
                .orElse(new ProduitDTO());

        model.addAttribute("produit", produit);

        return "form-product";
    }
}