package fr.shoploc.catalogue.service;

import fr.shoploc.catalogue.model.Product;
import fr.shoploc.catalogue.model.Shop;
import fr.shoploc.catalogue.repository.ProductRepository;
import fr.shoploc.catalogue.repository.ShopRepository;

import org.junit.jupiter.api.Test;

import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

public class ProductServiceTest {

     @Test
    void findById() {
        UUID id = UUID.randomUUID();
        Product p = new Product();
        p.setName("HindBag");

        ProductRepository repo = mock(ProductRepository.class);
        ShopRepository shopRepo = mock(ShopRepository.class);
        when(repo.findById(id)).thenReturn(Optional.of(p));

        ProductService service = new ProductService(repo, shopRepo);

        assertThat(service.findById(id).getName()).isEqualTo("HindBag");
    }

    @Test
    void createProductInUnknownShop() {
        Shop shop = new Shop();
        shop.setId(UUID.randomUUID());

        Product p = new Product();
        p.setShop(shop);

        ProductRepository repo = mock(ProductRepository.class);
        ShopRepository shopRepo = mock(ShopRepository.class);

        ProductService service = new ProductService(repo, shopRepo);

        assertThat(service.create(p)).isNull();
    }

        @Test
    void createProductInExistingShop() {
        UUID shopId = UUID.randomUUID();
        Shop shop = new Shop();
        shop.setId(shopId);
        shop.setName("Méert");

        Product p = new Product();
        p.setName("Gaufre");
        p.setShop(shop);

        ProductRepository repo = mock(ProductRepository.class);
        ShopRepository shopRepo = mock(ShopRepository.class);
        when(shopRepo.findById(shopId)).thenReturn(Optional.of(shop));
        when(repo.save(p)).thenReturn(p);

        ProductService service = new ProductService(repo, shopRepo);

        assertThat(service.create(p).getShop().getName()).isEqualTo("Méert");
    }

    @Test
    void updatePrice() {
        UUID id = UUID.randomUUID();
        Product existing = new Product();
        existing.setPrice(10.0);

        Product changes = new Product();
        changes.setPrice(12.5);

        ProductRepository repo = mock(ProductRepository.class);
        ShopRepository shopRepo = mock(ShopRepository.class);
        when(repo.findById(id)).thenReturn(Optional.of(existing));
        when(repo.save(existing)).thenReturn(existing);

        ProductService service = new ProductService(repo, shopRepo);

        assertThat(service.update(id, changes).getPrice()).isEqualTo(12.5);
    }

    @Test
    void delete() {
        UUID id = UUID.randomUUID();

        ProductRepository repo = mock(ProductRepository.class);
        ShopRepository shopRepo = mock(ShopRepository.class);

        ProductService service = new ProductService(repo, shopRepo);
        service.delete(id);

        verify(repo).deleteById(id);
    }
}



