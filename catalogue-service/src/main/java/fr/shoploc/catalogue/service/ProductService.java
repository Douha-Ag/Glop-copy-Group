package fr.shoploc.catalogue.service;

import fr.shoploc.catalogue.model.Product;
import fr.shoploc.catalogue.model.Shop;
import fr.shoploc.catalogue.repository.ProductRepository;
import fr.shoploc.catalogue.repository.ShopRepository;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.UUID;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final ShopRepository shopRepository;

    public ProductService(ProductRepository productRepository,ShopRepository shopRepository) {
        this.productRepository = productRepository;
        this.shopRepository = shopRepository;
    }

    public List<Product> findAll(){
        return productRepository.findAll();
    }

    public Product findById(UUID id){
        return productRepository.findById(id).orElse(null);
    }

        public Product create(Product product) {
        Shop shop = shopRepository.findById(product.getShop().getId()).orElse(null);
        if (shop == null) {
            return null;
        }
        product.setShop(shop);
        return productRepository.save(product);
    }

    public Product update(UUID id, Product product) {
        Product existing = productRepository.findById(id).orElse(null);
        if (existing == null) {
            return null;
        }
        existing.setName(product.getName());
        existing.setDescription(product.getDescription());
        existing.setPrice(product.getPrice());
        existing.setStock(product.getStock());
        return productRepository.save(existing);
    }

    public void delete(UUID id) {
        productRepository.deleteById(id);
    }



}
