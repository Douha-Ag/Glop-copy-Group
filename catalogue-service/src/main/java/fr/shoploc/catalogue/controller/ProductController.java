package fr.shoploc.catalogue.controller;
import org.springframework.web.bind.annotation.*;
import fr.shoploc.catalogue.model.Product;
import fr.shoploc.catalogue.service.ProductService;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/products")

public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public List<Product> findAll() {
        return productService .findAll();
    }

    @GetMapping("/{id}")

    public Product findById(@PathVariable UUID id){
        return productService.findById(id);
    }

        @PostMapping
    public Product create(@RequestBody Product product) {
        return productService.create(product);
    }

    @PutMapping("/{id}")
    public Product update(@PathVariable UUID id, @RequestBody Product product) {
        return productService.update(id, product);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        productService.delete(id);
    }
}
