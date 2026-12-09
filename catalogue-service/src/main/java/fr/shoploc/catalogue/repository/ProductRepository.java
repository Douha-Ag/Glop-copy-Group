package fr.shoploc.catalogue.repository;

import fr.shoploc.catalogue.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;
public interface ProductRepository extends JpaRepository<Product, UUID>{

}
