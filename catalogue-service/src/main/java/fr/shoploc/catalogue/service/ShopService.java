package fr.shoploc.catalogue.service;

import fr.shoploc.catalogue.model.Shop;
import fr.shoploc.catalogue.repository.ShopRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ShopService {

    private final ShopRepository shopRepository;

    public ShopService(ShopRepository shopRepository) {
        this.shopRepository = shopRepository;
    }

    public List<Shop> findAll() {
        return shopRepository.findAll();
    }

    public Shop findById(UUID id) {
        return shopRepository.findById(id).orElse(null);
    }

    public Shop create(Shop shop) {
        return shopRepository.save(shop);
    }

    public Shop update(UUID id, Shop shop) {
        Shop existing = shopRepository.findById(id).orElse(null);
        if (existing == null) {
            return null;
        }
        existing.setName(shop.getName());
        existing.setAddress(shop.getAddress());
        existing.setOpeningHours(shop.getOpeningHours());
        return shopRepository.save(existing);
    }
}