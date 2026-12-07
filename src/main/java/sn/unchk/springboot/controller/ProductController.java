package sn.unchk.springboot.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import sn.unchk.springboot.entity.Product;
import sn.unchk.springboot.services.ProductService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/products")
public class ProductController {

    private final ProductService productService;

    // Ajouter un produit
    @PostMapping
    public Product createProduct(@RequestBody Product product) {
        return productService.addProduct(product);
    }

    // Afficher tous les produits
    @GetMapping
    public List<Product> getAllProducts() {
        return productService.listProduct();
    }
}
