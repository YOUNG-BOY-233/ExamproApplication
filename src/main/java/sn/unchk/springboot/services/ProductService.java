package sn.unchk.springboot.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sn.unchk.springboot.entity.Product;
import sn.unchk.springboot.repository.ProductRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public Product addProduct(Product product) {
        return productRepository.save(product);
    }

    public List<Product> listProducts() {
        return productRepository.findAll();
    }

    public Product getProduct(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produit introuvable"));
    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    public List<Product> listProduct() {
        return productRepository .findAll();
    }
}
